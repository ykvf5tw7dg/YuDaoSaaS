package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.fill.GoViewFillDataSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.fill.GoViewFillSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.flow.GoViewFlowSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.fun.GoViewFunSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.global.GoViewGlobalSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.record.GoViewRecordExecuteReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.record.GoViewRecordSaveReqVO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFillDataMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFillMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFlowMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFunMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewGlobalMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewRecordMapper;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.web.client.RestTemplate;

import jakarta.annotation.Resource;

import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FILL_NOT_EXISTS;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FLOW_NOT_EXISTS;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FUN_NOT_EXISTS;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_GLOBAL_NOT_EXISTS;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_RECORD_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * AvueData 迁移功能的核心服务回归测试。
 *
 * 覆盖数据集、数据填报、工作流、全局变量和函数库的持久化、空间隔离、更新、删除，
 * 同时验证静态数据集执行以及填报数据级联删除。
 */
@Import({GoViewRecordServiceImpl.class, GoViewFillServiceImpl.class, GoViewFlowServiceImpl.class,
        GoViewGlobalServiceImpl.class, GoViewFunServiceImpl.class})
class GoViewAvueFeatureServiceImplTest extends BaseDbUnitTest {

    private static final Long WORKSPACE_ID = 6L;
    private static final Long OTHER_WORKSPACE_ID = 7L;

    @Resource private GoViewRecordServiceImpl recordService;
    @Resource private GoViewFillServiceImpl fillService;
    @Resource private GoViewFlowServiceImpl flowService;
    @Resource private GoViewGlobalServiceImpl globalService;
    @Resource private GoViewFunServiceImpl funService;

    @Resource private GoViewRecordMapper recordMapper;
    @Resource private GoViewFillMapper fillMapper;
    @Resource private GoViewFillDataMapper fillDataMapper;
    @Resource private GoViewFlowMapper flowMapper;
    @Resource private GoViewGlobalMapper globalMapper;
    @Resource private GoViewFunMapper funMapper;

    @MockitoBean private GoViewDataService dataService;
    @MockitoBean private RestTemplate restTemplate;

    @Test
    void shouldManageAndExecuteStaticRecordWithinWorkspace() {
        GoViewRecordSaveReqVO create = new GoViewRecordSaveReqVO();
        create.setWorkspaceId(WORKSPACE_ID);
        create.setName("季度销售数据");
        create.setDataType(0);
        create.setDataData("[{\"quarter\":\"Q1\",\"sales\":128000},{\"quarter\":\"Q2\",\"sales\":156000}]");
        create.setStatus(1);
        Long id = recordService.createRecord(create);

        GoViewRecordExecuteReqVO execute = new GoViewRecordExecuteReqVO();
        execute.setId(id);
        execute.setMaxRows(100);
        assertEquals(2, recordService.executeRecord(execute).getSource().size());
        assertEquals(2, recordService.executeRecord(execute).getDimensions().size());
        assertTrue(recordService.getRecordList(WORKSPACE_ID).stream().anyMatch(item -> id.equals(item.getId())));
        assertFalse(recordService.getRecordList(OTHER_WORKSPACE_ID).stream().anyMatch(item -> id.equals(item.getId())));

        create.setId(id);
        create.setName("季度销售数据-已更新");
        recordService.updateRecord(create);
        assertEquals("季度销售数据-已更新", recordMapper.selectById(id).getName());

        recordService.deleteRecord(id);
        assertNull(recordMapper.selectById(id));
        assertServiceException(() -> recordService.deleteRecord(id), GO_VIEW_RECORD_NOT_EXISTS);
    }

