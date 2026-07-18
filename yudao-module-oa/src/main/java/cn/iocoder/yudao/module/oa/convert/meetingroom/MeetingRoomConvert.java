package cn.iocoder.yudao.module.oa.convert.meetingroom;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.meetingroom.vo.meetingroom.MeetingRoomRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.meetingroom.vo.meetingroom.MeetingRoomSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.meetingroom.MeetingRoomDO;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Mapper
public interface MeetingRoomConvert {

    MeetingRoomConvert INSTANCE = Mappers.getMapper(MeetingRoomConvert.class);

    @Mapping(target = "equipment", ignore = true)
    @Mapping(target = "bookingMembers", ignore = true)
    MeetingRoomDO convert(MeetingRoomSaveReqVO bean);

    @Mapping(target = "equipment", ignore = true)
    @Mapping(target = "bookingMembers", ignore = true)
    MeetingRoomRespVO convert(MeetingRoomDO bean);

    List<MeetingRoomRespVO> convertList(List<MeetingRoomDO> list);

    PageResult<MeetingRoomRespVO> convertPage(PageResult<MeetingRoomDO> page);

    @AfterMapping
    default void afterConvertToDO(MeetingRoomSaveReqVO source, @MappingTarget MeetingRoomDO target) {
        if (CollUtil.isNotEmpty(source.getEquipment())) {
            target.setEquipment(String.join(",", source.getEquipment()));
        }
        if (CollUtil.isNotEmpty(source.getBookingMembers())) {
            target.setBookingMembers(source.getBookingMembers().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(",")));
        }
    }

    @AfterMapping
    default void afterConvertToRespVO(MeetingRoomDO source, @MappingTarget MeetingRoomRespVO target) {
        if (StrUtil.isNotBlank(source.getEquipment())) {
            target.setEquipment(Arrays.asList(source.getEquipment().split(",")));
        }
        if (StrUtil.isNotBlank(source.getBookingMembers())) {
            target.setBookingMembers(Arrays.stream(source.getBookingMembers().split(","))
                .map(Long::valueOf)
                .collect(Collectors.toList()));
        }
    }

}
