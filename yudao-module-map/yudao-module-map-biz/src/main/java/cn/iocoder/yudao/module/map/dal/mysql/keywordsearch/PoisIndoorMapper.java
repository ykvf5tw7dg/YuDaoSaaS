package cn.iocoder.yudao.module.map.dal.mysql.keywordsearch;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisIndoorDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 室内信息 Mapper
 *
 * @author AN
 */
@Mapper
public interface PoisIndoorMapper extends BaseMapperX<PoisIndoorDO> {

    default PoisIndoorDO selectByKeySearchId(Long keySearchId) {
        return selectOne(PoisIndoorDO::getKeySearchId, keySearchId);
    }

    default int deleteByKeySearchId(Long keySearchId) {
        return delete(PoisIndoorDO::getKeySearchId, keySearchId);
    }

}