package cn.iocoder.yudao.module.map.dal.mysql.pois;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisPhotosDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 高德POI图片信息 Mapper
 *
 * @author AN
 */
@Mapper
public interface PoisPhotosMapper extends BaseMapperX<PoisPhotosDO> {

    default PoisPhotosDO selectByPoisId(Long poisId) {
        return selectOne(PoisPhotosDO::getPoisId, poisId);
    }

    default int deleteByPoisId(Long poisId) {
        return delete(PoisPhotosDO::getPoisId, poisId);
    }

}