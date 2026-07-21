package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * HRM 员工字段配置值 VO
 *
 * @author 芋道源码
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeFieldConfigValueVO {

    /**
     * 字段名称
     */
    private String name;
    /**
     * 是否显示
     */
    private Boolean visible;
    /**
     * 是否允许员工编辑
     */
    private Boolean editable;

}
