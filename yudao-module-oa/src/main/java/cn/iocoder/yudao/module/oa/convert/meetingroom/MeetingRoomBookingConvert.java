package cn.iocoder.yudao.module.oa.convert.meetingroom;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.meetingroom.vo.meetingroom.MeetingRoomBookingRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.meetingroom.vo.meetingroom.MeetingRoomBookingSaveReqVO;
import cn.iocoder.yudao.module.oa.controller.admin.meetingroom.vo.meetingroom.MeetingRoomBookingScheduleRespVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.meetingroom.MeetingRoomBookingDO;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Mapper
public interface MeetingRoomBookingConvert {

    MeetingRoomBookingConvert INSTANCE = Mappers.getMapper(MeetingRoomBookingConvert.class);

    @Mapping(target = "attendees", ignore = true)
    @Mapping(target = "attendeeNames", ignore = true)
    @Mapping(target = "attachmentUrls", ignore = true)
    MeetingRoomBookingDO convert(MeetingRoomBookingSaveReqVO bean);

    @Mapping(target = "attendees", ignore = true)
    @Mapping(target = "attendeeNames", ignore = true)
    MeetingRoomBookingRespVO convert(MeetingRoomBookingDO bean);

    List<MeetingRoomBookingRespVO> convertList(List<MeetingRoomBookingDO> list);

    PageResult<MeetingRoomBookingRespVO> convertPage(PageResult<MeetingRoomBookingDO> page);

    MeetingRoomBookingScheduleRespVO.BookingItem convertToBookingItem(MeetingRoomBookingDO bean);

    @AfterMapping
    default void afterConvertToDO(MeetingRoomBookingSaveReqVO source, @MappingTarget MeetingRoomBookingDO target) {
        if (CollUtil.isNotEmpty(source.getAttendees())) {
            target.setAttendees(source.getAttendees().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(",")));
        }
        if (CollUtil.isNotEmpty(source.getAttendeeNames())) {
            target.setAttendeeNames(String.join(",", source.getAttendeeNames()));
        }
    }

    @AfterMapping
    default void afterConvertToRespVO(MeetingRoomBookingDO source, @MappingTarget MeetingRoomBookingRespVO target) {
        if (StrUtil.isNotBlank(source.getAttendees())) {
            target.setAttendees(Arrays.stream(source.getAttendees().split(","))
                .map(Long::valueOf)
                .collect(Collectors.toList()));
        }
        if (StrUtil.isNotBlank(source.getAttendeeNames())) {
            target.setAttendeeNames(Arrays.asList(source.getAttendeeNames().split(",")));
        }
    }

}
