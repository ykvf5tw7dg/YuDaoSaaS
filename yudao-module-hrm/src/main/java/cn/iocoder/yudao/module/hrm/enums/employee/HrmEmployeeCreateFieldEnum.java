package cn.iocoder.yudao.module.hrm.enums.employee;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HRM 新建员工字段枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeCreateFieldEnum {

    EMPLOYEE_NAME("employeeName", "员工姓名", 1, "个人信息", true, true),
    USER_ID("userId", "绑定用户", 1, "个人信息", true, false),
    MOBILE("mobile", "手机号", 1, "个人信息", true, true),
    EMAIL("email", "邮箱", 1, "个人信息", true, false),
    COUNTRY("country", "国家或地区", 1, "个人信息", true, false),
    NATION("nation", "民族", 1, "个人信息", true, false),
    ID_TYPE("idType", "证件类型", 1, "个人信息", true, false),
    ID_NUMBER("idNumber", "证件号码", 1, "个人信息", true, false),
    SEX("sex", "性别", 1, "个人信息", true, false),
    NATIVE_PLACE("nativePlace", "籍贯", 1, "个人信息", true, false),
    DATE_OF_BIRTH("dateOfBirth", "出生时间", 1, "个人信息", true, false),
    BIRTHDAY_TYPE("birthdayType", "生日历法", 1, "个人信息", true, false),
    BIRTHDAY("birthday", "生日", 1, "个人信息", true, false),
    AGE("age", "年龄", 1, "个人信息", false, false),
    HIGHEST_EDUCATION("highestEducation", "最高学历", 1, "个人信息", true, false),
    ADDRESS("address", "户籍地址", 1, "个人信息", true, false),

    JOB_NUMBER("jobNumber", "工号", 2, "入职信息", true, false),
    ENTRY_STATUS("entryStatus", "入职状态", 2, "入职信息", true, true),
    DEPT_ID("deptId", "部门", 2, "入职信息", true, false),
    POST_NAME("postName", "职位名称", 2, "入职信息", true, false),
    POST_LEVEL("postLevel", "岗位职级", 2, "入职信息", true, false),
    LEADER_EMPLOYEE_ID("leaderEmployeeId", "直属上级", 2, "入职信息", true, false),
    CHANNEL_ID("channelId", "招聘渠道", 2, "入职信息", true, false),
    TYPE("type", "聘用形式", 2, "入职信息", true, true),
    STATUS("status", "员工状态", 2, "入职信息", true, true),
    ENTRY_DATE("entryDate", "入职日期", 2, "入职信息", true, true),
    PROBATION("probation", "试用期（月）", 2, "入职信息", true, true),
    REGULAR_DATE("regularDate", "转正日期", 2, "入职信息", false, false),
    LEAVE_DATE("leaveDate", "离职时间", 2, "入职信息", false, false),
    COMPANY_AGE_START_DATE("companyAgeStartDate", "司龄起算时间", 2, "入职信息", true, false),
    COMPANY_AGE("companyAge", "司龄（年）", 2, "入职信息", false, false),
    WORK_CITY("workCity", "工作城市", 2, "入职信息", true, false),
    WORK_ADDRESS("workAddress", "工作地点", 2, "入职信息", true, false),
    WORK_DETAIL_ADDRESS("workDetailAddress", "工作详细地址", 2, "入职信息", true, false),
    CANDIDATE_ID("candidateId", "招聘候选人", 2, "入职信息", false, false),
    REMARK("remark", "备注", 2, "入职信息", true, false);

    /**
     * 字段名
     */
    private final String fieldName;
    /**
     * 字段标题
     */
    private final String name;
    // TODO @AI：group 和 groupName 是不是保留一个就好了哈？
    /**
     * 字段分组
     */
    private final Integer group;
    /**
     * 字段分组名称
     */
    private final String groupName;
    /**
     * 默认是否显示
     */
    private final Boolean defaultVisible;
    /**
     * 是否锁定显示
     */
    private final Boolean visibleLocked;

    public static HrmEmployeeCreateFieldEnum valueOfFieldName(String fieldName) {
        return ArrayUtil.firstMatch(item -> item.getFieldName().equals(fieldName), values());
    }

}
