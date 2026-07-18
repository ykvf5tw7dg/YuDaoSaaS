package cn.iocoder.yudao.module.report.convert.goview.fun;

import cn.iocoder.yudao.module.report.controller.admin.goview.fun.vo.GoViewFunRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.fun.vo.GoViewFunSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fun.GoViewFunDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewFunConvert {

    GoViewFunConvert INSTANCE = Mappers.getMapper(GoViewFunConvert.class);

    GoViewFunDO convert(GoViewFunSaveReqVO bean);

    GoViewFunRespVO convert(GoViewFunDO bean);

    List<GoViewFunRespVO> convertList(List<GoViewFunDO> list);
}
