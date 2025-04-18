package cn.iocoder.yudao.module.map.dal.mysql.pois;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisBusinessDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 高德POI商业信息 Mapper
 *
 * @author AN
 */
@Mapper
public interface PoisBusinessMapper extends BaseMapperX<PoisBusinessDO> {

    default PoisBusinessDO selectByPoisId(Long poisId) {
        return selectOne(PoisBusinessDO::getPoisId, poisId);
    }

    default int deleteByPoisId(Long poisId) {
        return delete(PoisBusinessDO::getPoisId, poisId);
    }

}