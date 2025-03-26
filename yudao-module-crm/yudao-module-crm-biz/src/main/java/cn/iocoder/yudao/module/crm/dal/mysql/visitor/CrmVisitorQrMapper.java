package cn.iocoder.yudao.module.crm.dal.mysql.visitor;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrPageReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * CRM 访客码 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface CrmVisitorQrMapper extends BaseMapperX<CrmVisitorQrDO> {

    default PageResult<CrmVisitorQrDO> selectPage(CrmVisitorQrPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CrmVisitorQrDO>()
                .eqIfPresent(CrmVisitorQrDO::getQrUrl, reqVO.getQrUrl())
                .eqIfPresent(CrmVisitorQrDO::getVisitorId, reqVO.getVisitorId())
                .betweenIfPresent(CrmVisitorQrDO::getExpiredTime, reqVO.getExpiredTime())
                .eqIfPresent(CrmVisitorQrDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(CrmVisitorQrDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CrmVisitorQrDO::getId));
    }

}