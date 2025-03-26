package cn.iocoder.yudao.module.crm.dal.mysql.visitor;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrDeviceMapPageReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDeviceMapDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * CRM 访客码授权 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface CrmVisitorQrDeviceMapMapper extends BaseMapperX<CrmVisitorQrDeviceMapDO> {

    default PageResult<CrmVisitorQrDeviceMapDO> selectPage(CrmVisitorQrDeviceMapPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CrmVisitorQrDeviceMapDO>()
                .eqIfPresent(CrmVisitorQrDeviceMapDO::getQrId, reqVO.getQrId())
                .eqIfPresent(CrmVisitorQrDeviceMapDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(CrmVisitorQrDeviceMapDO::getExpiredTime, reqVO.getExpiredTime())
                .eqIfPresent(CrmVisitorQrDeviceMapDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(CrmVisitorQrDeviceMapDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CrmVisitorQrDeviceMapDO::getId));
    }

}