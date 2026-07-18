package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.data.GoViewDataRespVO;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_SQL_ONLY_SELECT;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@Import(GoViewDataServiceImpl.class)
public class GoViewDataServiceImplTest extends BaseDbUnitTest {

    @Resource
    private GoViewDataServiceImpl goViewDataService;

    @MockitoBean
    private GoViewWorkspaceAccessService workspaceAccessService;

    @MockitoBean
    private JdbcTemplate jdbcTemplate;

    @Test
    public void testGetDataBySQL() {
        // 准备参数
        String sql = "SELECT 1 AS id, '芋道源码' AS name UNION ALL SELECT 2 AS id, '芋道' AS name";
        GoViewDataRespVO expected = new GoViewDataRespVO();
        expected.setDimensions(List.of("id", "name"));
        expected.setSource(new LinkedList<>(List.of(
                Map.of("id", 1L, "name", "芋道源码"),
                Map.of("id", 2L, "name", "芋道"))));
        when(jdbcTemplate.query(any(PreparedStatementCreator.class),
                org.mockito.ArgumentMatchers.<ResultSetExtractor<GoViewDataRespVO>>any())).thenReturn(expected);

        // 调用
        GoViewDataRespVO dataBySQL = goViewDataService.getDataBySQL(sql);
        // 断言
        assertEquals(2, dataBySQL.getDimensions().size());
        assertEquals(2, dataBySQL.getDimensions().size());
        assertEquals(2, dataBySQL.getSource().get(0).size());
        assertEquals(1L, dataBySQL.getSource().get(0).get("id"));
        assertEquals("芋道源码", dataBySQL.getSource().get(0).get("name"));
        assertEquals(2, dataBySQL.getSource().get(1).size());
        assertEquals(2L, dataBySQL.getSource().get(1).get("id"));
        assertEquals("芋道", dataBySQL.getSource().get(1).get("name"));
    }

    @Test
    public void testRejectSideEffectSelect() {
        assertServiceException(() -> goViewDataService.getDataBySQL("SELECT pg_sleep(10)"), GO_VIEW_SQL_ONLY_SELECT);
        assertServiceException(() -> goViewDataService.getDataBySQL("WITH removed AS (DELETE FROM users RETURNING *) SELECT * FROM removed"),
                GO_VIEW_SQL_ONLY_SELECT);
    }

}
