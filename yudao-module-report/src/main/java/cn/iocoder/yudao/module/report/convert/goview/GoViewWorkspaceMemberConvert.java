package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.member.GoViewWorkspaceMemberRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.member.GoViewWorkspaceMemberSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewWorkspaceMemberDO;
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
