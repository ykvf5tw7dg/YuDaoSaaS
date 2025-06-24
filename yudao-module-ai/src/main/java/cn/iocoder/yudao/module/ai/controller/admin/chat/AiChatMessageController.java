package cn.iocoder.yudao.module.ai.controller.admin.chat;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.ai.controller.admin.chat.vo.message.AiChatMessagePageReqVO;
import cn.iocoder.yudao.module.ai.controller.admin.chat.vo.message.AiChatMessageRespVO;
import cn.iocoder.yudao.module.ai.controller.admin.chat.vo.message.AiChatMessageSendReqVO;
import cn.iocoder.yudao.module.ai.controller.admin.chat.vo.message.AiChatMessageSendRespVO;
import cn.iocoder.yudao.module.ai.dal.dataobject.chat.AiChatConversationDO;
import cn.iocoder.yudao.module.ai.dal.dataobject.chat.AiChatMessageDO;
import cn.iocoder.yudao.module.ai.dal.dataobject.knowledge.AiKnowledgeDocumentDO;
import cn.iocoder.yudao.module.ai.dal.dataobject.knowledge.AiKnowledgeSegmentDO;
import cn.iocoder.yudao.module.ai.dal.dataobject.model.AiChatRoleDO;
import cn.iocoder.yudao.module.ai.service.chat.AiChatConversationService;
import cn.iocoder.yudao.module.ai.service.chat.AiChatMessageService;
import cn.iocoder.yudao.module.ai.service.knowledge.AiKnowledgeDocumentService;
import cn.iocoder.yudao.module.ai.service.knowledge.AiKnowledgeSegmentService;
import cn.iocoder.yudao.module.ai.service.model.AiChatRoleService;
import cn.iocoder.yudao.module.infra.api.config.ConfigApi;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileUploadReqVO;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants.*;
import static cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants.AI_FILE_WORD_COUNT;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.*;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 聊天消息")
@RestController
@RequestMapping("/ai/chat/message")
@Slf4j
public class AiChatMessageController {

    @Resource
    private AiChatMessageService chatMessageService;
    @Resource
    private AiChatConversationService chatConversationService;
    @Resource
    private AiChatRoleService chatRoleService;
    @Resource
    private AiKnowledgeSegmentService knowledgeSegmentService;
    @Resource
    private AiKnowledgeDocumentService knowledgeDocumentService;
    @Resource
    private ConfigApi configApi;
    @Resource
    private FileService fileService;
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    /**
     * 文件上传大小限制
     */
    static final String AI_UPLOAD_FILE_SIZE_KEY = "ai.upload.file.size.key";
    /**
     * 文件字数限制
     */
    static final String AI_UPLOAD_FILE_WORD_COUNT_KEY = "ai.upload.file.word.count.key";
    /**
     * 文件类型限制-doc,docx,m4a,aac,mp3,amr
     */
    static final String AI_UPLOAD_FILE_SUFFIX_KEY = "ai.file.suffix.key";
    private static final String FILE_CONTENT_CACHE_KEY_PREFIX = "ai:chat:message:document";



    @Operation(summary = "发送消息（段式）", description = "一次性返回，响应较慢")
    @PostMapping("/send")
    public CommonResult<AiChatMessageSendRespVO> sendMessage(@Valid @RequestBody AiChatMessageSendReqVO sendReqVO) {
        return success(chatMessageService.sendMessage(sendReqVO, getLoginUserId()));
    }

    @Operation(summary = "发送消息（流式）", description = "流式返回，响应较快")
    @PostMapping(value = "/send-stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<CommonResult<AiChatMessageSendRespVO>> sendChatMessageStream(@Valid @RequestBody AiChatMessageSendReqVO sendReqVO) {
        return chatMessageService.sendChatMessageStream(sendReqVO, getLoginUserId());
    }

