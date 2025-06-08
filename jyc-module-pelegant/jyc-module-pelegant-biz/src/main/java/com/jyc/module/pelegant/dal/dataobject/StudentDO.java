package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 学生信息 DO
 */
@TableName("pelegant_student")
@Data
public class StudentDO extends BaseDO {

    @TableId
    private Long id;

    /**
     * 学号
     */
    private String studentId;
    /**
     * 姓名
     */
    private String name;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 专业
     */
    private String major;
    /**
     * 年级
     */
    private String grade;
    /**
     * 性别
     */
    private String gender;
    /**
     * 状态
     * 1 - active
     * 2 - inactive
     * 3 - graduated
     */
    private Integer status;
    /**
     * 就业状态
     */
    private String employmentStatus;
}
