package cn.iocoder.yudao.module.map.dal.mysql.pois;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.map.controller.admin.pois.vo.*;

/**
 * 高德POI基础信息 Mapper
 *
 * @author 安
 */
@Mapper
public interface PoisMapper extends BaseMapperX<PoisDO> {

    default PageResult<PoisDO> selectPage(PoisPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PoisDO>()
                .eqIfPresent(PoisDO::getKeySearchId, reqVO.getKeySearchId())
                .likeIfPresent(PoisDO::getName, reqVO.getName())
                .eqIfPresent(PoisDO::getLocation, reqVO.getLocation())
                .likeIfPresent(PoisDO::getType, reqVO.getType())
                .likeIfPresent(PoisDO::getTypecode, reqVO.getTypecode())
                .likeIfPresent(PoisDO::getPname, reqVO.getPname())
                .likeIfPresent(PoisDO::getCityName, reqVO.getCityName())
                .likeIfPresent(PoisDO::getAdname, reqVO.getAdname())
                .eqIfPresent(PoisDO::getAddress, reqVO.getAddress())
                .eqIfPresent(PoisDO::getPcode, reqVO.getPcode())
                .eqIfPresent(PoisDO::getAdcode, reqVO.getAdcode())
                .eqIfPresent(PoisDO::getCitycode, reqVO.getCitycode())
                .betweenIfPresent(PoisDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(PoisDO::getPoiId, reqVO.getPoiId())
                .orderByDesc(PoisDO::getId));
    }

}