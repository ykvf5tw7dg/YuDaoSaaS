package cn.iocoder.yudao.module.report.convert.goview.project;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.api.goview.dto.GoViewProjectRespDTO;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.*;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface GoViewProjectConvert {

    GoViewProjectConvert INSTANCE = Mappers.getMapper(GoViewProjectConvert.class);

    GoViewProjectDO convert(GoViewProjectCreateReqVO bean);

    GoViewProjectDO convert(GoViewProjectUpdateReqVO bean);

    GoViewProjectRespVO convert(GoViewProjectDO bean);

    PageResult<GoViewProjectRespVO> convertPage(PageResult<GoViewProjectDO> page);

    GoViewProjectRespDTO convert02(GoViewProjectDO bean);
}
