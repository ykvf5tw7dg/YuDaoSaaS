package com.jyc.module.recruit.convert;

import com.jyc.module.recruit.controller.admin.dto.response.UserResponse;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 求职者转换器
 */
@Mapper
public interface JobSeekerConverter {

    JobSeekerConverter INSTANCE = Mappers.getMapper(JobSeekerConverter.class);

    /**
     * 将JobSeekerDO转换为UserResponse
     */
    UserResponse convert(JobSeekerDO jobSeekerDO);

    /**
     * 将JobSeekerDO列表转换为UserResponse列表
     */
    List<UserResponse> convertList(List<JobSeekerDO> jobSeekerDOList);
}
