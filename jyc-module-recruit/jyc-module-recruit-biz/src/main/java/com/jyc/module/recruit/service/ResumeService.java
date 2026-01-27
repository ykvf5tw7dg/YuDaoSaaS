package com.jyc.module.recruit.service;

import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;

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
    Map<String, Object> getResumesPaginated(int page, int limit, Map<String, Object> queryParams);

    /**
     * 根据ID获取简历
     */
    ResumeDO getResumeById(Integer resumeId);

    /**
     * 创建简历
     */
    ResumeDO createResume(Map<String, Object> request);

    /**
     * 更新简历
     */
    ResumeDO updateResume(Integer resumeId, Map<String, Object> request);

    /**
     * 删除简历
     */
    boolean deleteResume(Integer resumeId);

    /**
     * 获取简历LLM标准化分析结果
     */
    ResumeAnalysisDO getResumeLLMStandardize(Integer resumeId);

    /**
     * 解析简历文件
     */
    Map<String, Object> parseResumeFile(String fileContent);
}
