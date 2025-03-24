package cn.iocoder.yudao.module.map.dal.mysql.keywordsearch;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisBusinessDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商业信息 Mapper
 *
 * @author AN
 */
@Mapper
public interface PoisBusinessMapper extends BaseMapperX<PoisBusinessDO> {

    default PoisBusinessDO selectByKeySearchId(Long keySearchId) {
        return selectOne(PoisBusinessDO::getKeySearchId, keySearchId);
    }

    default int deleteByKeySearchId(Long keySearchId) {
        return delete(PoisBusinessDO::getKeySearchId, keySearchId);
    }

}