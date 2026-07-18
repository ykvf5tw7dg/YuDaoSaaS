package cn.iocoder.yudao.module.report.convert.goview.publish;

import cn.iocoder.yudao.module.report.controller.admin.goview.publish.vo.GoViewPublishRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.publish.vo.GoViewPublishedProjectRespVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.publish.GoViewPublishDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface GoViewPublishConvert {

    GoViewPublishConvert INSTANCE = Mappers.getMapper(GoViewPublishConvert.class);

    @Mapping(target = "hasPassword", ignore = true)
    GoViewPublishRespVO convert(GoViewPublishDO bean);

    GoViewPublishedProjectRespVO convert(GoViewProjectDO bean);
}
