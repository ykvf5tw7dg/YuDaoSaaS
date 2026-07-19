//package cn.iocoder.yudao.module.fire.dal.mysql.companyPlace;
//
//import cn.iocoder.yudao.framework.common.pojo.PageResult;
//import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
//import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
//import cn.iocoder.yudao.module.fire.controller.admin.companyPlace.vo.CompanyPlacePageReqVO;
//import cn.iocoder.yudao.module.fire.dal.dataobject.companyPlace.CompanyPlaceDO;
//import org.apache.ibatis.annotations.Mapper;
//
//@Mapper
//public interface CompanyPlaceMapper extends BaseMapperX<CompanyPlaceDO> {
//
//    default PageResult<CompanyPlaceDO> selectPage(CompanyPlacePageReqVO reqVO) {
//        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyPlaceDO>()
//                .eqIfPresent(CompanyPlaceDO::getCompanyId, reqVO.getCompanyId())
//                .likeIfPresent(CompanyPlaceDO::getName, reqVO.getName())
//                .likeIfPresent(CompanyPlaceDO::getTenantCode, reqVO.getTenantCode())
//                .likeIfPresent(CompanyPlaceDO::getAreaName, reqVO.getAreaName())
//                .eqIfPresent(CompanyPlaceDO::getStatus, reqVO.getStatus())
//                .orderByDesc(CompanyPlaceDO::getId));
//    }
//
//}
