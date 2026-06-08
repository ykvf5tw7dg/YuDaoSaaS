package cn.iocoder.yudao.module.system.dal.dataobject.org;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("sys_org_sync_log_detail")
@KeySequence("sys_org_sync_log_detail_seq")
@TenantIgnore
@Data
@EqualsAndHashCode(callSuper = true)
public class OrgSyncLogDetailDO extends BaseDO {

    @TableId
    private Long id;

    private Long logId;

    private String actionType;

    private String orgCode;

    private String orgName;

    private String parentCode;

    private Integer orgLevel;

    private Integer orgStatus;

    private String changeSummary;
}