    @Operation(summary = "获得指定对话的消息列表")
    @GetMapping("/list-by-conversation-id")
    @Parameter(name = "conversationId", required = true, description = "对话编号", example = "1024")
    public CommonResult<List<AiChatMessageRespVO>> getChatMessageListByConversationId(
            @RequestParam("conversationId") Long conversationId) {
        AiChatConversationDO conversation = chatConversationService.getChatConversation(conversationId);
        if (conversation == null || ObjUtil.notEqual(conversation.getUserId(), getLoginUserId())) {
            return success(Collections.emptyList());
        }
        // 1. 获取消息列表
        List<AiChatMessageDO> messageList = chatMessageService.getChatMessageListByConversationId(conversationId);
        if (CollUtil.isEmpty(messageList)) {
            return success(Collections.emptyList());
        }

        // 2. 拼接数据，主要是知识库段落信息
        Map<Long, AiKnowledgeSegmentDO> segmentMap = knowledgeSegmentService.getKnowledgeSegmentMap(convertListByFlatMap(messageList,
                message -> CollUtil.isEmpty(message.getSegmentIds()) ? null : message.getSegmentIds().stream()));
        Map<Long, AiKnowledgeDocumentDO> documentMap = knowledgeDocumentService.getKnowledgeDocumentMap(
                convertList(segmentMap.values(), AiKnowledgeSegmentDO::getDocumentId));
        List<AiChatMessageRespVO> messageVOList = BeanUtils.toBean(messageList, AiChatMessageRespVO.class);
        for (int i = 0; i < messageList.size(); i++) {
            AiChatMessageDO message = messageList.get(i);
            if (CollUtil.isEmpty(message.getSegmentIds())) {
                continue;
            }
            // 设置知识库段落信息
            messageVOList.get(i).setSegments(convertList(message.getSegmentIds(), segmentId -> {
                AiKnowledgeSegmentDO segment = segmentMap.get(segmentId);
                if (segment == null) {
                    return null;
                }
                AiKnowledgeDocumentDO document = documentMap.get(segment.getDocumentId());
                if (document == null) {
                    return null;
                }
                return new AiChatMessageRespVO.KnowledgeSegment().setId(segment.getId()).setContent(segment.getContent())
                        .setDocumentId(segment.getDocumentId()).setDocumentName(document.getName());
            }));
        }
        Map<Long, List<FileRespVO>> messageIdFileMap=new HashMap<>();
        Map<Long, Long> fileIdMap=new HashMap<>();
        List<Long> selectFileIds=new ArrayList<>();
        Map<Long, List<Long>> messageIdMap=new HashMap<>();
        for(AiChatMessageDO messageDO:messageList){
            if(StringUtils.isNotBlank(messageDO.getFileIds())){
                List<Long> ids=Arrays.stream(messageDO.getFileIds().trim().split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .map(Long::valueOf)
                        .collect(Collectors.toList());
                if(CollUtil.isNotEmpty(ids)){
                    selectFileIds.addAll(ids);
                    messageIdMap.put(messageDO.getId(),ids);
                    for(Long id:ids){
                        fileIdMap.put(id,messageDO.getId());
                    }
                }
            }
        }
        if(CollUtil.isNotEmpty(selectFileIds)){
            List<FileRespVO> fileRespVOS = fileService.queryFileList(selectFileIds);
            for(FileRespVO fileRespVO:fileRespVOS){
                Long messageId=fileIdMap.get(fileRespVO.getId());
                List<FileRespVO> addFileRespVO=messageIdFileMap.get(messageId);
                if(CollUtil.isEmpty(addFileRespVO)){
                    addFileRespVO=new ArrayList<>();
                }
                addFileRespVO.add(fileRespVO);
                messageIdFileMap.put(messageId,addFileRespVO);
            }
        }
        for(AiChatMessageRespVO messageVO:messageVOList){
            List<FileRespVO> fileRespVOS=messageIdFileMap.get(messageVO.getId());
            if(CollUtil.isNotEmpty(fileRespVOS)){
                messageVO.setFiles(fileRespVOS);
            }
        }
        return success(messageVOList);
    }

    @Operation(summary = "删除消息")
    @DeleteMapping("/delete")
    @Parameter(name = "id", required = true, description = "消息编号", example = "1024")
    public CommonResult<Boolean> deleteChatMessage(@RequestParam("id") Long id) {
        chatMessageService.deleteChatMessage(id, getLoginUserId());
        return success(true);
    }

    @Operation(summary = "删除指定对话的消息")
    @DeleteMapping("/delete-by-conversation-id")
    @Parameter(name = "conversationId", required = true, description = "对话编号", example = "1024")
    public CommonResult<Boolean> deleteChatMessageByConversationId(@RequestParam("conversationId") Long conversationId) {
        chatMessageService.deleteChatMessageByConversationId(conversationId, getLoginUserId());
        return success(true);
    }

    // ========== 对话管理 ==========

    @GetMapping("/page")
    @Operation(summary = "获得消息分页", description = "用于【对话管理】菜单")
    @PreAuthorize("@ss.hasPermission('ai:chat-conversation:query')")
    public CommonResult<PageResult<AiChatMessageRespVO>> getChatMessagePage(AiChatMessagePageReqVO pageReqVO) {
        PageResult<AiChatMessageDO> pageResult = chatMessageService.getChatMessagePage(pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty());
        }
        // 拼接数据
        Map<Long, AiChatRoleDO> roleMap = chatRoleService.getChatRoleMap(
                convertSet(pageResult.getList(), AiChatMessageDO::getRoleId));
        return success(BeanUtils.toBean(pageResult, AiChatMessageRespVO.class,
                respVO -> MapUtils.findAndThen(roleMap, respVO.getRoleId(),
                        role -> respVO.setRoleName(role.getName()))));
    }

