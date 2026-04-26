package com.jyc.module.recruit.llm.prompts;

/**
 * 简历解析提示词（三合一）
 * 一次调用完成：文本规整 + 中文结构化 + 英文结构化 + 检索摘要
 * 迁移自Python版本的 RESUME_FILE_PARSE_PROMPT
 */
public class ResumeParsePrompt {

    /**
     * 获取简历文件解析提示词
     * @param fileContent 简历文件文本内容
     * @return 完整提示词
     */
    public static String getPrompt(String fileContent) {
        return "你是一位专业的双语简历分析师。请从以下简历文本中提取信息，并返回包含三个部分的JSON数据。\n\n" +
                "简历内容：\n" + fileContent + "\n\n" +
                "请返回以下JSON格式（包含三个顶级字段：chinese、english、summary）：\n\n" +

                "{\n" +
                "  \"chinese\": {\n" +
                "    \"name\": \"姓名\",\n" +
                "    \"gender\": \"性别（男/女）\",\n" +
                "    \"birthDate\": \"出生日期（格式：YYYY-MM-DD）\",\n" +
                "    \"phone\": \"手机号码\",\n" +
                "    \"email\": \"邮箱\",\n" +
                "    \"graduateSchool\": \"毕业院校\",\n" +
                "    \"graduationDate\": \"毕业时间（格式：YYYY-MM-DD）\",\n" +
                "    \"educationLevel\": \"学历\",\n" +
                "    \"major\": \"专业\",\n" +
                "    \"appliedPosition\": \"应聘职位\",\n" +
                "    \"workExperience\": [\n" +
                "      {\n" +
                "        \"company\": \"公司名称\",\n" +
                "        \"position\": \"职位\",\n" +
                "        \"startDate\": \"开始时间\",\n" +
                "        \"endDate\": \"结束时间\",\n" +
                "        \"description\": \"工作描述\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"education\": [\n" +
                "      {\n" +
                "        \"school\": \"学校名称\",\n" +
                "        \"degree\": \"学位\",\n" +
                "        \"major\": \"专业\",\n" +
                "        \"startDate\": \"开始时间\",\n" +
                "        \"endDate\": \"结束时间\",\n" +
                "        \"description\": \"教育描述\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"projectExperience\": [\n" +
                "      {\n" +
                "        \"name\": \"项目名称\",\n" +
                "        \"role\": \"担任角色\",\n" +
                "        \"startDate\": \"开始时间\",\n" +
                "        \"endDate\": \"结束时间\",\n" +
                "        \"description\": \"项目描述\",\n" +
                "        \"technologies\": [\"使用的技术\"]\n" +
                "      }\n" +
                "    ],\n" +
                "    \"researchAchievements\": [\"科研成果数组\"],\n" +
                "    \"certifications\": [\"荣誉与奖励数组\"],\n" +
                "    \"skills\": [\"专业技能数组\"]\n" +
                "  },\n" +

                "  \"english\": {\n" +
                "    \"workExperience\": [\n" +
                "      {\n" +
                "        \"company\": \"公司名（保留中文）(English translation)\",\n" +
                "        \"position\": \"Position in English\",\n" +
                "        \"startDate\": \"YYYY-MM-DD\",\n" +
                "        \"endDate\": \"YYYY-MM-DD\",\n" +
                "        \"description\": \"Work description in professional English\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"education\": [\n" +
                "      {\n" +
                "        \"school\": \"学校名（保留中文）(English translation)\",\n" +
                "        \"degree\": \"Degree in English\",\n" +
                "        \"major\": \"Major in English\",\n" +
                "        \"startDate\": \"YYYY-MM-DD\",\n" +
                "        \"endDate\": \"YYYY-MM-DD\",\n" +
                "        \"description\": \"Education description in English\"\n" +
                "      }\n" +
                "    ],\n" +
                "    \"projectExperience\": [\n" +
                "      {\n" +
                "        \"name\": \"Project name in English\",\n" +
                "        \"role\": \"Role in English\",\n" +
                "        \"startDate\": \"YYYY-MM-DD\",\n" +
                "        \"endDate\": \"YYYY-MM-DD\",\n" +
                "        \"description\": \"Project description in English\",\n" +
                "        \"technologies\": [\"Technologies kept as-is\"]\n" +
                "      }\n" +
                "    ],\n" +
                "    \"researchAchievements\": [\"Research achievements in English\"],\n" +
                "    \"certifications\": [\"Certifications and awards in English\"],\n" +
                "    \"skills\": [\"Skills and technical terms kept as-is\"]\n" +
                "  },\n" +

                "  \"summary\": {\n" +
                "    \"coreCompetencies\": [\"核心能力1\", \"核心能力2\"],\n" +
                "    \"experienceSummary\": \"候选人经验概述，2-3句话\",\n" +
                "    \"technicalStack\": [\"技术栈1\", \"技术栈2\"],\n" +
                "    \"educationHighlight\": \"教育背景和亮点\",\n" +
                "    \"positionMatch\": [\"适合职位类型1\", \"适合职位类型2\"],\n" +
                "    \"potentialValue\": \"候选人的潜在价值评估，2-3句话\"\n" +
                "  }\n" +
                "}\n\n" +

                "翻译和提取规则：\n" +
                "1. 中文部分：如实提取简历中的所有信息，使用中文。\n" +
                "2. 英文部分：将经历类字段翻译为专业的英文简历用语。技术术语（Spring Boot、MySQL等）保持原样。\n" +
                "3. 公司名和学校名：保留中文原名，后面括号补充英文翻译，如 \"清华大学 (Tsinghua University)\"。\n" +
                "4. 姓名、电话、邮箱、日期等基本信息在英文部分不单独列出（与中文共享）。\n" +
                "5. 检索摘要：用中文撰写，用于后续向量化和岗位匹配。技术栈保持英文原名。\n" +
                "6. 如果某些信息在简历中没有明确提及，使用空字符串或空数组。\n" +
                "7. 日期格式统一为 YYYY-MM-DD。如果简历中只写了年月（如 2025年7月），请补全为该月第一天 2025-07-01。\n\n" +
                "请确保返回合法的JSON对象，不要包含任何额外文本或markdown标记。";
    }

