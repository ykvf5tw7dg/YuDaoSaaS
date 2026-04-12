package com.jyc.module.recruit.llm.prompts;

/**
 * 简历解析提示词
 * 迁移自Python版本的 RESUME_FILE_PARSE_PROMPT
 */
public class ResumeParsePrompt {

    /**
     * 获取简历文件解析提示词
     * @param fileContent 简历文件文本内容
     * @return 完整提示词
     */
    public static String getPrompt(String fileContent) {
        return "请从以下简历文件中提取个人信息，并按照指定的JSON格式返回。\n\n" +
                "简历内容：\n" + fileContent + "\n\n" +
                "请提取以下信息：\n\n" +
                "基本信息：\n" +
                "- name: 姓名\n" +
                "- gender: 性别\n" +
                "- birthDate: 出生日期（格式：YYYY-MM-DD）\n" +
                "- phone: 手机号码\n" +
                "- email: 邮箱\n\n" +
                "教育背景：\n" +
                "- graduateSchool: 毕业院校\n" +
                "- graduationDate: 毕业时间（格式：YYYY-MM-DD）\n" +
                "- educationLevel: 学历\n" +
                "- major: 专业\n\n" +
                "求职意向：\n" +
                "- appliedPosition: 应聘职位\n\n" +
                "详细经历：\n" +
                "- workExperience: 工作经历（包括公司名称、职位、工作时间、工作内容等）\n" +
                "- education: 教育背景（详细的教育经历，包括学校、专业、学位、时间等）\n" +
                "- projectExperience: 项目经历（包括项目名称、角色、时间、描述、使用技术等）\n" +
                "- researchAchievements: 科研成果（包括论文、专利、项目等）\n" +
                "- certifications: 荣誉与奖励（包括奖项、证书、荣誉称号等）\n" +
                "- skills: 专业技能（包括技术技能、语言能力、软件工具等）\n\n" +
                "请返回以下JSON格式：\n" +
                "{\n" +
                "    \"name\": \"姓名\",\n" +
                "    \"gender\": \"性别\",\n" +
                "    \"birthDate\": \"出生日期\",\n" +
                "    \"phone\": \"手机号码\",\n" +
                "    \"email\": \"邮箱\",\n" +
                "    \"graduateSchool\": \"毕业院校\",\n" +
                "    \"graduationDate\": \"毕业时间\",\n" +
                "    \"educationLevel\": \"学历\",\n" +
                "    \"major\": \"专业\",\n" +
                "    \"appliedPosition\": \"应聘职位\",\n" +
                "    \"workExperience\": [\n" +
                "        {\n" +
                "            \"company\": \"公司名称\",\n" +
                "            \"position\": \"职位\",\n" +
                "            \"startDate\": \"开始时间\",\n" +
                "            \"endDate\": \"结束时间\",\n" +
                "            \"description\": \"工作描述\"\n" +
                "        }\n" +
                "    ],\n" +
                "    \"education\": [\n" +
                "        {\n" +
                "            \"school\": \"学校名称\",\n" +
                "            \"degree\": \"学位\",\n" +
                "            \"major\": \"专业\",\n" +
                "            \"startDate\": \"开始时间\",\n" +
                "            \"endDate\": \"结束时间\",\n" +
                "            \"description\": \"教育描述\"\n" +
                "        }\n" +
                "    ],\n" +
                "    \"projectExperience\": [\n" +
                "        {\n" +
                "            \"name\": \"项目名称\",\n" +
                "            \"role\": \"担任角色\",\n" +
                "            \"startDate\": \"开始时间\",\n" +
                "            \"endDate\": \"结束时间\",\n" +
                "            \"description\": \"项目描述\",\n" +
                "            \"technologies\": [\"使用的技术\"]\n" +
                "        }\n" +
                "    ],\n" +
                "    \"researchAchievements\": [\"科研成果数组\"],\n" +
                "    \"certifications\": [\"荣誉与奖励数组\"],\n" +
                "    \"skills\": [\"专业技能数组\"]\n" +
                "}\n\n" +
                "如果某些信息在简历中没有明确提及，请使用空字符串。\n" +
                "请确保日期格式为YYYY-MM-DD。\n" +
                "对于详细经历部分，请尽量提取完整的信息，使用自然语言描述。";
    }
}