package cn.iocoder.yudao.module.erp.dal.mysql.bd.bdorderprequote;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.BdOrderPreQuotePageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.BdOrderPreQuoteDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * erp商务预报价 Mapper
 *
 * @author Panda Shen
 */
@Mapper
public interface BdOrderPreQuoteMapper extends BaseMapperX<BdOrderPreQuoteDO> {

    default PageResult<BdOrderPreQuoteDO> selectPage(BdOrderPreQuotePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BdOrderPreQuoteDO>()
                .eqIfPresent(BdOrderPreQuoteDO::getSupplierId, reqVO.getSupplierId())
                .eqIfPresent(BdOrderPreQuoteDO::getOrderStatusId, reqVO.getOrderStatusId())
                .betweenIfPresent(BdOrderPreQuoteDO::getFpTime, reqVO.getFpTime())
                .betweenIfPresent(BdOrderPreQuoteDO::getPickOrderTime, reqVO.getPickOrderTime())
                .betweenIfPresent(BdOrderPreQuoteDO::getStartPriceTime, reqVO.getStartPriceTime())
                .betweenIfPresent(BdOrderPreQuoteDO::getNeedEndTime, reqVO.getNeedEndTime())
                .betweenIfPresent(BdOrderPreQuoteDO::getEndPriceTime, reqVO.getEndPriceTime())
                .betweenIfPresent(BdOrderPreQuoteDO::getCloseOrderTime, reqVO.getCloseOrderTime())
                .eqIfPresent(BdOrderPreQuoteDO::getCancelRemark, reqVO.getCancelRemark())
                .eqIfPresent(BdOrderPreQuoteDO::getPriceUserRemark, reqVO.getPriceUserRemark())
                .eqIfPresent(BdOrderPreQuoteDO::getDispUserId, reqVO.getDispUserId())
                .eqIfPresent(BdOrderPreQuoteDO::getPickUserId, reqVO.getPickUserId())
                .eqIfPresent(BdOrderPreQuoteDO::getPriceUserId, reqVO.getPriceUserId())
                .eqIfPresent(BdOrderPreQuoteDO::getAddress, reqVO.getAddress())
                .eqIfPresent(BdOrderPreQuoteDO::getExpedited, reqVO.getExpedited())
                .betweenIfPresent(BdOrderPreQuoteDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BdOrderPreQuoteDO::getOrderId));
    }

}