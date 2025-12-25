package cn.iocoder.yudao.module.iot.dal.mysql.config;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.iot.dal.dataobject.config.IotConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * IoT 配置 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface IotConfigMapper extends BaseMapperX<IotConfigDO> {

    /**
     * 根据配置键查询配置
     *
     * @param configKey 配置键
     * @return 配置信息
     */
    default IotConfigDO selectByConfigKey(String configKey) {
        return selectOne(IotConfigDO::getConfigKey, configKey);
    }

}
