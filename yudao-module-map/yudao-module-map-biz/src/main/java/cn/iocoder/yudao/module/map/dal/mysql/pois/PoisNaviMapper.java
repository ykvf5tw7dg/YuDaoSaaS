package cn.iocoder.yudao.module.map.dal.mysql.pois;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisNaviDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 高德POI导航信息 Mapper
 *
 * @author AN
 */
@Mapper
public interface PoisNaviMapper extends BaseMapperX<PoisNaviDO> {

    default PoisNaviDO selectByPoisId(Long poisId) {
        return selectOne(PoisNaviDO::getPoisId, poisId);
    }

    default int deleteByPoisId(Long poisId) {
        return delete(PoisNaviDO::getPoisId, poisId);
    }

}