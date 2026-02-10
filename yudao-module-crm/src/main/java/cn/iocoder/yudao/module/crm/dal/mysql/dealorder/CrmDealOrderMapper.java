package cn.iocoder.yudao.module.crm.dal.mysql.dealorder;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderPageReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.dealorder.CrmDealOrderDO;
import cn.iocoder.yudao.module.crm.enums.common.CrmBizTypeEnum;
import cn.iocoder.yudao.module.crm.util.CrmPermissionUtils;
import org.apache.ibatis.annotations.Mapper;

/**
 * CRM 成交订单 Mapper
 */
@Mapper
public interface CrmDealOrderMapper extends BaseMapperX<CrmDealOrderDO> {

    default CrmDealOrderDO selectByNo(String no) {
        return selectOne(CrmDealOrderDO::getNo, no);
    }

    default PageResult<CrmDealOrderDO> selectPage(CrmDealOrderPageReqVO pageReqVO, Long userId) {
        MPJLambdaWrapperX<CrmDealOrderDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_DEAL_ORDER.getType(),
                CrmDealOrderDO::getId, userId, pageReqVO.getSceneType());
        // 拼接自身的查询条件
        query.selectAll(CrmDealOrderDO.class)
                .likeIfPresent(CrmDealOrderDO::getNo, pageReqVO.getNo())
                .likeIfPresent(CrmDealOrderDO::getName, pageReqVO.getName())
                .eqIfPresent(CrmDealOrderDO::getCustomerId, pageReqVO.getCustomerId())
                .eqIfPresent(CrmDealOrderDO::getBusinessId, pageReqVO.getBusinessId())
                .eqIfPresent(CrmDealOrderDO::getContactId, pageReqVO.getContactId())
                .eqIfPresent(CrmDealOrderDO::getOwnerUserId, pageReqVO.getOwnerUserId())
                .eqIfPresent(CrmDealOrderDO::getArchived, pageReqVO.getArchived())
                .betweenIfPresent(CrmDealOrderDO::getOrderTime, pageReqVO.getOrderTime())
                .orderByDesc(CrmDealOrderDO::getId);
        return selectJoinPage(pageReqVO, CrmDealOrderDO.class, query);
    }

}