    @Operation(summary = "管理员删除消息")
    @DeleteMapping("/delete-by-admin")
    @Parameter(name = "id", required = true, description = "消息编号", example = "1024")
    @PreAuthorize("@ss.hasPermission('ai:chat-message:delete')")
    public CommonResult<Boolean> deleteChatMessageByAdmin(@RequestParam("id") Long id) {
        chatMessageService.deleteChatMessageByAdmin(id);
        return success(true);
    }

    @PostMapping("/file/aiupload")
    @Operation(summary = "上传文件", description = "AI上传附件用")
    public CommonResult<FileRespVO> aiuploadFile(FileUploadReqVO uploadReqVO) throws Exception {

        //如何获取heder中的key为token的值
        Long fileSize = Long.parseLong(configApi.getConfigValueByKey(AI_UPLOAD_FILE_SIZE_KEY));
        Long filewordCount = Long.parseLong(configApi.getConfigValueByKey(AI_UPLOAD_FILE_WORD_COUNT_KEY));
        //后缀 doc,docx,m4a,aac,mp3,amr
        String suffixs = configApi.getConfigValueByKey(AI_UPLOAD_FILE_SUFFIX_KEY);

        if(fileSize==null){
            fileSize=1L;
        }
        if(filewordCount==null){
            filewordCount=1000L;
        }
        MultipartFile file = uploadReqVO.getFile();
        if(StringUtils.isNotBlank(suffixs)){
            //判断文件后缀
            String[] suffixArray = suffixs.split(",");
            if (!Arrays.asList(suffixArray).contains(file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".") + 1))) {
                throw exception(AI_FILE_SUFFIX);
            }
        }
        if (file.getSize() / 1024 > fileSize) {
            throw exception(AI_FILE_SIZE);
        }
        // 两种文件类型，两种处理方式
        // 1. 纯文本文件
        String count=knowledgeDocumentService.readBytes(file.getBytes());
        if(StringUtils.isNotBlank(count)){
            String cleanText = StringUtils.deleteWhitespace(count);
            if(cleanText.length()>filewordCount){
                throw exception(AI_FILE_WORD_COUNT);
            }
        }else {
            throw exception(AI_FILE_WORD_COUNT);
        }
        byte[] content = IoUtil.readBytes(file.getInputStream());

        FileRespVO fileRespVO=fileService.createFileVo(content, file.getOriginalFilename(),
                uploadReqVO.getDirectory(), file.getContentType());
        JSONObject fileCount=new JSONObject();
        fileCount.put("count",count);
        //有效期7天
        stringRedisTemplate.opsForValue().set(FILE_CONTENT_CACHE_KEY_PREFIX+fileRespVO.getId(),
                JSONObject.toJSONString(fileCount),60 * 60 * 24 * 7, TimeUnit.SECONDS);
        return success(fileRespVO);
    }
}
