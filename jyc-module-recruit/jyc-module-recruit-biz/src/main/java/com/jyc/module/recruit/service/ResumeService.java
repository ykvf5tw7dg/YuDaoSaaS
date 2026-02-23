package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeParseRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;

import java.util.List;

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
     * 创建简历（支持文件上传，响应式）
     *
     * @param request 简历创建请求数据
     * @param resumeFile 简历文件字节数组（可选）
     * @param filename 文件名（如果提供文件）
     * @return 创建的简历数据的Mono
     */
    reactor.core.publisher.Mono<ResumeDO> createResume(ResumeCreateRequest request, byte[] resumeFile, String filename);

    /**
     * 更新简历
     */
    ResumeDO updateResume(Integer resumeId, ResumeUpdateRequest request);

    /**
     * 删除简历
     */
    boolean deleteResume(Integer resumeId);

    /**
     * 获取简历LLM标准化分析结果
     */
    ResumeAnalysisDO getResumeLLMStandardize(Integer resumeId);

    /**
     * 解析简历文件 - 直接转发到Python服务并返回原始响应
     */
    String parseResumeFile(ResumeParseRequest request);

    /**
     * 预览简历附件（返回PDF文件）
     *
     * @param resumeId 简历ID
     * @return PDF文件的字节数组
     */
    byte[] previewResumeAttachment(Integer resumeId);

    /**
     * 根据求职者ID列表查询关联的简历
     *
     * @param recruitUserIds 求职者ID列表
     * @return 简历列表
     */
    List<ResumeDO> getResumesByRecruitUserIds(List<Integer> recruitUserIds);
}
