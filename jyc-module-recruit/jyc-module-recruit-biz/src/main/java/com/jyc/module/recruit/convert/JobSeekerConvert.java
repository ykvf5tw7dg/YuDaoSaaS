package com.jyc.module.recruit.convert;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.JobSeekerCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.JobSeekerRespVO;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface JobSeekerConvert {

    JobSeekerConvert INSTANCE = Mappers.getMapper(JobSeekerConvert.class);

    JobSeekerDO convert(JobSeekerCreateReqVO bean);

    JobSeekerRespVO convert(JobSeekerDO bean);

    List<JobSeekerRespVO> convertList(List<JobSeekerDO> list);

    PageResult<JobSeekerRespVO> convertPage(PageResult<JobSeekerDO> page);
}
