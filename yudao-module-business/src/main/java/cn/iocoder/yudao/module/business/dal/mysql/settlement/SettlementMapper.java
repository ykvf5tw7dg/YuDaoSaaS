package cn.iocoder.yudao.module.business.dal.mysql.settlement;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.settlement.SettlementDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.business.controller.admin.settlement.vo.*;

/**
 * 结算 Mapper
 *
 * @author 德鲁艾萌
 */
@Mapper
public interface SettlementMapper extends BaseMapperX<SettlementDO> {

    default PageResult<SettlementDO> selectPage(SettlementPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SettlementDO>()
                .eqIfPresent(SettlementDO::getId, reqVO.getId())
                .eqIfPresent(SettlementDO::getShopId, reqVO.getShopId())
                .eqIfPresent(SettlementDO::getShopOnlineId, reqVO.getShopOnlineId())
                .betweenIfPresent(SettlementDO::getSettlementTime, reqVO.getSettlementTime())
                .betweenIfPresent(SettlementDO::getPayTime, reqVO.getPayTime())
                .eqIfPresent(SettlementDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SettlementDO::getTotalPayPrice, reqVO.getTotalPayPrice())
                .eqIfPresent(SettlementDO::getTotalSettlementPrice, reqVO.getTotalSettlementPrice())
                .betweenIfPresent(SettlementDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SettlementDO::getId));
    }

}