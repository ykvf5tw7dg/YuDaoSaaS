package cn.iocoder.yudao.module.fire.dal.mysql.company;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.*;

/**
 * 企业 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface CompanyMapper extends BaseMapperX<CompanyDO> {

    default PageResult<CompanyDO> selectPage(CompanyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyDO>()
                .likeIfPresent(CompanyDO::getName, reqVO.getName())
                .eqIfPresent(CompanyDO::getAddrCode, reqVO.getAddrCode())
                .likeIfPresent(CompanyDO::getAreaName, reqVO.getAreaName())
                .eqIfPresent(CompanyDO::getLatitude, reqVO.getLatitude())
                .eqIfPresent(CompanyDO::getLongitude, reqVO.getLongitude())
                .eqIfPresent(CompanyDO::getAddress, reqVO.getAddress())
                .eqIfPresent(CompanyDO::getIntro, reqVO.getIntro())
                .betweenIfPresent(CompanyDO::getExpireTime, reqVO.getExpireTime())
                .eqIfPresent(CompanyDO::getAccountCount, reqVO.getAccountCount())
                .eqIfPresent(CompanyDO::getDeviceCount, reqVO.getDeviceCount())
                .eqIfPresent(CompanyDO::getServiceOnduty, reqVO.getServiceOnduty())
                .betweenIfPresent(CompanyDO::getServiceOndutyExpireTime, reqVO.getServiceOndutyExpireTime())
                .eqIfPresent(CompanyDO::getServiceOndutySmsNotice, reqVO.getServiceOndutySmsNotice())
                .eqIfPresent(CompanyDO::getServiceOndutyPhoneNotice, reqVO.getServiceOndutyPhoneNotice())
                .eqIfPresent(CompanyDO::getServiceMaintenance, reqVO.getServiceMaintenance())
                .betweenIfPresent(CompanyDO::getServiceMaintenanceExpireTime, reqVO.getServiceMaintenanceExpireTime())
                .eqIfPresent(CompanyDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CompanyDO::getFireRating, reqVO.getFireRating())
                .eqIfPresent(CompanyDO::getCompanyProperty, reqVO.getCompanyProperty())
                .eqIfPresent(CompanyDO::getUserId, reqVO.getUserId())
                .likeIfPresent(CompanyDO::getUserName, reqVO.getUserName())
                .likeIfPresent(CompanyDO::getNickName, reqVO.getNickName())
                .eqIfPresent(CompanyDO::getPhone, reqVO.getPhone())
                .betweenIfPresent(CompanyDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CompanyDO::getId));
    }

}