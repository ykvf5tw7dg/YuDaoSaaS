package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.datasource.GoViewDatasourceSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.datasource.GoViewDatasourceTypeRespVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewDatasourceDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewDatasourceMapper;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertPojoEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.framework.test.core.util.RandomUtils.*;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_DATASOURCE_NOT_EXISTS;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_DATASOURCE_NOT_OK;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@Import(GoViewDatasourceServiceImpl.class)
public class GoViewDatasourceServiceImplTest extends BaseDbUnitTest {

    @Resource
    private GoViewDatasourceServiceImpl goViewDatasourceService;

    @Resource
    private GoViewDatasourceMapper goViewDatasourceMapper;

    @MockitoBean
    private GoViewWorkspaceAccessService workspaceAccessService;

    private void configureValidDatasource(GoViewDatasourceSaveReqVO reqVO) {
        reqVO.setWorkspaceId(1L);
        reqVO.setDbType("mysql_5_7");
        reqVO.setDriverClass("com.mysql.cj.jdbc.Driver");
        reqVO.setUrl("jdbc:mysql://localhost:3306/test");
    }

    @Test
    public void testCreateDatasource_success() {
        GoViewDatasourceSaveReqVO reqVO = randomPojo(GoViewDatasourceSaveReqVO.class, o -> o.setPassword(null));
        configureValidDatasource(reqVO);

        Long id = goViewDatasourceService.createDatasource(reqVO);
        assertNotNull(id);
        GoViewDatasourceDO datasource = goViewDatasourceMapper.selectById(id);
        assertPojoEquals(reqVO, datasource);
    }

    @Test
    public void testUpdateDatasource_success() {
        GoViewDatasourceDO dbDatasource = randomPojo(GoViewDatasourceDO.class, o -> o.setPassword(null));
        goViewDatasourceMapper.insert(dbDatasource);
        GoViewDatasourceSaveReqVO reqVO = randomPojo(GoViewDatasourceSaveReqVO.class,
                o -> { o.setId(dbDatasource.getId()); o.setPassword(null); });
        configureValidDatasource(reqVO);
        reqVO.setWorkspaceId(dbDatasource.getWorkspaceId());

        goViewDatasourceService.updateDatasource(reqVO);
        GoViewDatasourceDO updated = goViewDatasourceMapper.selectById(reqVO.getId());
        assertPojoEquals(reqVO, updated);
    }

    @Test
    public void testUpdateDatasource_notExists() {
        GoViewDatasourceSaveReqVO reqVO = randomPojo(GoViewDatasourceSaveReqVO.class);
        configureValidDatasource(reqVO);
        assertServiceException(() -> goViewDatasourceService.updateDatasource(reqVO), GO_VIEW_DATASOURCE_NOT_EXISTS);
    }

    @Test
    public void testDeleteDatasource_success() {
        GoViewDatasourceDO dbDatasource = randomPojo(GoViewDatasourceDO.class, o -> o.setPassword(null));
        dbDatasource.setWorkspaceId(1L);
        goViewDatasourceMapper.insert(dbDatasource);

        goViewDatasourceService.deleteDatasource(dbDatasource.getId());
        assertNull(goViewDatasourceMapper.selectById(dbDatasource.getId()));
    }

    @Test
    public void testDeleteDatasource_notExists() {
        assertServiceException(() -> goViewDatasourceService.deleteDatasource(randomLongId()), GO_VIEW_DATASOURCE_NOT_EXISTS);
    }

    @Test
    public void testGetDatasource() {
        GoViewDatasourceDO dbDatasource = randomPojo(GoViewDatasourceDO.class, o -> o.setPassword(null));
        dbDatasource.setWorkspaceId(1L);
        goViewDatasourceMapper.insert(dbDatasource);

        GoViewDatasourceDO datasource = goViewDatasourceService.getDatasource(dbDatasource.getId());
        assertPojoEquals(dbDatasource, datasource);
    }

    @Test
    public void testGetDatasourceList() {
        GoViewDatasourceDO dbDatasource = randomPojo(GoViewDatasourceDO.class, o -> o.setPassword(null));
        dbDatasource.setWorkspaceId(1L);
        goViewDatasourceMapper.insert(dbDatasource);

        when(workspaceAccessService.getReadableWorkspaceIds()).thenReturn(List.of(1L));
        List<GoViewDatasourceDO> list = goViewDatasourceService.getDatasourceList(null);
        assertTrue(list.size() >= 1);
        assertTrue(list.stream().anyMatch(d -> d.getId().equals(dbDatasource.getId())));
    }

    @Test
    public void testGetDatasourceTypeList() {
        List<GoViewDatasourceTypeRespVO> typeList = goViewDatasourceService.getDatasourceTypeList();
        assertNotNull(typeList);
        assertTrue(typeList.size() >= 20);
        assertNotNull(typeList.get(0).getType());
        assertNotNull(typeList.get(0).getDisplayName());
    }

    @Test
    public void testTestConnection_invalidDriver() {
        GoViewDatasourceSaveReqVO reqVO = new GoViewDatasourceSaveReqVO();
        reqVO.setWorkspaceId(1L);
        reqVO.setDbType("mysql_5_7");
        reqVO.setDriverClass("com.invalid.Driver");
        reqVO.setUrl("jdbc:invalid://localhost/test");
        reqVO.setUsername("root");
        reqVO.setPassword("123456");

        assertServiceException(() -> goViewDatasourceService.testConnection(reqVO), GO_VIEW_DATASOURCE_NOT_OK,
                "驱动类与数据源类型不匹配");
    }

    @Test
    public void testTestConnection_invalidUrl() {
        GoViewDatasourceSaveReqVO reqVO = new GoViewDatasourceSaveReqVO();
        reqVO.setWorkspaceId(1L);
        reqVO.setDbType("mysql_5_7");
        reqVO.setDriverClass("com.mysql.cj.jdbc.Driver");
        reqVO.setUrl("jdbc:mysql://[invalid");
        reqVO.setUsername("root");
        reqVO.setPassword("123456");

        ServiceException exception = assertThrows(ServiceException.class,
                () -> goViewDatasourceService.testConnection(reqVO));
        assertEquals(GO_VIEW_DATASOURCE_NOT_OK.getCode(), exception.getCode());
    }

    @Test
    public void testGetDatasource_notExists() {
        assertNull(goViewDatasourceService.getDatasource(randomLongId()));
    }
}
