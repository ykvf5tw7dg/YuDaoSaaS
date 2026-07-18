package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.recycle.RecyclePageReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.recycle.RecycleItemRespVO;

/**
 * GoView 回收站 Service 接口
 */
public interface GoViewRecycleService {

    /**
     * 回收站分页查询
     */
    PageResult<RecycleItemRespVO> getRecyclePage(RecyclePageReqVO reqVO);

    /**
     * 恢复回收站数据
     */
    void restore(String type, java.util.List<Long> ids);

    /**
     * 彻底删除回收站数据
     */
    void purge(String type, java.util.List<Long> ids);
}
