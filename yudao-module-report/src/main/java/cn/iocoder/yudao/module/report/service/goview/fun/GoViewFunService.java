package cn.iocoder.yudao.module.report.service.goview.fun;

import cn.iocoder.yudao.module.report.controller.admin.goview.fun.vo.GoViewFunSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fun.GoViewFunDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 函数库 Service 接口
 *
 * 提供函数库的 CRUD 操作
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewFunService {

    /**
     * 创建函数
     *
     * @param reqVO 函数信息
     * @return 新创建的函数编号
     */
    Long createFun(@Valid GoViewFunSaveReqVO reqVO);

    /**
     * 更新函数
     *
     * @param reqVO 函数更新信息（必须包含 id）
     */
    void updateFun(@Valid GoViewFunSaveReqVO reqVO);

    /**
     * 删除函数（逻辑删除）
     *
     * @param id 函数编号
     */
    void deleteFun(Long id);

    /**
     * 获得单个函数详情
     *
     * @param id 函数编号
     * @return 函数 DO，不存在时抛 GO_VIEW_FUN_NOT_EXISTS 异常
     */
    GoViewFunDO getFun(Long id);

    /**
     * 获得所有函数列表
     *
     * @return 函数 DO 列表
     */
    List<GoViewFunDO> getFunList(Long workspaceId);
}
