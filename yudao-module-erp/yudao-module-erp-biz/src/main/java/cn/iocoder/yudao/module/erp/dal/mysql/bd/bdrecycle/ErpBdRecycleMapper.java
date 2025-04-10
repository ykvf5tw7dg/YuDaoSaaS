package cn.iocoder.yudao.module.erp.dal.mysql.bd.bdrecycle;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo.ErpBdRecyclePageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdrecycle.ErpBdRecycleDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 回收单 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpBdRecycleMapper extends BaseMapperX<ErpBdRecycleDO> {

    default PageResult<ErpBdRecycleDO> selectPage(ErpBdRecyclePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpBdRecycleDO>()
                .likeIfPresent(ErpBdRecycleDO::getNo, reqVO.getNo())
                .likeIfPresent(ErpBdRecycleDO::getParentNo, reqVO.getParentNo())
                .eqIfPresent(ErpBdRecycleDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ErpBdRecycleDO::getType, reqVO.getType())
                .eqIfPresent(ErpBdRecycleDO::getSupplierId, reqVO.getSupplierId())
                .betweenIfPresent(ErpBdRecycleDO::getFpTime, reqVO.getFpTime())
                .betweenIfPresent(ErpBdRecycleDO::getRequestEndTime, reqVO.getRequestEndTime())
                .betweenIfPresent(ErpBdRecycleDO::getPickOrderTime, reqVO.getPickOrderTime())
                .betweenIfPresent(ErpBdRecycleDO::getPreArriveCustomerTime, reqVO.getPreArriveCustomerTime())
                .betweenIfPresent(ErpBdRecycleDO::getArriveCustomerTime, reqVO.getArriveCustomerTime())
                .betweenIfPresent(ErpBdRecycleDO::getStartRecycleTime, reqVO.getStartRecycleTime())
                .betweenIfPresent(ErpBdRecycleDO::getEndRecycleTime, reqVO.getEndRecycleTime())
                .betweenIfPresent(ErpBdRecycleDO::getArriveWarehouseTime, reqVO.getArriveWarehouseTime())
                .eqIfPresent(ErpBdRecycleDO::getTotalCount, reqVO.getTotalCount())
                .eqIfPresent(ErpBdRecycleDO::getTotalPrice, reqVO.getTotalPrice())
                .eqIfPresent(ErpBdRecycleDO::getTotalWeight, reqVO.getTotalWeight())
                .eqIfPresent(ErpBdRecycleDO::getRemark, reqVO.getRemark())
                .eqIfPresent(ErpBdRecycleDO::getRecycleUserId, reqVO.getRecycleUserId())
                .likeIfPresent(ErpBdRecycleDO::getConnUsername, reqVO.getConnUsername())
                .eqIfPresent(ErpBdRecycleDO::getConnUserTel, reqVO.getConnUserTel())
                .eqIfPresent(ErpBdRecycleDO::getRecycleAddress, reqVO.getRecycleAddress())
                .eqIfPresent(ErpBdRecycleDO::getProvince, reqVO.getProvince())
                .eqIfPresent(ErpBdRecycleDO::getCity, reqVO.getCity())
                .eqIfPresent(ErpBdRecycleDO::getIfParent, reqVO.getIfParent())
                .eqIfPresent(ErpBdRecycleDO::getDistrict, reqVO.getDistrict())
                .eqIfPresent(ErpBdRecycleDO::getPmId, reqVO.getPmId())
                .eqIfPresent(ErpBdRecycleDO::getSaleId, reqVO.getSaleId())
                .betweenIfPresent(ErpBdRecycleDO::getIfRecycleArriveOverTime, reqVO.getIfRecycleArriveOverTime())
                .betweenIfPresent(ErpBdRecycleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ErpBdRecycleDO::getId));
    }
    default ErpBdRecycleDO selectByNo(String no) {
        return selectOne(ErpBdRecycleDO::getNo, no);
    }

}