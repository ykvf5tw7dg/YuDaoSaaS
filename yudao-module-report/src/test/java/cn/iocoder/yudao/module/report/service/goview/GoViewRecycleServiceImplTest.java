package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.test.core.ut.BaseMockitoUnitTest;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewComponentMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFolderMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewProjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class GoViewRecycleServiceImplTest extends BaseMockitoUnitTest {

    @InjectMocks
    private GoViewRecycleServiceImpl recycleService;

    @Mock
    private GoViewProjectMapper projectMapper;
    @Mock
    private GoViewFolderMapper folderMapper;
    @Mock
    private GoViewComponentMapper componentMapper;

    @Test
    void cleanExpired_deletesAllRecycleTypes() {
        LocalDateTime expiredBefore = LocalDateTime.of(2026, 7, 6, 2, 15);
        when(projectMapper.deleteExpired(expiredBefore)).thenReturn(2);
        when(folderMapper.deleteExpired(expiredBefore)).thenReturn(1);
        when(componentMapper.deleteExpired(expiredBefore)).thenReturn(3);

        int count = recycleService.cleanExpired(expiredBefore);

        assertEquals(6, count);
        verify(projectMapper).deleteExpired(expiredBefore);
        verify(folderMapper).deleteExpired(expiredBefore);
        verify(componentMapper).deleteExpired(expiredBefore);
    }
}
