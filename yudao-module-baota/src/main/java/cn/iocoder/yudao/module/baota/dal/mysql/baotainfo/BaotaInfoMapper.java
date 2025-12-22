package cn.iocoder.yudao.module.baota.dal.mysql.baotainfo;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.baota.dal.dataobject.baotainfo.BaotaInfoDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.baota.controller.admin.baotainfo.vo.*;

/**
 * 客户宝塔信息 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface BaotaInfoMapper extends BaseMapperX<BaotaInfoDO> {

    default PageResult<BaotaInfoDO> selectPage(BaotaInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BaotaInfoDO>()
                .likeIfPresent(BaotaInfoDO::getCustomerName, reqVO.getCustomerName())
                .eqIfPresent(BaotaInfoDO::getBaotaUrl, reqVO.getBaotaUrl())
                .eqIfPresent(BaotaInfoDO::getPublicIp, reqVO.getPublicIp())
                .eqIfPresent(BaotaInfoDO::getRemark, reqVO.getRemark())
                .eqIfPresent(BaotaInfoDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(BaotaInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BaotaInfoDO::getId));
    }

}
