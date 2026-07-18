package cn.iocoder.yudao.module.report.service.goview.flow;

import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.flow.GoViewFlowDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 流程编排 Service 接口
 *
 * 提供流程编排的 CRUD 操作
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewFlowService {

    /**
     * 创建流程编排
     *
     * @param reqVO 流程信息
     * @return 新创建的流程编号
     */
    Long createFlow(@Valid GoViewFlowSaveReqVO reqVO);

    /**
     * 更新流程编排
     *
     * @param reqVO 流程更新信息（必须包含 id）
     */
    void updateFlow(@Valid GoViewFlowSaveReqVO reqVO);

    /**
     * 删除流程编排（逻辑删除）
     *
     * @param id 流程编号
     */
    void deleteFlow(Long id);

    /**
     * 获得单个流程详情
     *
     * @param id 流程编号
     * @return 流程 DO，不存在时抛 GO_VIEW_FLOW_NOT_EXISTS 异常
     */
    GoViewFlowDO getFlow(Long id);

    /**
     * 获得所有流程列表
     *
     * @return 流程 DO 列表
     */
    List<GoViewFlowDO> getFlowList(Long workspaceId);
}
