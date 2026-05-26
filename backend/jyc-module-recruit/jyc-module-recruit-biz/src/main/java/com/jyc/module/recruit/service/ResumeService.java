package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ParseBatchResult;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.dataobject.ResumeEnDO;
import com.jyc.module.recruit.dto.OperationResultDTO;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 简历 Service 接口
 */
public interface ResumeService {

    /**
     * 获取所有简历
     */
    List<ResumeDO> getAllResumes();

    /**
     * 分页查询简历
     */
    PageResult<ResumeDO> getResumesPaginated(ResumePageRequest request);

    /**
     * 根据ID获取简历
     */
    ResumeDO getResumeById(Integer resumeId);

    /**
     * 更新简历
     */
    ResumeDO updateResume(Integer resumeId, ResumeUpdateRequest request, MultipartFile resumeFile);

    /**
     * 删除简历
     * @param resumeId 简历ID
     * @return 操作结果，包含成功/失败状态和错误信息
     */
    OperationResultDTO deleteResume(Integer resumeId);

    /**
     * 根据求职者ID列表查询关联的简历
     *
     * @param recruitUserIds 求职者ID列表
     * @return 简历列表
     */
    List<ResumeDO> getResumesByRecruitUserIds(List<Integer> recruitUserIds);

    /**
     * 解析简历文件（使用LLM提取结构化数据）
     * @param file 简历文件（PDF/DOCX/TXT）
     * @return 解析后的结构化数据
     */
    Map<String, Object> parseResumeFile(MultipartFile file);

    /**
     * 创建简历（直接保存数据）
     * @param request 简历数据
     * @param resumeFile 简历文件（可选，用于保存附件）
     * @return 创建的简历实体
     */
    ResumeDO createResume(ResumeCreateRequest request, MultipartFile resumeFile);

    /**
     * 解析并创建简历（一步完成）
     * @param file 简历文件
     * @return 创建的简历实体
     */
    ResumeDO parseAndCreateResume(MultipartFile file);

    /**
     * 预览简历附件
     * @param resumeId 简历ID
     * @param response HTTP响应，用于输出文件流
     */
    void previewAttachment(Integer resumeId, HttpServletResponse response);

    /**
     * 下载简历附件
     * @param resumeId 简历ID
     * @param response HTTP响应，用于输出文件流
     */
    void downloadAttachment(Integer resumeId, HttpServletResponse response);

    /**
     * 下载格式化简历（LLM提取信息 → 生成标准化PDF）
     * @param resumeId 简历ID
     * @param response HTTP响应，用于输出文件流
     */
    void downloadStandardizedResume(Integer resumeId, boolean maskContact, HttpServletResponse response);

    /**
     * 根据简历ID推荐匹配的公司
     * @param resumeId 简历ID
     * @return 推荐公司列表及评分
     */
    Map<String, Object> recommendCompanies(Integer resumeId);

    /**
     * 对已有简历进行中英双语标准化（旧简历按需转换）
     * @param resumeId 简历ID
     * @return 标准化结果（包含chinese、english、summary三部分）
     */
    Map<String, Object> standardizeResume(Integer resumeId);

    /**
     * 获取英文简历
     * @param resumeId 中文简历ID
     * @return 英文简历实体
     */
    ResumeEnDO getEnglishResume(Integer resumeId);

    /**
     * 批量解析简历文件（并发处理，单文件失败不影响其他文件）
     * @param files 简历文件列表
     * @return 每个文件的解析结果列表（成功和失败混合）
     */
    List<ParseBatchResult> parseResumeFiles(List<MultipartFile> files);

    /**
     * 批量解析简历文件（并发处理，单文件失败不影响其他文件）
     * 支持关联岗位，解析结果会携带岗位信息
     * @param files 简历文件列表
     * @param jobId 关联的岗位ID（可选，为null则不做关联）
     * @return 每个文件的解析结果列表（成功和失败混合）
     */
    List<ParseBatchResult> parseResumeFiles(List<MultipartFile> files, Integer jobId);

    /**
     * 保存异步翻译结果（英文翻译 + 检索摘要）
     * 由 LLMService 的异步任务回调
     * @param resumeId 简历ID
     * @param translationResult LLM翻译结果，包含 english 和 summary 两部分
     */
    void saveEnglishAndSummaryFromTranslation(Integer resumeId, Map<String, Object> translationResult);
}
