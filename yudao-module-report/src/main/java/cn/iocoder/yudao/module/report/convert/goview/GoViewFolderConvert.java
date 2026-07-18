package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.folder.GoViewFolderCreateReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.folder.GoViewFolderRespVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFolderDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewFolderConvert {

    GoViewFolderConvert INSTANCE = Mappers.getMapper(GoViewFolderConvert.class);

    GoViewFolderDO convert(GoViewFolderCreateReqVO bean);

    GoViewFolderRespVO convert(GoViewFolderDO bean);

    List<GoViewFolderRespVO> convertList(List<GoViewFolderDO> list);
}
