package cn.iocoder.yudao.module.map.dal.mysql.pois;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisIndoorDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 高德POI室内信息 Mapper
 *
 * @author AN
 */
@Mapper
public interface PoisIndoorMapper extends BaseMapperX<PoisIndoorDO> {

    default PoisIndoorDO selectByPoisId(Long poisId) {
        return selectOne(PoisIndoorDO::getPoisId, poisId);
    }

    default int deleteByPoisId(Long poisId) {
        return delete(PoisIndoorDO::getPoisId, poisId);
    }

}
