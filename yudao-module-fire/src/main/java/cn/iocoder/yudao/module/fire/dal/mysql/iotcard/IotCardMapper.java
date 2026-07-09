package cn.iocoder.yudao.module.fire.dal.mysql.iotcard;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.iotcard.IotCardDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.fire.controller.admin.iotcard.vo.*;

/**
 * 物联网卡 Mapper
 *
 * @author eli
 */
@Mapper
public interface IotCardMapper extends BaseMapperX<IotCardDO> {

    default PageResult<IotCardDO> selectPage(IotCardPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<IotCardDO>()
                .likeIfPresent(IotCardDO::getEnterpriseName, reqVO.getEnterpriseName())
                .eqIfPresent(IotCardDO::getDeviceSn, reqVO.getDeviceSn())
                .eqIfPresent(IotCardDO::getOperator, reqVO.getOperator())
                .eqIfPresent(IotCardDO::getIccid, reqVO.getIccid())
                .eqIfPresent(IotCardDO::getImsi, reqVO.getImsi())
                .eqIfPresent(IotCardDO::getMsisdn, reqVO.getMsisdn())
                .eqIfPresent(IotCardDO::getCardType, reqVO.getCardType())
                .eqIfPresent(IotCardDO::getCardStatus, reqVO.getCardStatus())
                .eqIfPresent(IotCardDO::getOverdueStatus, reqVO.getOverdueStatus())
                .betweenIfPresent(IotCardDO::getOverdueTime, reqVO.getOverdueTime())
                .eqIfPresent(IotCardDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(IotCardDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(IotCardDO::getId));
    }

}