    @Test
    void shouldManageFillDataAndDeleteChildrenWithDefinition() {
        GoViewFillSaveReqVO fill = new GoViewFillSaveReqVO();
        fill.setWorkspaceId(WORKSPACE_ID);
        fill.setName("客户订单填报");
        fill.setOptions("{\"column\":[{\"label\":\"订单编号\",\"prop\":\"orderNo\",\"type\":\"input\"}]}");
        fill.setStatus(1);
        fill.setSort(10);
        Long fillId = fillService.createFill(fill);

        GoViewFillDataSaveReqVO data = new GoViewFillDataSaveReqVO();
        data.setFillId(fillId);
        data.setDataJson("{\"orderNo\":\"DEMO-001\"}");
        data.setStatus(1);
        Long dataId = fillService.createFillData(data);
        assertEquals(1, fillDataMapper.selectById(dataId).getVersion());

        data.setId(dataId);
        data.setDataJson("{\"orderNo\":\"DEMO-002\"}");
        fillService.updateFillData(data);
        assertEquals(2, fillDataMapper.selectById(dataId).getVersion());
        assertTrue(fillService.getEnabledFillList(WORKSPACE_ID).stream().anyMatch(item -> fillId.equals(item.getId())));
        assertFalse(fillService.getEnabledFillList(OTHER_WORKSPACE_ID).stream().anyMatch(item -> fillId.equals(item.getId())));

        fillService.deleteFill(fillId);
        assertNull(fillMapper.selectById(fillId));
        assertNull(fillDataMapper.selectById(dataId));
        assertServiceException(() -> fillService.deleteFill(fillId), GO_VIEW_FILL_NOT_EXISTS);
    }

    @Test
    void shouldManageFlowWithinWorkspace() {
        GoViewFlowSaveReqVO flow = new GoViewFlowSaveReqVO();
        flow.setWorkspaceId(WORKSPACE_ID);
        flow.setName("订单处理工作流");
        flow.setContent("{\"version\":1,\"nodes\":[],\"edges\":[]}");
        flow.setStatus(1);
        flow.setVersion(1);
        Long id = flowService.createFlow(flow);

        assertTrue(flowService.getFlowList(WORKSPACE_ID).stream().anyMatch(item -> id.equals(item.getId())));
        assertFalse(flowService.getFlowList(OTHER_WORKSPACE_ID).stream().anyMatch(item -> id.equals(item.getId())));
        flow.setId(id);
        flow.setName("订单处理工作流-已更新");
        flowService.updateFlow(flow);
        assertEquals("订单处理工作流-已更新", flowMapper.selectById(id).getName());

        flowService.deleteFlow(id);
        assertNull(flowMapper.selectById(id));
        assertServiceException(() -> flowService.deleteFlow(id), GO_VIEW_FLOW_NOT_EXISTS);
    }

    @Test
    void shouldManageGlobalVariableWithinWorkspace() {
        GoViewGlobalSaveReqVO global = new GoViewGlobalSaveReqVO();
        global.setWorkspaceId(WORKSPACE_ID);
        global.setName("API 基础地址");
        global.setVarType("api_base_url");
        global.setValue("https://api.example.com");
        Long id = globalService.createGlobal(global);

        assertTrue(globalService.getGlobalList(WORKSPACE_ID).stream().anyMatch(item -> id.equals(item.getId())));
        assertFalse(globalService.getGlobalList(OTHER_WORKSPACE_ID).stream().anyMatch(item -> id.equals(item.getId())));
        global.setId(id);
        global.setValue("https://api-v2.example.com");
        globalService.updateGlobal(global);
        assertEquals("https://api-v2.example.com", globalMapper.selectById(id).getValue());

        globalService.deleteGlobal(id);
        assertNull(globalMapper.selectById(id));
        assertServiceException(() -> globalService.deleteGlobal(id), GO_VIEW_GLOBAL_NOT_EXISTS);
    }

    @Test
    void shouldManageFunctionWithinWorkspace() {
        GoViewFunSaveReqVO fun = new GoViewFunSaveReqVO();
        fun.setWorkspaceId(WORKSPACE_ID);
        fun.setName("金额格式化");
        fun.setFunType("0");
        fun.setContent("function format(value) { return String(value); }");
        Long id = funService.createFun(fun);

        assertTrue(funService.getFunList(WORKSPACE_ID).stream().anyMatch(item -> id.equals(item.getId())));
        assertFalse(funService.getFunList(OTHER_WORKSPACE_ID).stream().anyMatch(item -> id.equals(item.getId())));
        fun.setId(id);
        fun.setReturnType("string");
        funService.updateFun(fun);
        assertEquals("string", funMapper.selectById(id).getReturnType());

        funService.deleteFun(id);
        assertNull(funMapper.selectById(id));
        assertServiceException(() -> funService.deleteFun(id), GO_VIEW_FUN_NOT_EXISTS);
    }
}
