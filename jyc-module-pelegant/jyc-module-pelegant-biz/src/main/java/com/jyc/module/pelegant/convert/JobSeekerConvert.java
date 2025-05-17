package com.jyc.module.pelegant.convert;

import com.jyc.module.pelegant.controller.admin.vo.*;
import com.jyc.module.pelegant.dal.dataobject.JobSeekerDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import java.util.List;

@Mapper
public interface JobSeekerConvert {

    JobSeekerConvert INSTANCE = Mappers.getMapper(JobSeekerConvert.class);

    JobSeekerDO convert(JobSeekerCreateReqVO bean);

    JobSeekerRespVO convert(JobSeekerDO bean);

    List<JobSeekerRespVO> convertList(List<JobSeekerDO> list);

    PageResult<JobSeekerRespVO> convertPage(PageResult<JobSeekerDO> page);
}
