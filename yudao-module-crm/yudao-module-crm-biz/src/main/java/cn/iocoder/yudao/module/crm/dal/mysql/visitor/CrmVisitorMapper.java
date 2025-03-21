package cn.iocoder.yudao.module.crm.dal.mysql.visitor;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.*;

/**
 * CRM 访客 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface CrmVisitorMapper extends BaseMapperX<CrmVisitorDO> {

    default PageResult<CrmVisitorDO> selectPage(CrmVisitorPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CrmVisitorDO>()
                .likeIfPresent(CrmVisitorDO::getCustomerName, reqVO.getCustomerName())
                .likeIfPresent(CrmVisitorDO::getVisitorName, reqVO.getVisitorName())
                .eqIfPresent(CrmVisitorDO::getVisitorWho, reqVO.getVisitorWho())
                .eqIfPresent(CrmVisitorDO::getMobile, reqVO.getMobile())
                .eqIfPresent(CrmVisitorDO::getEmail, reqVO.getEmail())
                .eqIfPresent(CrmVisitorDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CrmVisitorDO::getVisitorStartTime, reqVO.getVisitorStartTime())
                .betweenIfPresent(CrmVisitorDO::getVisitorEndTime, reqVO.getVisitorEndTime())
                .eqIfPresent(CrmVisitorDO::getSource, reqVO.getSource())
                .eqIfPresent(CrmVisitorDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(CrmVisitorDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CrmVisitorDO::getId));
    }

}