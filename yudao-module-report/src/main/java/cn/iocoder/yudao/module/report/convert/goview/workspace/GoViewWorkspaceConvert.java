package cn.iocoder.yudao.module.report.convert.goview.workspace;

import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceDO;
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
