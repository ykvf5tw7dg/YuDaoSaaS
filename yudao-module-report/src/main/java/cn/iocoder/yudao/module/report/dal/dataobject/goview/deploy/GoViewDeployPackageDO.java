package cn.iocoder.yudao.module.report.dal.dataobject.goview.deploy;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 部署包表
 */
@TableName(value = "report_go_view_deploy_package", autoResultMap = true)
@KeySequence("report_go_view_deploy_package_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewDeployPackageDO extends BaseDO {

    @TableId
    private Long id;

    private Long projectId;

    private String mode;

    private String versionMode;

    private String fileUrl;

    private Integer status;

    private String errorMsg;
}
