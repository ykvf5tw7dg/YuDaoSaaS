package cn.iocoder.yudao.module.map.dal.mysql.keywordsearch;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisNaviDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 导航信息 Mapper
 *
 * @author AN
 */
@Mapper
public interface PoisNaviMapper extends BaseMapperX<PoisNaviDO> {

    default PoisNaviDO selectByKeySearchId(Long keySearchId) {
        return selectOne(PoisNaviDO::getKeySearchId, keySearchId);
    }

    default int deleteByKeySearchId(Long keySearchId) {
        return delete(PoisNaviDO::getKeySearchId, keySearchId);
    }

}