package cn.iocoder.yudao.module.fire.dal.mysql.company;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.place.CompanyPlacePageReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyPlaceDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CompanyPlaceMapper extends BaseMapperX<CompanyPlaceDO> {

    default PageResult<CompanyPlaceDO> selectPage(CompanyPlacePageReqVO reqVO) {
        LambdaQueryWrapperX<CompanyPlaceDO> wrapper = new LambdaQueryWrapperX<CompanyPlaceDO>()
                .eqIfPresent(CompanyPlaceDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(CompanyPlaceDO::getName, reqVO.getName())
                .likeIfPresent(CompanyPlaceDO::getTenantCode, reqVO.getTenantCode())
                .likeIfPresent(CompanyPlaceDO::getAreaName, reqVO.getAreaName())
                .eqIfPresent(CompanyPlaceDO::getStatus, reqVO.getStatus());

        // 如果指定了 tenantCodePrefix，则按企业的 tenantCode 前缀过滤
        if (reqVO.getTenantCodePrefix() != null && !reqVO.getTenantCodePrefix().isEmpty()) {
            // 使用子查询获取符合条件的企业ID
            wrapper.inSql(CompanyPlaceDO::getCompanyId,
                    "SELECT id FROM fire_company WHERE tenant_code LIKE '" + reqVO.getTenantCodePrefix() + "%' AND deleted = 0");
        }

        wrapper.orderByDesc(CompanyPlaceDO::getId);
        return selectPage(reqVO, wrapper);
    }

}
