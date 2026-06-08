package cn.iocoder.yudao.module.system.dal.dataobject.org;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("sys_org_sync_log")
@KeySequence("sys_org_sync_log_seq")
@TenantIgnore
@Data
@EqualsAndHashCode(callSuper = true)
public class OrgSyncLogDO extends BaseDO {

    @TableId
    private Long id;

    private String mode;

    private String codeCheck;

    private Integer created;

    private Integer updated;

    private Integer disabled;
}
