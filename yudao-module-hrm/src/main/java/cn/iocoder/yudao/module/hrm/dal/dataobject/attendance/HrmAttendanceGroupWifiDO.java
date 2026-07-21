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

/**
 * HRM 考勤组 WiFi DO
 *
 * @author 芋道源码
 */
@TableName("hrm_attendance_group_wifi")
@KeySequence("hrm_attendance_group_wifi_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmAttendanceGroupWifiDO extends BaseDO {

    /**
     * 考勤组 WiFi 编号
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
     * WiFi 名称
     */
    private String ssid;
    /**
     * MAC 地址
     */
    private String mac;

}
