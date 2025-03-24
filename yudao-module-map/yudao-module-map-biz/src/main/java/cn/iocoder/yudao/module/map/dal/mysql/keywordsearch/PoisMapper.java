package cn.iocoder.yudao.module.map.dal.mysql.keywordsearch;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 基础信息 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface PoisMapper extends BaseMapperX<PoisDO> {

    default PoisDO selectByKeySearchId(Long keySearchId) {
        return selectOne(PoisDO::getKeySearchId, keySearchId);
    }

    default int deleteByKeySearchId(Long keySearchId) {
        return delete(PoisDO::getKeySearchId, keySearchId);
    }

}