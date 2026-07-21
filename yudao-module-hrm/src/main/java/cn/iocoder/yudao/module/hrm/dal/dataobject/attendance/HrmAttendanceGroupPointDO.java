package cn.iocoder.yudao.module.hrm.dal.dataobject.attendance;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * HRM 考勤组打卡地点 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_attendance_group_point")
@KeySequence("hrm_attendance_group_point_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmAttendanceGroupPointDO extends BaseDO {

    /**
     * 考勤组打卡地点编号
     */
    @TableId
    private Long id;
    /**
     * 考勤组编号
     *
     * 关联 {@link HrmAttendanceGroupDO#getId()}
     */
    private Long groupId;
    /**
     * 地点名称
     */
    private String name;
    /**
     * 定位地址
     */
    private String address;
    /**
     * 纬度
     */
    private BigDecimal latitude;
    /**
     * 经度
     */
    private BigDecimal longitude;
    /**
     * 有效打卡范围，单位：米
     */
    private Integer range;

}
