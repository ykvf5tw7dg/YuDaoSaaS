package com.jyc.module.recruit.llm.prompts;

import com.alibaba.fastjson.JSON;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 简历-公司匹配提示词
 * 根据简历信息推荐匹配的公司
 */
public class ResumeCompanyMatchPrompt {

    /**
     * 获取简历-公司匹配提示词
     * @param resumeData 简历数据（Map格式）
     * @param companies 公司列表数据
     * @return 完整提示词
     */
    public static String getPrompt(Map<String, Object> resumeData, List<Map<String, Object>> companies) {
        String resumeJson = JSON.toJSONString(resumeData);
        String companiesJson = JSON.toJSONString(companies);

        return "你是一位专业的猎头顾问，擅长根据候选人的简历为其推荐最匹配的公司。\n\n" +
                "以下是候选人的简历信息：\n" +
                resumeJson + "\n\n" +
                "以下是可选的公司列表：\n" +
                companiesJson + "\n\n" +
                "请根据候选人的简历信息，评估每家公司的匹配程度，从以下四个维度进行评分（0-100分）：\n" +
                "1. industryMatch（行业匹配度）：候选人工作经历/技能与公司所在行业的匹配程度\n" +
                "2. skillMatch（技能匹配度）：候选人核心技能与公司产品/技术方向的匹配程度\n" +
                "3. cultureMatch（文化匹配度）：候选人的背景、价值观与公司工作氛围/团队文化的匹配程度\n" +
                "4. growthPotential（发展潜力）：候选人在该公司的职业发展空间和成长机会\n\n" +
                "请严格按照以下JSON格式返回结果，不要包含任何其他文字说明：\n" +
                "{\n" +
                "  \"list\": [\n" +
                "    {\n" +
                "      \"companyId\": 公司ID,\n" +
                "      \"companyName\": \"公司名称\",\n" +
                "      \"industry\": \"行业\",\n" +
                "      \"companySize\": \"公司规模\",\n" +
                "      \"totalScore\": 总分(0-100的整数),\n" +
                "      \"dimensionScores\": {\n" +
                "        \"industryMatch\": 行业匹配度(0-100的整数),\n" +
                "        \"skillMatch\": 技能匹配度(0-100的整数),\n" +
                "        \"cultureMatch\": 文化匹配度(0-100的整数),\n" +
                "        \"growthPotential\": 发展潜力(0-100的整数)\n" +
                "      },\n" +
                "      \"matchReason\": \"简要说明推荐理由（一句话）\"\n" +
                "    }\n" +
                "  ],\n" +
                "  \"total\": 匹配公司总数\n" +
                "}\n\n" +
                "要求：\n" +
                "1. 按totalScore从高到低排序\n" +
                "2. 只推荐totalScore >= 40的公司\n" +
                "3. 评分要有区分度，不要所有公司都给高分\n" +
                "4. 最多返回10家最匹配的公司\n" +
                "5. 如果没有匹配的公司，返回空列表";
    }
}
