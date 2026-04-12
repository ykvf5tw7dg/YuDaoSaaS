package com.jyc.module.recruit.validator;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * 简历数据验证器
 * 验证和标准化简历数据格式（统一使用驼峰命名）
 */
@Component
@Slf4j
public class ResumeDataValidator {

    /**
     * 手机号码正则（11位数字）
     */
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");

    /**
     * 邮箱正则
     */
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]+$");

    /**
     * 日期正则（YYYY-MM-DD）
     */
    private static final Pattern DATE_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    /**
     * 有效学历列表
     */
    private static final List<String> VALID_EDUCATION_LEVELS = Arrays.asList(
            "大专", "本科", "硕士", "博士", "高中", "中专", "初中", "其他"
    );

    /**
     * 有效性别列表
     */
    private static final List<String> VALID_GENDERS = Arrays.asList("男", "女");

    /**
     * 验证和修复简历数据（驼峰命名）
     * @param data 原始简历数据
     * @return 修复后的简历数据
     */
    public Map<String, Object> validateAndFix(Map<String, Object> data) {
        if (data == null) {
            return data;
        }

        // 日期格式标准化
        fixDateField(data, "birthDate");
        fixDateField(data, "graduationDate");

        // 手机号码验证
        fixPhoneField(data);

        // 邮箱格式验证
        fixEmailField(data);

        // 性别标准化
        fixGenderField(data);

        // 学历标准化
        fixEducationLevelField(data);

        // 姓名格式修复
        fixNameField(data);

        // 学校名称格式修复
        fixSchoolField(data);

        // 专业格式修复
        fixMajorField(data);

        // 职位格式修复
        fixAppliedPositionField(data);

        // 确保必需字段存在
        ensureRequiredFields(data);

        log.info("简历数据验证完成 - 字段数: {}", data.size());
        return data;
    }

    /**
     * 修复日期字段格式
     */
    private void fixDateField(Map<String, Object> data, String fieldName) {
        Object value = data.get(fieldName);
        if (value == null) {
            return;
        }

        String dateStr = String.valueOf(value).trim();
        if (dateStr.isEmpty()) {
            return;
        }

        // 检查是否已经是YYYY-MM-DD格式
        if (DATE_PATTERN.matcher(dateStr).matches()) {
            return;
        }

        // 尝试修复常见日期格式
        String fixedDate = fixDateFormat(dateStr);
        if (fixedDate != null) {
            data.put(fieldName, fixedDate);
            log.info("修复日期格式: {} - {} -> {}", fieldName, dateStr, fixedDate);
        } else {
            data.put(fieldName, "");
            log.warn("无法修复日期格式，已清空字段: {} - {}", fieldName, dateStr);
        }
    }

    /**
     * 尝试修复日期格式
     * @param dateStr 原始日期字符串
     * @return YYYY-MM-DD格式日期，或null表示无法修复
     */
    private String fixDateFormat(String dateStr) {
        // 去除可能的中文"年月日"
        dateStr = dateStr.replace("年", "-").replace("月", "-").replace("日", "");
        dateStr = dateStr.replaceAll("[./]", "-");

        // 尝试提取YYYY-MM-DD格式
        Pattern datePattern = Pattern.compile("(\\d{4})-(\\d{1,2})-(\\d{1,2})");
        java.util.regex.Matcher matcher = datePattern.matcher(dateStr);
        if (matcher.find()) {
            String year = matcher.group(1);
            String month = matcher.group(2);
            String day = matcher.group(3);
            // 补齐月份和日期为两位
            month = month.length() == 1 ? "0" + month : month;
            day = day.length() == 1 ? "0" + day : day;
            return year + "-" + month + "-" + day;
        }

        // 尝试只提取年份
        Pattern yearPattern = Pattern.compile("\\d{4}");
        java.util.regex.Matcher yearMatcher = yearPattern.matcher(dateStr);
        if (yearMatcher.find()) {
            return yearMatcher.group() + "-01-01"; // 默认为年初
        }

        return null;
    }

    /**
     * 修复手机号码字段
     */
    private void fixPhoneField(Map<String, Object> data) {
        Object value = data.get("phone");
        if (value == null) {
            return;
        }

        String phone = String.valueOf(value).trim();
        if (phone.isEmpty()) {
            return;
        }

        // 移除所有非数字字符
        String cleanedPhone = phone.replaceAll("\\D", "");
        if (cleanedPhone.length() == 11 && PHONE_PATTERN.matcher(cleanedPhone).matches()) {
            data.put("phone", cleanedPhone);
        } else {
            log.warn("手机号码格式不正确，已清空: {}", phone);
            data.put("phone", "");
        }
    }

    /**
     * 修复邮箱字段
     */
    private void fixEmailField(Map<String, Object> data) {
        Object value = data.get("email");
        if (value == null) {
            return;
        }

        String email = String.valueOf(value).trim();
        if (email.isEmpty()) {
            return;
        }

        // 转换为小写并验证
        email = email.toLowerCase();
        if (EMAIL_PATTERN.matcher(email).matches()) {
            data.put("email", email);
        } else {
            log.warn("邮箱格式不正确，已清空: {}", email);
            data.put("email", "");
        }
    }

    /**
     * 修复性别字段
     */
    private void fixGenderField(Map<String, Object> data) {
        Object value = data.get("gender");
        if (value == null) {
            return;
        }

        String gender = String.valueOf(value).trim().toLowerCase();
        if (gender.isEmpty()) {
            return;
        }

        // 标准化性别值
        if (gender.contains("男") || gender.equals("male") || gender.equals("m")) {
            data.put("gender", "男");
        } else if (gender.contains("女") || gender.equals("female") || gender.equals("f")) {
            data.put("gender", "女");
        } else if (!VALID_GENDERS.contains(gender)) {
            log.warn("性别值无法识别，已清空: {}", gender);
            data.put("gender", "");
        }
    }

    /**
     * 修复学历字段
     */
    private void fixEducationLevelField(Map<String, Object> data) {
        Object value = data.get("educationLevel");
        if (value == null) {
            return;
        }

        String level = String.valueOf(value).trim();
        if (level.isEmpty()) {
            return;
        }

        // 标准化学历值
        level = standardizeEducationLevel(level);
        if (level != null) {
            data.put("educationLevel", level);
        } else {
            log.warn("学历值无法识别: {}", value);
        }
    }

    /**
     * 标准化学历值
     */
    private String standardizeEducationLevel(String level) {
        level = level.toLowerCase();

        if (level.contains("博士") || level.contains("phd") || level.contains("ph.d")) {
            return "博士";
        }
        if (level.contains("硕士") || level.contains("master") || level.contains("研究生")) {
            return "硕士";
        }
        if (level.contains("本科") || level.contains("学士") || level.contains("bachelor") || level.contains("大学")) {
            return "本科";
        }
        if (level.contains("大专") || level.contains("专科") || level.contains("college")) {
            return "大专";
        }
        if (level.contains("中专") || level.contains("职校") || level.contains("技校")) {
            return "中专";
        }
        if (level.contains("高中") || level.contains("high")) {
            return "高中";
        }

        // 如果已经匹配标准值，直接返回
        if (VALID_EDUCATION_LEVELS.contains(level)) {
            return level;
        }

        return null;
    }

    /**
     * 修复姓名字段
     */
    private void fixNameField(Map<String, Object> data) {
        Object value = data.get("name");
        if (value == null) {
            return;
        }
        data.put("name", String.valueOf(value).trim());
    }

    /**
     * 修复学校名称字段
     */
    private void fixSchoolField(Map<String, Object> data) {
        Object value = data.get("graduateSchool");
        if (value == null) {
            return;
        }
        data.put("graduateSchool", String.valueOf(value).trim());
    }

    /**
     * 修复专业字段
     */
    private void fixMajorField(Map<String, Object> data) {
        Object value = data.get("major");
        if (value == null) {
            return;
        }
        data.put("major", String.valueOf(value).trim());
    }

    /**
     * 修复职位字段
     */
    private void fixAppliedPositionField(Map<String, Object> data) {
        Object value = data.get("appliedPosition");
        if (value == null) {
            return;
        }
        data.put("appliedPosition", String.valueOf(value).trim());
    }

    /**
     * 确保必需字段存在（驼峰命名）
     */
    private void ensureRequiredFields(Map<String, Object> data) {
        // 基本信息字段
        ensureField(data, "name", "");
        ensureField(data, "gender", "");
        ensureField(data, "birthDate", "");
        ensureField(data, "phone", "");
        ensureField(data, "email", "");

        // 教育背景字段
        ensureField(data, "graduateSchool", "");
        ensureField(data, "graduationDate", "");
        ensureField(data, "educationLevel", "");
        ensureField(data, "major", "");

        // 其他字段
        ensureField(data, "appliedPosition", "");

        // 数组字段（确保为空列表而不是null）
        if (!data.containsKey("workExperience")) {
            data.put("workExperience", List.of());
        }
        if (!data.containsKey("education")) {
            data.put("education", List.of());
        }
        if (!data.containsKey("projectExperience")) {
            data.put("projectExperience", List.of());
        }
        if (!data.containsKey("skills")) {
            data.put("skills", List.of());
        }
        if (!data.containsKey("certifications")) {
            data.put("certifications", List.of());
        }
        if (!data.containsKey("researchAchievements")) {
            data.put("researchAchievements", List.of());
        }
    }

    private void ensureField(Map<String, Object> data, String fieldName, Object defaultValue) {
        if (!data.containsKey(fieldName)) {
            data.put(fieldName, defaultValue);
        }
    }
}