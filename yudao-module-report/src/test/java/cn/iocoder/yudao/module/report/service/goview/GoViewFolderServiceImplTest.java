package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFolderDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewProjectDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFolderMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewProjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Import(GoViewFolderServiceImpl.class)
class GoViewFolderServiceImplTest extends BaseDbUnitTest {

    @Resource
    private GoViewFolderServiceImpl goViewFolderService;
    @Resource
    private GoViewFolderMapper goViewFolderMapper;
    @Resource
    private GoViewProjectMapper goViewProjectMapper;

    @Test
    void getFolderList_returnsDirectItemCount() {
        GoViewFolderDO folder = GoViewFolderDO.builder()
                .workspaceId(1L).parentId(0L).name("目标文件夹").sort(0).build();
        goViewFolderMapper.insert(folder);
        goViewFolderMapper.insert(GoViewFolderDO.builder()
                .workspaceId(1L).parentId(folder.getId()).name("子文件夹").sort(0).build());

        goViewProjectMapper.insert(GoViewProjectDO.builder()
                .name("项目一").workspaceId(1L).folderId(folder.getId()).status(1).sort(0).build());
        goViewProjectMapper.insert(GoViewProjectDO.builder()
                .name("项目二").workspaceId(1L).folderId(folder.getId()).status(1).sort(0).build());

        List<GoViewFolderDO> folders = goViewFolderService.getFolderList(1L, 0L);

        assertEquals(1, folders.size());
        assertEquals(3L, folders.get(0).getItemCount());
    }
}
