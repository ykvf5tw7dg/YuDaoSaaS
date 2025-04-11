package cn.iocoder.yudao.module.erp.dal.mysql.bd.bdorderprequotecommunicate;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo.ErpBdOrderPreQuoteCommunicatePageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequotecommunicate.ErpBdOrderPreQuoteCommunicateDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * erp商务预报价沟通 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface ErpBdOrderPreQuoteCommunicateMapper extends BaseMapperX<ErpBdOrderPreQuoteCommunicateDO> {

    default PageResult<ErpBdOrderPreQuoteCommunicateDO> selectPage(ErpBdOrderPreQuoteCommunicatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpBdOrderPreQuoteCommunicateDO>()
                .eqIfPresent(ErpBdOrderPreQuoteCommunicateDO::getTypeId, reqVO.getTypeId())
                .eqIfPresent(ErpBdOrderPreQuoteCommunicateDO::getSpeakerId, reqVO.getSpeakerId())
                .eqIfPresent(ErpBdOrderPreQuoteCommunicateDO::getToId, reqVO.getToId())
                .eqIfPresent(ErpBdOrderPreQuoteCommunicateDO::getContent, reqVO.getContent())
                .betweenIfPresent(ErpBdOrderPreQuoteCommunicateDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ErpBdOrderPreQuoteCommunicateDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .orderByDesc(ErpBdOrderPreQuoteCommunicateDO::getOrderId));
    }

}