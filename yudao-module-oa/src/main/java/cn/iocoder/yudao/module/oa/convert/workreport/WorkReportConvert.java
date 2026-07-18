package cn.iocoder.yudao.module.oa.convert.workreport;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.workreport.vo.workreport.WorkReportRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.workreport.vo.workreport.WorkReportSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.workreport.WorkReportDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface WorkReportConvert {

    WorkReportConvert INSTANCE = Mappers.getMapper(WorkReportConvert.class);

    WorkReportDO convert(WorkReportSaveReqVO bean);

    WorkReportRespVO convert(WorkReportDO bean);

    List<WorkReportRespVO> convertList(List<WorkReportDO> list);

    PageResult<WorkReportRespVO> convertPage(PageResult<WorkReportDO> page);

}
