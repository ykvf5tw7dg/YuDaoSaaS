package com.jyc.module.labor.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import com.jyc.module.labor.dal.dataobject.MailConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 邮件配置 Mapper
 */
@Mapper
public interface MailConfigMapper extends BaseMapperX<MailConfigDO> {

    /**
     * 根据租户ID查询邮件配置
     */
    default MailConfigDO selectByTenantId(Integer tenantId) {
        return selectOne(MailConfigDO::getTenantId, tenantId);
    }

    /**
     * 查询默认邮件配置
     */
    default MailConfigDO selectDefault() {
        return selectOne(MailConfigDO::getIsDefault, true);
    }
}