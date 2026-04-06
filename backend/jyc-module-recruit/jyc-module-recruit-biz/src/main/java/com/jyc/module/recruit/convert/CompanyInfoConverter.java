package com.jyc.module.recruit.convert;

import cn.iocoder.yudao.framework.ip.core.utils.AreaUtils;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyInfoListResponse;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyInfoResponse;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 公司信息转换器
 */
@Mapper(imports = {LocalDateTime.class})
public interface CompanyInfoConverter {

    CompanyInfoConverter INSTANCE = Mappers.getMapper(CompanyInfoConverter.class);

    /**
     * 将CompanyInfoCreateRequest转换为CompanyInfoDO
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creator", constant = "system")
    @Mapping(target = "createTime", expression = "java(LocalDateTime.now())")
    @Mapping(target = "updater", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    @Mapping(target = "deleted", constant = "0")
    @Mapping(target = "tenantId", defaultExpression = "java(request.getTenantId() == null ? 1 : request.getTenantId())")
    CompanyInfoDO convert(CompanyInfoCreateRequest request);

    /**
     * 将CompanyInfoUpdateRequest更新到CompanyInfoDO
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "updater", constant = "system")
    @Mapping(target = "updateTime", expression = "java(LocalDateTime.now())")
    @Mapping(target = "creator", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "tenantId", ignore = true)
    void update(CompanyInfoUpdateRequest request, @MappingTarget CompanyInfoDO companyInfo);

    /**
     * 将CompanyInfoDO转换为CompanyInfoResponse
     */
    @Mapping(target = "fullAddress", expression = "java(formatAddress(companyInfo.getAreaId(), companyInfo.getDetailAddress()))")
    CompanyInfoResponse convert(CompanyInfoDO companyInfo);

    /**
     * 将CompanyInfoDO转换为CompanyInfoListResponse
     */
    @Mapping(target = "fullAddress", expression = "java(formatAddress(companyInfo.getAreaId(), companyInfo.getDetailAddress()))")
    CompanyInfoListResponse toListResponse(CompanyInfoDO companyInfo);

    /**
     * 将CompanyInfoDO列表转换为CompanyInfoListResponse列表
     */
    List<CompanyInfoListResponse> toListResponseList(List<CompanyInfoDO> companies);

    /**
     * 格式化地址
     * @param areaId 地区ID
     * @param detailAddress 详细地址
     * @return 格式化后的完整地址
     */
    default String formatAddress(Integer areaId, String detailAddress) {
        String areaStr = areaId != null ? AreaUtils.format(areaId, " ") : "";
        if (detailAddress != null && !detailAddress.isEmpty()) {
            return areaStr.isEmpty() ? detailAddress : areaStr + " " + detailAddress;
        }
        return areaStr;
    }
}