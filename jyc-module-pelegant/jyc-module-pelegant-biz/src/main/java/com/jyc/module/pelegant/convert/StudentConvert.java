package com.jyc.module.pelegant.convert;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pelegant.controller.admin.vo.StudentCreateReqVO;
import com.jyc.module.pelegant.controller.admin.vo.StudentRespVO;
import com.jyc.module.pelegant.controller.admin.vo.StudentUpdateReqVO;
import com.jyc.module.pelegant.dal.dataobject.StudentDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 学生 Convert
 */
@Mapper
public interface StudentConvert {

    StudentConvert INSTANCE = Mappers.getMapper(StudentConvert.class);

    StudentDO convert(StudentCreateReqVO bean);

    StudentDO convert(StudentUpdateReqVO bean);

    StudentRespVO convert(StudentDO bean);

    List<StudentRespVO> convertList(List<StudentDO> list);

    PageResult<StudentRespVO> convertPage(PageResult<StudentDO> page);
}
