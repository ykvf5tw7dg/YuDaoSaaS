package cn.iocoder.yudao.module.oa.convert.schedule;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.schedule.vo.schedule.ScheduleRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.schedule.vo.schedule.ScheduleSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.schedule.ScheduleDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ScheduleConvert {

    ScheduleConvert INSTANCE = Mappers.getMapper(ScheduleConvert.class);

    ScheduleDO convert(ScheduleSaveReqVO bean);

    ScheduleRespVO convert(ScheduleDO bean);

    List<ScheduleRespVO> convertList(List<ScheduleDO> list);

    PageResult<ScheduleRespVO> convertPage(PageResult<ScheduleDO> page);

}
