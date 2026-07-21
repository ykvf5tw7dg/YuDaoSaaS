package cn.iocoder.yudao.module.hrm.enums.employee;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HRM 员工档案字段枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeArchiveFieldEnum {

    EMPLOYEE_NAME("employeeName", "员工姓名", 1, "基本信息", true, true, false),
    COUNTRY("country", "国家或地区", 1, "基本信息", true, true, false),
    NATION("nation", "民族", 1, "基本信息", true, true, false),
    ID_TYPE("idType", "证件类型", 1, "基本信息", true, true, false),
    ID_NUMBER("idNumber", "证件号码", 1, "基本信息", true, true, false),
    SEX("sex", "性别", 1, "基本信息", true, true, false),
    NATIVE_PLACE("nativePlace", "籍贯", 1, "基本信息", true, true, false),
    DATE_OF_BIRTH("dateOfBirth", "出生时间", 1, "基本信息", true, true, false),
    BIRTHDAY_TYPE("birthdayType", "生日历法", 1, "基本信息", true, true, false),
    BIRTHDAY("birthday", "生日", 1, "基本信息", true, true, false),
    AGE("age", "年龄", 1, "基本信息", true, false, true),
    HIGHEST_EDUCATION("highestEducation", "最高学历", 1, "基本信息", true, true, false),

    MOBILE("mobile", "手机号", 2, "通讯信息", true, true, false),
    EMAIL("email", "邮箱", 2, "通讯信息", true, true, false),
    ADDRESS("address", "户籍地址", 2, "通讯信息", true, true, false);

    /**
     * 字段名
     */
    private final String fieldName;
    /**
     * 字段标题
     */
    private final String name;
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
     * 默认是否允许员工编辑
     */
    private final Boolean defaultEditable;
    /**
     * 是否锁定编辑
     */
    private final Boolean editableLocked;

    public static HrmEmployeeArchiveFieldEnum valueOfFieldName(String fieldName) {
        return ArrayUtil.firstMatch(item -> item.getFieldName().equals(fieldName), values());
    }

}
