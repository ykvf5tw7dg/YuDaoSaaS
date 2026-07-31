package cn.iocoder.yudao.module.hrm.controller.admin.portal.attendance;

import cn.iocoder.yudao.framework.jackson.config.YudaoJacksonAutoConfiguration;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.leave.HrmAttendanceLeaveCreateReqVO;
import cn.iocoder.yudao.module.hrm.service.attendance.HrmAttendanceLeaveService;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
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
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

// TODO @AI：controller 不写单测；（如果你只是为了临时验证，可以写下；写完需要删除）
/**
 * {@link HrmPortalAttendanceLeaveController} 的 HTTP 时间契约测试
 *
 * @author 芋道源码
 */
public class HrmPortalAttendanceLeaveControllerTest {

    private MockMvc mockMvc;
    private HrmAttendanceLeaveService attendanceLeaveService;

    @BeforeEach
    public void setUp() {
        HrmPortalAttendanceLeaveController controller = new HrmPortalAttendanceLeaveController();
        HrmEmployeeService employeeService = mock(HrmEmployeeService.class);
        attendanceLeaveService = mock(HrmAttendanceLeaveService.class);
        ReflectionTestUtils.setField(controller, "employeeService", employeeService);
        ReflectionTestUtils.setField(controller, "attendanceLeaveService", attendanceLeaveService);
        ObjectMapper objectMapper = new ObjectMapper().registerModule(
                new YudaoJacksonAutoConfiguration().timestampSupportModuleBean());
        mockMvc = standaloneSetup(controller)
                .setMessageConverters(new MappingJackson2HttpMessageConverter(objectMapper))
                .build();
    }

    @Test
    public void testCreateAttendanceLeave_timestampBody() throws Exception {
        // 准备参数
        LocalDateTime startTime = LocalDateTime.of(2026, 7, 31, 9, 0);
        LocalDateTime endTime = LocalDateTime.of(2026, 7, 31, 18, 0);
        long startTimestamp = toTimestamp(startTime);
        long endTimestamp = toTimestamp(endTime);
        when(attendanceLeaveService.createLeaveApplication(isNull(), any())).thenReturn(1L);

        // 调用
        mockMvc.perform(post("/hrm/portal/attendance/leave/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format(
                                "{\"type\":\"事假\",\"startTime\":%d,\"endTime\":%d,"
                                        + "\"day\":1,\"reason\":\"个人事务\"}",
                                startTimestamp, endTimestamp)))
                .andExpect(status().isOk());

        // 断言
        ArgumentCaptor<HrmAttendanceLeaveCreateReqVO> reqVOCaptor =
                ArgumentCaptor.forClass(HrmAttendanceLeaveCreateReqVO.class);
        verify(attendanceLeaveService).createLeaveApplication(isNull(), reqVOCaptor.capture());
        assertEquals(startTime, reqVOCaptor.getValue().getStartTime());
        assertEquals(endTime, reqVOCaptor.getValue().getEndTime());
    }

    private static long toTimestamp(LocalDateTime time) {
        return time.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

}
