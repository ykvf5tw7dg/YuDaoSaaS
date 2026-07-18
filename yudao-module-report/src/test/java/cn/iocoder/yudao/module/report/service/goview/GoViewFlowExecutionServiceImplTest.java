package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFlowExecutionMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFlowNodeLogMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewLlmMapper;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class GoViewFlowExecutionServiceImplTest {

    @Test
    void shouldInjectGoViewRecordServiceWhenBizLogRecordServiceHasSameName() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
            // bizlog 框架在正式应用中注册的同名 Bean，正是本次启动失败的触发条件。
            context.registerBean("recordService", Object.class, Object::new);
            context.registerBean("goViewRecordServiceImpl", GoViewRecordService.class,
                    () -> mock(GoViewRecordService.class));
            context.registerBean("flowService", GoViewFlowService.class, () -> mock(GoViewFlowService.class));
            context.registerBean("dataService", GoViewDataService.class, () -> mock(GoViewDataService.class));
            context.registerBean("pushRuntimeService", GoViewPushRuntimeService.class,
                    () -> mock(GoViewPushRuntimeService.class));
            context.registerBean("executionMapper", GoViewFlowExecutionMapper.class,
                    () -> mock(GoViewFlowExecutionMapper.class));
            context.registerBean("nodeLogMapper", GoViewFlowNodeLogMapper.class,
                    () -> mock(GoViewFlowNodeLogMapper.class));
            context.registerBean("llmMapper", GoViewLlmMapper.class, () -> mock(GoViewLlmMapper.class));
            context.registerBean(GoViewFlowExecutionServiceImpl.class);

            context.refresh();

            assertNotNull(context.getBean(GoViewFlowExecutionServiceImpl.class));
        }
    }
}
