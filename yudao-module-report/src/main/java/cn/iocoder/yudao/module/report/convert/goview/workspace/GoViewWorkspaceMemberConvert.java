package cn.iocoder.yudao.module.report.convert.goview.workspace;

import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceMemberRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceMemberSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceMemberDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewWorkspaceMemberConvert {

    GoViewWorkspaceMemberConvert INSTANCE = Mappers.getMapper(GoViewWorkspaceMemberConvert.class);

    GoViewWorkspaceMemberDO convert(GoViewWorkspaceMemberSaveReqVO bean);

    GoViewWorkspaceMemberRespVO convert(GoViewWorkspaceMemberDO bean);

    List<GoViewWorkspaceMemberRespVO> convertList(List<GoViewWorkspaceMemberDO> list);
}
