package com.jyc.module.recruit.convert;

import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagRespVO;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagUpdateReqVO;
import com.jyc.module.recruit.dal.dataobject.JobTagDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 职位标签 Convert
 */
@Mapper
public interface JobTagConvert {

    JobTagConvert INSTANCE = Mappers.getMapper(JobTagConvert.class);

    JobTagDO convert(JobTagCreateReqVO bean);

    JobTagDO convert(JobTagUpdateReqVO bean);

    JobTagRespVO convert(JobTagDO bean);

    List<JobTagRespVO> convertList(List<JobTagDO> list);
}