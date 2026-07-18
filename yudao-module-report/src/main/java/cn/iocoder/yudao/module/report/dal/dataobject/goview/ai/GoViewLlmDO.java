package cn.iocoder.yudao.module.report.dal.dataobject.goview.ai;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.mybatis.core.type.EncryptTypeHandler;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * GoView 大模型配置表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_llm", autoResultMap = true)
@KeySequence("report_go_view_llm_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewLlmDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 模型名称
     */
    private String modelName;
    /**
     * 模型类型
     */
    private String modelType;
    /**
     * API 密钥（加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class)
    private String apiKey;
    /** 百度千帆等模型使用的 Secret Key（加密存储）。 */
    @TableField(typeHandler = EncryptTypeHandler.class)
    private String secretKey;
    /**
     * 基础 URL
     */
    private String baseUrl;
    /**
     * 图标
     */
    private String icon;
    /** 每 1000 token 计费价格（元）。 */
    private BigDecimal amount;
    /**
     * 是否默认
     */
    private Boolean isDefault;
    /**
     * 最大 Token 数
     */
    private Integer maxTokens;
    /**
     * 温度参数
     */
    private BigDecimal temperature;
    /**
     * 备注
     */
    private String remark;
}
