package cn.iocoder.yudao.module.fire.dal.mysql.companyplace;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.companyplace.CompanyplaceDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.fire.controller.admin.companyplace.vo.*;

/**
 * 场所 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface CompanyplaceMapper extends BaseMapperX<CompanyplaceDO> {

    default PageResult<CompanyplaceDO> selectPage(CompanyplacePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyplaceDO>()
                .eqIfPresent(CompanyplaceDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(CompanyplaceDO::getName, reqVO.getName())
                .eqIfPresent(CompanyplaceDO::getAddress, reqVO.getAddress())
                .eqIfPresent(CompanyplaceDO::getLatitude, reqVO.getLatitude())
                .eqIfPresent(CompanyplaceDO::getLongitude, reqVO.getLongitude())
                .eqIfPresent(CompanyplaceDO::getRemark, reqVO.getRemark())
                .eqIfPresent(CompanyplaceDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(CompanyplaceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CompanyplaceDO::getId));
    }

}