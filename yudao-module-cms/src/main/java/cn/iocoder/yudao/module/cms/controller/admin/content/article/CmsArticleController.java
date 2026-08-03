package cn.iocoder.yudao.module.cms.controller.admin.content.article;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.cms.controller.admin.content.article.vo.CmsArticleAuditSubmitReqVO;
import cn.iocoder.yudao.module.cms.controller.admin.content.article.vo.CmsArticleBatchReqVO;
import cn.iocoder.yudao.module.cms.controller.admin.content.article.vo.CmsArticleListReqVO;
import cn.iocoder.yudao.module.cms.controller.admin.content.article.vo.CmsArticleStatusCountRespVO;
import cn.iocoder.yudao.module.cms.controller.admin.content.article.vo.CmsArticleMoveReqVO;
import cn.iocoder.yudao.module.cms.controller.admin.content.article.vo.CmsArticleRespVO;
import cn.iocoder.yudao.module.cms.controller.admin.content.article.vo.CmsArticleSaveReqVO;
import cn.iocoder.yudao.module.cms.controller.admin.content.article.vo.CmsArticleStickyReqVO;
import cn.iocoder.yudao.module.cms.dal.dataobject.content.article.CmsArticleDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.content.article.CmsArticleExtensionDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.content.channel.CmsChannelDO;
import cn.iocoder.yudao.module.cms.framework.bpm.CmsOptionalBpmProcessService;
import cn.iocoder.yudao.module.cms.service.content.article.CmsArticleService;
import cn.iocoder.yudao.module.cms.service.content.block.CmsBlockItemService;
import cn.iocoder.yudao.module.cms.service.content.channel.CmsChannelService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.UPDATE;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.cms.enums.CmsConstants.BPM_BUSINESS_KEY_ARTICLE_PREFIX;

// TODO @AI：一般 s 应该改成 List；我指的是方法名；
@Tag(name = "管理后台 - CMS 文章")
@RestController
@RequestMapping("/cms/article")
@Validated
public class CmsArticleController {

    @Resource
    private CmsArticleService articleService;
    @Resource
    private CmsBlockItemService blockItemService;
    @Resource
    private CmsChannelService channelService;
    @Resource
    private CmsOptionalBpmProcessService optionalBpmProcessService;

    @Resource
    private DeptApi deptApi;
    @Resource
    private AdminUserApi adminUserApi;

