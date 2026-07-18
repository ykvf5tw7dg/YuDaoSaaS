package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.projectmember.GoViewProjectMemberRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.projectmember.GoViewProjectMemberSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewProjectMemberDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewProjectMemberConvert {

    GoViewProjectMemberConvert INSTANCE = Mappers.getMapper(GoViewProjectMemberConvert.class);

    GoViewProjectMemberDO convert(GoViewProjectMemberSaveReqVO bean);

    GoViewProjectMemberRespVO convert(GoViewProjectMemberDO bean);

    List<GoViewProjectMemberRespVO> convertList(List<GoViewProjectMemberDO> list);
}
