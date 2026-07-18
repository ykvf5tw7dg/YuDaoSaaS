package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.workspace.GoViewWorkspaceRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.workspace.GoViewWorkspaceSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewWorkspaceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewWorkspaceConvert {

    GoViewWorkspaceConvert INSTANCE = Mappers.getMapper(GoViewWorkspaceConvert.class);

    GoViewWorkspaceDO convert(GoViewWorkspaceSaveReqVO bean);

    GoViewWorkspaceRespVO convert(GoViewWorkspaceDO bean);

    List<GoViewWorkspaceRespVO> convertList(List<GoViewWorkspaceDO> list);
}
