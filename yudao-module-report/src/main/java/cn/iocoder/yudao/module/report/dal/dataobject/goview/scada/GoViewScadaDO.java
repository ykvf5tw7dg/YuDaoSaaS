package cn.iocoder.yudao.module.report.dal.dataobject.goview.scada;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.mybatis.core.type.EncryptTypeHandler;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 组态设备表
 *
 * 用于管理 IoT 组态设备的连接配置，支持设备密钥和密码的加密存储
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_scada", autoResultMap = true)
@KeySequence("report_go_view_scada_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewScadaDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 设备名称
     */
    private String name;
    /**
     * 产品 Key
     */
    private String productKey;
    /**
     * 设备名称（IoT 平台注册名称）
     */
    private String deviceName;
    /**
     * 设备密钥（加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class)
    private String deviceSecret;
    /**
     * 认证类型
     *
     * 0 - 密钥认证
     * 1 - 用户名密码认证
     */
    private Integer authType;
    /**
     * 用户名（认证类型为密码认证时使用）
     */
    private String username;
    /**
     * 密码（加密存储，认证类型为密码认证时使用）
     */
    @TableField(typeHandler = EncryptTypeHandler.class)
    private String password;
    /**
     * 数据采集间隔（秒）
     */
    private Integer pollInterval;
    /**
     * 扩展参数（JSON 格式）
     */
    private String params;
    /**
     * 设备状态
     *
     * 0 - 离线
     * 1 - 在线
     */
    private Integer deviceStatus;
    /**
     * 备注
     */
    private String remark;
}
