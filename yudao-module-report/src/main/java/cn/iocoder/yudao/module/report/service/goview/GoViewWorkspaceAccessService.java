package cn.iocoder.yudao.module.report.service.goview;

import java.util.List;

/**
 * GoView 工作空间对象级访问控制。
 */
public interface GoViewWorkspaceAccessService {

    void checkReadable(Long workspaceId);

    void checkWritable(Long workspaceId);

    List<Long> getReadableWorkspaceIds();

}
