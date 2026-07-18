package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.pushchannel.GoViewPushChannelRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.pushchannel.GoViewPushChannelSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewPushChannelDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewPushChannelConvert {

    GoViewPushChannelConvert INSTANCE = Mappers.getMapper(GoViewPushChannelConvert.class);

    GoViewPushChannelDO convert(GoViewPushChannelSaveReqVO bean);

    GoViewPushChannelRespVO convert(GoViewPushChannelDO bean);

    List<GoViewPushChannelRespVO> convertList(List<GoViewPushChannelDO> list);
}
