package cn.iocoder.yudao.module.crm.dal.mysql.visitor;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorInoutPageReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorInoutDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * CRM 访客出入记录 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface CrmVisitorInoutMapper extends BaseMapperX<CrmVisitorInoutDO> {

    default PageResult<CrmVisitorInoutDO> selectPage(CrmVisitorInoutPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CrmVisitorInoutDO>()
                .eqIfPresent(CrmVisitorInoutDO::getQrId, reqVO.getQrId())
                .eqIfPresent(CrmVisitorInoutDO::getVisitorId, reqVO.getVisitorId())
                .eqIfPresent(CrmVisitorInoutDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(CrmVisitorInoutDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(CrmVisitorInoutDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CrmVisitorInoutDO::getId));
    }

}