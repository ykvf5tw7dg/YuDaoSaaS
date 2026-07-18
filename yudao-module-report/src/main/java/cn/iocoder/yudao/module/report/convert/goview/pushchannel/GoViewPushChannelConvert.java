package cn.iocoder.yudao.module.report.convert.goview.pushchannel;

import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushChannelRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushChannelSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel.GoViewPushChannelDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewPushChannelConvert {

    GoViewPushChannelConvert INSTANCE = Mappers.getMapper(GoViewPushChannelConvert.class);

    GoViewPushChannelDO convert(GoViewPushChannelSaveReqVO bean);

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "secretKey", ignore = true)
    @Mapping(target = "appKey", ignore = true)
    GoViewPushChannelRespVO convert(GoViewPushChannelDO bean);

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "secretKey", ignore = true)
    @Mapping(target = "appKey", ignore = true)
    List<GoViewPushChannelRespVO> convertList(List<GoViewPushChannelDO> list);
}