    @PostMapping("/create")
    @Operation(summary = "创建 CMS 文章")
    @PreAuthorize("@ss.hasPermission('cms:article:create')")
    public CommonResult<Long> createArticle(@Valid @RequestBody CmsArticleSaveReqVO createReqVO) {
        return success(articleService.createArticle(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新 CMS 文章")
    @PreAuthorize("@ss.hasPermission('cms:article:update')")
    public CommonResult<Boolean> updateArticle(@Valid @RequestBody CmsArticleSaveReqVO updateReqVO) {
        articleService.updateArticle(updateReqVO);
        return success(true);
    }

    // TODO @AI：是不是把 completely-delete 融合进来，作为一个参数噢？
    @DeleteMapping("/delete")
    @Operation(summary = "删除 CMS 文章到回收站")
    @Parameter(name = "id", description = "文章编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('cms:article:delete')")
    public CommonResult<Boolean> deleteArticle(@RequestParam("id") Long id) {
        articleService.deleteArticle(id);
        return success(true);
    }

    // TODO @AI：是不是把 completely-delete-list 融合进来，作为一个参数噢？
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除 CMS 文章到回收站")
    @PreAuthorize("@ss.hasPermission('cms:article:delete')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> deleteArticles(@Valid @RequestBody CmsArticleBatchReqVO reqVO) {
        articleService.deleteArticles(reqVO.getIds());
        return success(true);
    }

    @DeleteMapping("/completely-delete")
    @Operation(summary = "彻底删除 CMS 文章")
    @Parameter(name = "id", description = "文章编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('cms:article:completely-delete')")
    public CommonResult<Boolean> completelyDeleteArticle(@RequestParam("id") Long id) {
        articleService.completelyDeleteArticle(id);
        return success(true);
    }

    @DeleteMapping("/completely-delete-list")
    @Operation(summary = "批量彻底删除 CMS 文章")
    @PreAuthorize("@ss.hasPermission('cms:article:completely-delete')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> completelyDeleteArticles(@Valid @RequestBody CmsArticleBatchReqVO reqVO) {
        articleService.completelyDeleteArticles(reqVO.getIds());
        return success(true);
    }

    // TODO @AI：processInstanceId 是不是后端生成的？
    @PutMapping("/submit-audit")
    @Operation(summary = "提交 CMS 文章审核")
    @PreAuthorize("@ss.hasPermission('cms:article:update')")
    public CommonResult<Boolean> submitArticleAudit(@Valid @RequestBody CmsArticleAuditSubmitReqVO reqVO) {
        articleService.submitArticleAudit(reqVO.getId(), reqVO.getProcessInstanceId());
        return success(true);
    }

    @PutMapping("/submit-list")
    @Operation(summary = "批量提交 CMS 文章审核")
    @PreAuthorize("@ss.hasPermission('cms:article:submit')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> submitArticles(@Valid @RequestBody CmsArticleBatchReqVO reqVO) {
        articleService.submitArticleAudits(reqVO.getIds());
        return success(true);
    }

    @PutMapping("/archive-list")
    @Operation(summary = "批量归档 CMS 文章")
    @PreAuthorize("@ss.hasPermission('cms:article:archive')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> archiveArticles(@Valid @RequestBody CmsArticleBatchReqVO reqVO) {
        articleService.archiveArticles(reqVO.getIds());
        return success(true);
    }

    @PutMapping("/offline-list")
    @Operation(summary = "批量下线 CMS 文章")
    @PreAuthorize("@ss.hasPermission('cms:article:offline')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> offlineArticles(@Valid @RequestBody CmsArticleBatchReqVO reqVO) {
        articleService.offlineArticles(reqVO.getIds());
        return success(true);
    }

    @PutMapping("/sticky")
    @Operation(summary = "批量置顶 CMS 文章")
    @PreAuthorize("@ss.hasPermission('cms:article:sticky')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> stickyArticles(@Valid @RequestBody CmsArticleStickyReqVO reqVO) {
        articleService.stickyArticles(reqVO.getIds(), reqVO.getStickyLevel(), reqVO.getStickyExpireTime());
        return success(true);
    }

    @PutMapping("/move-order")
    @Operation(summary = "调整 CMS 文章排序")
    @PreAuthorize("@ss.hasPermission('cms:article:update-order')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> moveArticleOrder(@Valid @RequestBody CmsArticleMoveReqVO reqVO) {
        articleService.moveArticleOrder(reqVO.getFromId(), reqVO.getToId());
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得 CMS 文章")
    @Parameter(name = "id", description = "文章编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('cms:article:query')")
    public CommonResult<CmsArticleRespVO> getArticle(@RequestParam("id") Long id) {
        CmsArticleDO article = articleService.getArticle(id);
        CmsArticleExtensionDO articleExtension = articleService.getArticleExtension(id);
        return success(buildRespVO(article, articleExtension));
    }

    // TODO @AI：是不是：是不是搞个 getArticleListByName？
    @GetMapping("/check-title")
    @Operation(summary = "检查 CMS 文章标题是否重复")
    @PreAuthorize("@ss.hasPermission('cms:article:query')")
    public CommonResult<Boolean> checkArticleTitle(@RequestParam("siteId") Long siteId,
                                                   @RequestParam("title") @NotBlank String title,
                                                   @RequestParam(value = "excludeId", required = false) Long excludeId) {
        CmsArticleListReqVO reqVO = new CmsArticleListReqVO();
        reqVO.setSiteId(siteId);
        reqVO.setTitleEq(title.trim());
        reqVO.setExcludeId(excludeId);
        return success(!articleService.getArticleList(reqVO, 0, 1).isEmpty());
    }

    // TODO @AI：获取 list 这么大的接口，返回所有的文章，会不会有点重？
    @GetMapping("/list")
    @Operation(summary = "获得 CMS 文章列表")
    @PreAuthorize("@ss.hasPermission('cms:article:query')")
    public CommonResult<List<CmsArticleRespVO>> getArticleList(@Valid CmsArticleListReqVO listReqVO) {
        List<CmsArticleDO> list = articleService.getArticleList(listReqVO);
        return success(buildRespVOList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得 CMS 文章分页")
    @PreAuthorize("@ss.hasPermission('cms:article:query')")
    public CommonResult<PageResult<CmsArticleRespVO>> getArticlePage(@Valid CmsArticleListReqVO pageReqVO) {
        PageResult<CmsArticleDO> pageResult = articleService.getArticlePage(pageReqVO);
        return success(new PageResult<>(buildRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    // TODO @AI：至少使用 pageParam 参数把？
    @GetMapping("/audit-page")
    @Operation(summary = "获得当前用户待审核的 CMS 文章分页")
    @PreAuthorize("@ss.hasPermission('cms:article:audit')")
    public CommonResult<PageResult<CmsArticleRespVO>> getArticleAuditPage(@RequestParam(defaultValue = "1") Integer pageNo,
                                                                          @RequestParam(defaultValue = "10") Integer pageSize) {
        // TODO @AI：是不是从 CmsArticleRespVO 查询，更合理呀？如果这样，CmsOptionalBpmProcessService 是必须的，不要是可选的；
        CmsOptionalBpmProcessService.TaskPage taskPage = optionalBpmProcessService.getTodoTaskPage(
                getLoginUserId(), pageNo, pageSize, BPM_BUSINESS_KEY_ARTICLE_PREFIX);
        if (taskPage.list().isEmpty()) {
            return success(PageResult.empty());
        }
        List<Long> articleIds = taskPage.list().stream().map(task -> parseArticleId(task.businessKey()))
                .filter(Objects::nonNull).distinct().toList();
        CmsArticleListReqVO reqVO = new CmsArticleListReqVO();
        reqVO.setIds(articleIds);
        Map<Long, CmsArticleRespVO> articleMap = buildRespVOList(articleService.getArticleList(reqVO)).stream()
                .collect(Collectors.toMap(CmsArticleRespVO::getId, article -> article));
        List<CmsArticleRespVO> list = taskPage.list().stream().map(task -> {
            CmsArticleRespVO article = articleMap.get(parseArticleId(task.businessKey()));
            if (article != null) {
                article.setAuditTaskId(task.id());
                article.setAuditTaskName(task.name());
                article.setAuditCreateTime(task.createTime());
            }
            return article;
        }).filter(Objects::nonNull).toList();
        return success(new PageResult<>(list, taskPage.total()));
    }

    @GetMapping("/status-count")
    @Operation(summary = "获得 CMS 文章各状态数量")
    @PreAuthorize("@ss.hasPermission('cms:article:query')")
    public CommonResult<List<CmsArticleStatusCountRespVO>> getArticleStatusCount(
            @Valid CmsArticleListReqVO listReqVO) {
        Map<Integer, Long> countMap = articleService.getArticleStatusCount(listReqVO);
        // TODO @AI：convertList？甚至是不是不用 CmsArticleStatusCountRespVO？直接 map 返回就行了呀？
        return success(countMap.entrySet().stream()
                .map(entry -> new CmsArticleStatusCountRespVO(entry.getKey(), entry.getValue()))
                .toList());
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出 CMS 文章 Excel")
    @PreAuthorize("@ss.hasPermission('cms:article:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportArticleExcel(@Valid CmsArticleListReqVO listReqVO,
                                   HttpServletResponse response) throws IOException {
        List<CmsArticleDO> list = articleService.getArticleList(listReqVO);
        ExcelUtils.write(response, "CMS 文章.xls", "数据", CmsArticleRespVO.class, buildRespVOList(list));
    }

    private List<CmsArticleRespVO> buildRespVOList(List<CmsArticleDO> articles) {
        Set<Long> articleIds = convertSet(articles, CmsArticleDO::getId);
        Map<Long, CmsArticleExtensionDO> extensionMap = articleService.getArticleExtensionMap(articleIds);
        Map<Long, List<String>> tagNameListMap = articleService.getArticleTagNameListMap(articleIds);
        Map<Long, List<Long>> blockIdListMap = blockItemService.getBlockIdListMapByArticleIds(articleIds);
        List<CmsArticleRespVO> respList = BeanUtils.toBean(articles, CmsArticleRespVO.class, respVO -> {
            fillExtension(respVO, extensionMap.get(respVO.getId()));
            fillTagNames(respVO, tagNameListMap.get(respVO.getId()));
            fillBlockIds(respVO, blockIdListMap.get(respVO.getId()));
        });
        fillRelationNames(respList);
        return respList;
    }

    // TODO @AI：这个多余的？
    private Long parseArticleId(String businessKey) {
        if (businessKey == null || !businessKey.startsWith(BPM_BUSINESS_KEY_ARTICLE_PREFIX)) {
            return null;
        }
        try {
            return Long.valueOf(businessKey.substring(BPM_BUSINESS_KEY_ARTICLE_PREFIX.length()));
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    // TODO @AI：是不是就是 buildRespVOList 伊特个数的，不用单独处理呀？
    private CmsArticleRespVO buildRespVO(CmsArticleDO article, CmsArticleExtensionDO articleExtension) {
        CmsArticleRespVO respVO = BeanUtils.toBean(article, CmsArticleRespVO.class, item -> {
            fillExtension(item, articleExtension);
            fillTagNames(item, articleService.getArticleTagNameList(item.getId()));
            fillBlockIds(item, blockItemService.getBlockIdListByArticleId(item.getId()));
        });
        fillRelationNames(List.of(respVO));
        return respVO;
    }

    // TODO @AI：一次性，是不是融合过去？
    private void fillRelationNames(List<CmsArticleRespVO> respList) {
        if (respList.isEmpty()) {
            return;
        }
        // TODO @AI：convertSet；然后 getChannelMap default 方法；
        Set<Long> channelIds = respList.stream().map(CmsArticleRespVO::getChannelId)
                .filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Long> deptIds = respList.stream().map(CmsArticleRespVO::getDeptId)
                .filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Long> userIds = new HashSet<>();
        // TODO @AI：CollectionUtils，stream 多个拼接；
        respList.forEach(respVO -> {
            // TODO @AI：numberutils pareseLong
            addUserId(userIds, respVO.getCreator());
            addUserId(userIds, respVO.getUpdater());
        });
        Map<Long, CmsChannelDO> channelMap = channelIds.isEmpty() ? Map.of()
                : convertMap(channelService.getChannelListByIds(channelIds), CmsChannelDO::getId);
        // TODO @AI：类似 convertMap；deptApi 在别的分支，已经做了判空；
        Map<Long, DeptRespDTO> deptMap = deptIds.isEmpty() ? Map.of() : deptApi.getDeptMap(deptIds);
        // TODO @AI：类似 convertMap；adminUserApi 在别的分支，已经做了判空；
        Map<Long, AdminUserRespDTO> userMap = userIds.isEmpty() ? Map.of() : adminUserApi.getUserMap(userIds);
        respList.forEach(respVO -> {
            // TODO @AI：findandthne
            CmsChannelDO channel = respVO.getChannelId() == null ? null : channelMap.get(respVO.getChannelId());
            respVO.setChannelName(channel != null ? channel.getName() : null);
            DeptRespDTO dept = respVO.getDeptId() == null ? null : deptMap.get(respVO.getDeptId());
            respVO.setDeptName(dept != null ? dept.getName() : null);
            // TODO @AI：numberutils pareseLong；findandthne；
            Long creatorId = parseUserId(respVO.getCreator());
            AdminUserRespDTO creator = creatorId == null ? null : userMap.get(creatorId);
            respVO.setCreatorName(creator != null ? creator.getNickname() : null);
            // TODO @AI：numberutils pareseLong；findandthne；
            Long updaterId = parseUserId(respVO.getUpdater());
            AdminUserRespDTO updater = updaterId == null ? null : userMap.get(updaterId);
            respVO.setUpdaterName(updater != null ? updater.getNickname() : null);
        });
    }

    private static void addUserId(Set<Long> userIds, String value) {
        Long userId = parseUserId(value);
        if (userId != null) {
            userIds.add(userId);
        }
    }

    private static Long parseUserId(String value) {
        if (value == null) {
            return null;
        }
        try {
            return Long.valueOf(value);
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    // TODO @AI：是不是 inline 进去？
    private void fillExtension(CmsArticleRespVO respVO, CmsArticleExtensionDO articleExtension) {
        if (respVO == null || articleExtension == null) {
            return;
        }
        BeanUtils.copyProperties(articleExtension, respVO);
    }

    // TODO @AI：是不是 inline 进去？
    private void fillTagNames(CmsArticleRespVO respVO, List<String> tagNames) {
        if (respVO == null) {
            return;
        }
        respVO.setTagNames(tagNames);
    }

    // TODO @AI：是不是 inline 进去？
    private void fillBlockIds(CmsArticleRespVO respVO, List<Long> blockIds) {
        if (respVO == null) {
            return;
        }
        respVO.setBlockIds(blockIds == null ? List.of() : blockIds);
    }

}
