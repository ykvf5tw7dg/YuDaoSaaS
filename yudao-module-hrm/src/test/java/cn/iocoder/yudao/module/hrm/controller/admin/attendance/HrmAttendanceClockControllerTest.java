package cn.iocoder.yudao.module.hrm.controller.admin.attendance;

import cn.iocoder.yudao.framework.jackson.config.YudaoJacksonAutoConfiguration;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockSaveReqVO;
import cn.iocoder.yudao.module.hrm.service.attendance.HrmAttendanceClockService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

// TODO @AI：controller 不写单测；（如果你只是为了临时验证，可以写下；写完需要删除）
/**
 * {@link HrmAttendanceClockController} 的 HTTP 时间契约测试
 *
 * @author 芋道源码
 */
public class HrmAttendanceClockControllerTest {

    private MockMvc mockMvc;
    private HrmAttendanceClockService attendanceClockService;

    @BeforeEach
    public void setUp() {
        HrmAttendanceClockController controller = new HrmAttendanceClockController();
        attendanceClockService = mock(HrmAttendanceClockService.class);
        ReflectionTestUtils.setField(controller, "attendanceClockService", attendanceClockService);
        ObjectMapper objectMapper = new ObjectMapper().registerModule(
                new YudaoJacksonAutoConfiguration().timestampSupportModuleBean());
        mockMvc = standaloneSetup(controller)
                .setMessageConverters(new MappingJackson2HttpMessageConverter(objectMapper))
                .build();
    }

    @Test
    public void testCreateAttendanceClock_timestampBody() throws Exception {
        // 准备参数
        LocalDateTime attendanceTime = LocalDateTime.of(2026, 7, 31, 9, 0);
        LocalDateTime clockTime = LocalDateTime.of(2026, 7, 31, 9, 5);
        long attendanceTimestamp = toTimestamp(attendanceTime);
        long clockTimestamp = toTimestamp(clockTime);
        when(attendanceClockService.createAttendanceClock(any())).thenReturn(1L);

        // 调用
        mockMvc.perform(post("/hrm/attendance-clock/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format(
                                "{\"employeeId\":1,\"type\":1,\"attendanceTime\":%d,\"clockTime\":%d}",
                                attendanceTimestamp, clockTimestamp)))
                .andExpect(status().isOk());

        // 断言
        ArgumentCaptor<HrmAttendanceClockSaveReqVO> reqVOCaptor =
                ArgumentCaptor.forClass(HrmAttendanceClockSaveReqVO.class);
        verify(attendanceClockService).createAttendanceClock(reqVOCaptor.capture());
        assertEquals(attendanceTime, reqVOCaptor.getValue().getAttendanceTime());
        assertEquals(clockTime, reqVOCaptor.getValue().getClockTime());
    }

    private static long toTimestamp(LocalDateTime time) {
        return time.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

}
