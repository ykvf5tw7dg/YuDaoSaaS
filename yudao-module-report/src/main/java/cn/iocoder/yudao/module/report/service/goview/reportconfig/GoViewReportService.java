package cn.iocoder.yudao.module.report.service.goview.reportconfig;

import cn.iocoder.yudao.module.report.controller.admin.goview.reportconfig.vo.GoViewReportSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.reportconfig.GoViewReportDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 报表配置 Service 接口
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewReportService {

    /**
     * 创建报表
     *
     * @param reqVO 报表信息
     * @return 新创建的报表编号
     */
    Long createReport(@Valid GoViewReportSaveReqVO reqVO);

    /**
     * 更新报表
     *
     * @param reqVO 报表更新信息（必须包含 id）
     */
    void updateReport(@Valid GoViewReportSaveReqVO reqVO);

    /**
     * 删除报表（逻辑删除）
     *
     * @param id 报表编号
     */
    void deleteReport(Long id);

    /**
     * 获得单个报表详情
     *
     * @param id 报表编号
     * @return 报表 DO，不存在时抛 GO_VIEW_REPORT_NOT_EXISTS 异常
     */
    GoViewReportDO getReport(Long id);

    /**
     * 获得所有报表列表
     *
     * @return 报表 DO 列表
     */
    List<GoViewReportDO> getReportList();
}
