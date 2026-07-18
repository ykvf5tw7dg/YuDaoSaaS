package cn.iocoder.yudao.module.report.service.goview.recycle;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.recycle.vo.GoViewRecyclePageReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.recycle.vo.GoViewRecycleItemRespVO;

/**
 * GoView 回收站 Service 接口
 */
public interface GoViewRecycleService {

    int RETENTION_DAYS = 7;

    /**
     * 回收站分页查询
     */
    PageResult<GoViewRecycleItemRespVO> getRecyclePage(GoViewRecyclePageReqVO reqVO);

    /**
     * 恢复回收站数据
     */
    void restore(String type, java.util.List<Long> ids);

    /**
     * 彻底删除回收站数据
     */
    void purge(String type, java.util.List<Long> ids);

    /**
     * 永久清理删除时间早于指定时间的回收站数据。
     *
     * @return 清理总数
     */
    int cleanExpired(java.time.LocalDateTime expiredBefore);
}
