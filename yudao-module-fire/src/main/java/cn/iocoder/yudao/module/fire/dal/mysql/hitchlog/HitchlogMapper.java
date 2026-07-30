package cn.iocoder.yudao.module.fire.dal.mysql.hitchlog;

import java.util.*;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog.HitchlogDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo.*;

/**
 * 主机点位故障日志 Mapper
 *
 * @author eli
 */
@Deprecated
@Mapper
public interface HitchlogMapper extends BaseMapperX<HitchlogDO> {

    default PageResult<HitchlogDO> selectPage(HitchlogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HitchlogDO>()
                .eqIfPresent(HitchlogDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(HitchlogDO::getHitchStatus, reqVO.getHitchStatus())
                .betweenIfPresent(HitchlogDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(HitchlogDO::getId));
    }

}
