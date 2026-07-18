package cn.iocoder.yudao.module.report.convert.goview.project;

import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.GoViewProjectMemberRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.GoViewProjectMemberSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectMemberDO;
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