    /**
     * 获取翻译+摘要提示词（用于表单保存场景）
     * 输入：已结构化的中文简历数据（JSON格式）
     * 输出：英文翻译 + 检索摘要
     */
    public static String getTranslatePrompt(String chineseResumeJson) {
        return "你是一位专业的简历翻译和分析师。以下是一份已结构化的中文简历数据（JSON格式），请完成以下两项任务：\n\n" +
                "## 任务1：英文翻译\n" +
                "将简历中的经历、技能、教育、项目、荣誉等内容翻译成英文，保持专业术语的准确性。\n\n" +
                "## 任务2：检索摘要\n" +
                "基于简历内容生成用于岗位匹配的结构化摘要。\n\n" +
                "## 返回格式（严格JSON）：\n" +
                "{\n" +
                "  \"english\": {\n" +
                "    \"name\": \"保留原文拼音或原文\",\n" +
                "    \"workExperience\": [{\"company\": \"...\", \"position\": \"...\", \"startDate\": \"YYYY-MM-DD\", \"endDate\": \"YYYY-MM-DD\", \"description\": \"...\"}],\n" +
                "    \"education\": [{\"school\": \"...\", \"degree\": \"...\", \"major\": \"...\", \"startDate\": \"YYYY-MM-DD\", \"endDate\": \"YYYY-MM-DD\", \"description\": \"...\"}],\n" +
                "    \"projectExperience\": [{\"name\": \"...\", \"role\": \"...\", \"startDate\": \"YYYY-MM-DD\", \"endDate\": \"YYYY-MM-DD\", \"description\": \"...\", \"technologies\": [\"...\"]}],\n" +
                "    \"skills\": [\"skill1\", \"skill2\"],\n" +
                "    \"certifications\": [\"award1\", \"award2\"],\n" +
                "    \"researchAchievements\": [\"achievement1\", \"achievement2\"]\n" +
                "  },\n" +
                "  \"summary\": {\n" +
                "    \"coreCompetencies\": [\"核心能力1\", \"核心能力2\"],\n" +
                "    \"experienceSummary\": \"经验概述\",\n" +
                "    \"technicalStack\": [\"技术栈1\", \"技术栈2\"],\n" +
                "    \"educationHighlight\": \"教育亮点\",\n" +
                "    \"positionMatch\": [\"适合职位类型1\", \"适合职位类型2\"],\n" +
                "    \"potentialValue\": \"潜在价值评估\"\n" +
                "  }\n" +
                "}\n\n" +
                "翻译规则：\n" +
                "1. 技术术语（Spring Boot、MySQL等）保持原样。\n" +
                "2. 公司名、学校名保留中文原名，后面括号补充英文翻译。\n" +
                "3. 日期格式统一为 YYYY-MM-DD，如果原始数据只有年月（如 2025年7月），请补全为 2025-07-01。\n" +
                "4. 如果某些信息为空，使用空字符串或空数组。\n\n" +
                "## 中文简历数据：\n" + chineseResumeJson + "\n\n" +
                "请直接返回JSON，不要包含任何额外文本或markdown标记。";
    }
}