package com.jyc.module.pelegant.service;

import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import org.springframework.web.multipart.MultipartFile;

public interface ResumeParserService {
    /**
     * 解析简历文件并转换为ResumeDO对象
     * @param file 简历文件
     * @param modelType 模型类型(openai/deepseek)
     * @return 解析后的简历数据
     */
    ResumeDO parseResume(MultipartFile file, String modelType);
}
