package cn.iocoder.yudao.module.report.service.goview.component;

import cn.iocoder.yudao.module.report.controller.admin.goview.component.vo.GoViewComponentSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.component.GoViewComponentDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 自定义组件 Service 接口
 *
 * 提供自定义组件的 CRUD 操作
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewComponentService {

    /**
     * 创建自定义组件
     *
     * @param reqVO 组件信息
     * @return 新创建的组件编号
     */
    Long createComponent(@Valid GoViewComponentSaveReqVO reqVO);

    /**
     * 更新自定义组件
     *
     * @param reqVO 组件更新信息（必须包含 id）
     */
    void updateComponent(@Valid GoViewComponentSaveReqVO reqVO);

    /**
     * 删除自定义组件（逻辑删除）
     *
     * @param id 组件编号
     */
    void deleteComponent(Long id);

    /**
     * 获得单个组件详情
     *
     * @param id 组件编号
     * @return 组件 DO，不存在时抛 GO_VIEW_COMPONENT_NOT_EXISTS 异常
     */
    GoViewComponentDO getComponent(Long id);

    /**
     * 获得组件列表
     *
     * @param workspaceId 工作空间编号，为空时返回全部
     * @return 组件 DO 列表
     */
    List<GoViewComponentDO> getComponentList(Long workspaceId);
}
