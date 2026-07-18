package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.publish.GoViewPublishRespVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewPublishDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface GoViewPublishConvert {

    GoViewPublishConvert INSTANCE = Mappers.getMapper(GoViewPublishConvert.class);

    GoViewPublishRespVO convert(GoViewPublishDO bean);
}
