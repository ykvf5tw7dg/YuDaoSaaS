package com.jyc.module.recruit.convert;

import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyInfoResponse;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;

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
    CompanyInfoResponse convert(CompanyInfoDO companyInfo);
}
