package cn.iocoder.yudao.module.oa.service.workreport;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.oa.controller.admin.workreport.vo.*;
import cn.iocoder.yudao.module.oa.dal.dataobject.workreport.WorkReportDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 工作汇报 Service 接口
 *
 * @author gnomeshgh
 */
public interface WorkReportService {

    /**
     * 创建工作汇报
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long saveWorkReport(@Valid WorkReportSaveReqVO createReqVO);

    /**
     * 提交工作汇报
     *
     * @param saveReqVO 保存信息
     * @return 编号
     */
    Long submitWorkReport(@Valid WorkReportSaveReqVO saveReqVO);

    /**
     * 更新工作汇报
     *
     * @param updateReqVO 更新信息
     */
    void updateWorkReport(@Valid WorkReportSaveReqVO updateReqVO);

    /**
     * 删除工作汇报
     *
     * @param id 编号
     */
    void deleteWorkReport(Long id);

    /**
     * 批量删除工作汇报
     *
     * @param ids 编号列表
     */
    void deleteWorkReportListByIds(List<Long> ids);

    /**
     * 获得工作汇报
     *
     * @param id 编号
     * @return 工作汇报
     */
    WorkReportRespVO getWorkReport(Long id);

    /**
     * 获得我的工作汇报分页
     *
     * @param pageReqVO 分页查询
     * @return 工作汇报分页
     */
    PageResult<WorkReportRespVO> getMyReportPage(WorkReportPageReqVO pageReqVO);

    /**
     * 获得下级工作汇报分页
     *
     * @param pageReqVO 分页查询
     * @return 工作汇报分页
     */
    PageResult<WorkReportRespVO> getSubordinateReportPage(WorkReportPageReqVO pageReqVO);

}
