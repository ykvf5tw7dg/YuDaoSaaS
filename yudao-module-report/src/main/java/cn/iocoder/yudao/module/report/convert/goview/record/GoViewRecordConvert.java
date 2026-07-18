package cn.iocoder.yudao.module.report.convert.goview.record;

import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.record.GoViewRecordDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewRecordConvert {

    GoViewRecordConvert INSTANCE = Mappers.getMapper(GoViewRecordConvert.class);

    GoViewRecordDO convert(GoViewRecordSaveReqVO bean);

    GoViewRecordRespVO convert(GoViewRecordDO bean);

    List<GoViewRecordRespVO> convertList(List<GoViewRecordDO> list);
}
