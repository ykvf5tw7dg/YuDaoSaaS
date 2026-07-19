//package cn.iocoder.yudao.module.fire.dal.mysql.company;
//
//import cn.iocoder.yudao.framework.common.pojo.PageResult;
//import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
//import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
//import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanyPageReqVO;
//import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//import org.apache.ibatis.annotations.Select;
//
//@Mapper
//public interface CompanyMapper extends BaseMapperX<CompanyDO> {
//
//    /**
//     * 查询当前租户下最大的租户编码
//     * @param tenantCodePrefix 租户代码前缀
//     * @return 最大的租户编码，如果没有则返回 null
//     */
//    @Select("SELECT MAX(tenant_code) FROM fire_company WHERE tenant_code LIKE CONCAT(#{tenantCodePrefix}, '%') AND deleted = 0")
//    String selectMaxTenantCode(@Param("tenantCodePrefix") String tenantCodePrefix);
//
//    default PageResult<CompanyDO> selectPage(CompanyPageReqVO reqVO) {
//        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyDO>()
//                .likeIfPresent(CompanyDO::getName, reqVO.getName())
//                .likeIfPresent(CompanyDO::getAreaName, reqVO.getAreaName())
//                .likeIfPresent(CompanyDO::getTenantCode, reqVO.getTenantCode()) // 权限过滤：按当前运营商的租户编码前缀 LIKE
//                .eqIfPresent(CompanyDO::getStatus, reqVO.getStatus())
//                .eqIfPresent(CompanyDO::getFireRating, reqVO.getFireRating())
//                .eqIfPresent(CompanyDO::getCompanyProperty, reqVO.getCompanyProperty())
//                .betweenIfPresent(CompanyDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(CompanyDO::getId));
//    }
//
//}
