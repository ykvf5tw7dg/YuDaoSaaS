package cn.iocoder.yudao.module.report.service.goview.global;

import cn.iocoder.yudao.module.report.controller.admin.goview.global.vo.GoViewGlobalSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.global.GoViewGlobalDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 全局变量 Service 接口
 *
 * 提供全局变量的 CRUD 操作，全局变量可在大屏项目中跨组件引用
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewGlobalService {

    /**
     * 创建全局变量
     *
     * @param reqVO 全局变量信息（含变量名、值、类型等）
     * @return 新创建的全局变量编号
     */
    Long createGlobal(@Valid GoViewGlobalSaveReqVO reqVO);

    /**
     * 更新全局变量
     *
     * @param reqVO 全局变量更新信息（必须包含 id）
     */
    void updateGlobal(@Valid GoViewGlobalSaveReqVO reqVO);

    /**
     * 删除全局变量（逻辑删除）
     *
     * @param id 全局变量编号
     */
    void deleteGlobal(Long id);

    /**
     * 获得单个全局变量详情
     *
     * @param id 全局变量编号
     * @return 全局变量 DO，不存在时抛 GO_VIEW_GLOBAL_NOT_EXISTS 异常
     */
    GoViewGlobalDO getGlobal(Long id);

    /**
     * 获得所有全局变量列表
     *
     * @return 全局变量 DO 列表
     */
    List<GoViewGlobalDO> getGlobalList(Long workspaceId);
}
