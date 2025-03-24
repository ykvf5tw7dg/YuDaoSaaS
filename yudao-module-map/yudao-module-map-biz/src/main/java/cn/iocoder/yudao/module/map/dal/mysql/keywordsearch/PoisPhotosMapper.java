package cn.iocoder.yudao.module.map.dal.mysql.keywordsearch;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisPhotosDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 图片信息 Mapper
 *
 * @author AN
 */
@Mapper
public interface PoisPhotosMapper extends BaseMapperX<PoisPhotosDO> {

    default PoisPhotosDO selectByKeySearchId(Long keySearchId) {
        return selectOne(PoisPhotosDO::getKeySearchId, keySearchId);
    }

    default int deleteByKeySearchId(Long keySearchId) {
        return delete(PoisPhotosDO::getKeySearchId, keySearchId);
    }

}