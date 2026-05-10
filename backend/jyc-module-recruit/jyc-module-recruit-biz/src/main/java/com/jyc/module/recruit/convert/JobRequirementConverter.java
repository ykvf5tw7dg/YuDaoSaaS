package com.jyc.module.recruit.convert;

import com.jyc.module.recruit.controller.admin.vo.JobRequirementSaveReqVO;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dto.JobRequirementWithCompanyDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

/**
 * 职位要求转换器
 */
@Mapper
public interface JobRequirementConverter {

    JobRequirementConverter INSTANCE = Mappers.getMapper(JobRequirementConverter.class);

    /**
     * 将JobRequirementDO和CompanyInfoDO转换为JobRequirementWithCompanyDTO
     */
    @Mapping(source = "job.id", target = "id")
    @Mapping(source = "job.positionName", target = "positionName")
    @Mapping(source = "job.headcount", target = "headcount")
    @Mapping(source = "job.salaryRange", target = "salaryRange")
    @Mapping(source = "job.salaryMin", target = "salaryMin")
    @Mapping(source = "job.salaryMax", target = "salaryMax")
    @Mapping(source = "job.salaryMonths", target = "salaryMonths")
    @Mapping(source = "job.priority", target = "priority")
    @Mapping(source = "job.jobDescription", target = "jobDescription")
    @Mapping(source = "job.positionType", target = "positionType")
    @Mapping(source = "job.companyInfoId", target = "companyInfoId")
    @Mapping(source = "job.hideCompanyName", target = "hideCompanyName")
    @Mapping(source = "job.workExperience", target = "workExperience")
    @Mapping(source = "job.educationRequirement", target = "educationRequirement")
    @Mapping(source = "job.majorRequirement", target = "majorRequirement")
    @Mapping(source = "job.jobRequirements", target = "jobRequirements")
    @Mapping(source = "job.jobResponsibilities", target = "jobResponsibilities")
    @Mapping(source = "job.otherRequirements", target = "otherRequirements")
    @Mapping(source = "job.jobHighlights", target = "jobHighlights")
    @Mapping(source = "job.workTime", target = "workTime")
    @Mapping(source = "job.workLocation", target = "workLocation")
    @Mapping(source = "job.latitude", target = "latitude")
    @Mapping(source = "job.longitude", target = "longitude")
    @Mapping(source = "job.publishStatus", target = "publishStatus")
    @Mapping(source = "job.publishDate", target = "publishDate")
    @Mapping(source = "job.wordpressPostId", target = "wordpressPostId")
    @Mapping(source = "job.wordpressPostUrl", target = "wordpressPostUrl")
    @Mapping(source = "job.creator", target = "creator")
    @Mapping(source = "job.createTime", target = "createTime")
    @Mapping(source = "job.updater", target = "updater")
    @Mapping(source = "job.updateTime", target = "updateTime")
    @Mapping(source = "job.deleted", target = "deleted")
    @Mapping(source = "job.tenantId", target = "tenantId")
    @Mapping(source = "company", target = "companyName", qualifiedByName = "mapCompanyName")
    @Mapping(source = "company", target = "address", qualifiedByName = "mapWorkLocation")
    @Mapping(source = "company", target = "industry", qualifiedByName = "mapIndustry")
    JobRequirementWithCompanyDTO convert(JobRequirementDO job, CompanyInfoDO company);

    /**
     * 将 JobRequirementSaveReqVO 转换为新的 JobRequirementDO（用于创建）
     * workLocation 及经纬度由 Service 层单独处理
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "latitude", ignore = true)
    @Mapping(target = "longitude", ignore = true)
    @Mapping(target = "publishStatus", ignore = true)
    @Mapping(target = "publishDate", ignore = true)
    @Mapping(target = "wordpressPostId", ignore = true)
    @Mapping(target = "wordpressPostUrl", ignore = true)
    @Mapping(target = "creator", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "updater", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "tenantId", ignore = true)
    JobRequirementDO toJobRequirementDO(JobRequirementSaveReqVO reqVO);

    /**
     * 将 JobRequirementSaveReqVO 的字段更新到已有的 JobRequirementDO（用于更新）
     * workLocation 及经纬度由 Service 层单独处理
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "latitude", ignore = true)
    @Mapping(target = "longitude", ignore = true)
    @Mapping(target = "publishStatus", ignore = true)
    @Mapping(target = "publishDate", ignore = true)
    @Mapping(target = "wordpressPostId", ignore = true)
    @Mapping(target = "wordpressPostUrl", ignore = true)
    @Mapping(target = "creator", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "updater", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "tenantId", ignore = true)
    void updateJobRequirementDO(JobRequirementSaveReqVO reqVO, @MappingTarget JobRequirementDO job);

    /**
     * 映射公司名称
     */
    @Named("mapCompanyName")
    default String mapCompanyName(CompanyInfoDO company) {
        return company != null ? company.getCompanyName() : null;
    }

    /**
     * 映射工作地点
     */
    @Named("mapWorkLocation")
    default String mapWorkLocation(CompanyInfoDO company) {
        if (company == null) return null;
        // 使用 areaId 格式化地址
        String areaStr = company.getAreaId() != null ?
            cn.iocoder.yudao.framework.ip.core.utils.AreaUtils.format(company.getAreaId(), " ") : "";
        if (company.getDetailAddress() != null && !company.getDetailAddress().isEmpty()) {
            return areaStr.isEmpty() ? company.getDetailAddress() : areaStr + " " + company.getDetailAddress();
        }
        return areaStr;
    }

    /**
     * 映射行业
     */
    @Named("mapIndustry")
    default String mapIndustry(CompanyInfoDO company) {
        return company != null ? company.getIndustry() : null;
    }
}
