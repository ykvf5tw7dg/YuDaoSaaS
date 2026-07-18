package cn.iocoder.yudao.module.report.service.goview.ai;

import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewLlmSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewLlmModelsReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewLlmDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 大模型配置 Service 接口
 *
 * 提供大模型配置的 CRUD 操作
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewLlmService {

    /**
     * 创建大模型配置
     *
     * @param reqVO 大模型配置信息
     * @return 新创建的配置编号
     */
    Long createLlm(@Valid GoViewLlmSaveReqVO reqVO);

    /**
     * 更新大模型配置
     *
     * @param reqVO 大模型配置更新信息（必须包含 id）
     */
    void updateLlm(@Valid GoViewLlmSaveReqVO reqVO);

    /**
     * 删除大模型配置（逻辑删除）
     *
     * @param id 配置编号
     */
    void deleteLlm(Long id);

    /**
     * 获得单个大模型配置详情
     *
     * @param id 配置编号
     * @return 大模型配置 DO，不存在时抛 GO_VIEW_LLM_NOT_EXISTS 异常
     */
    GoViewLlmDO getLlm(Long id);

    /**
     * 获得所有大模型配置列表
     *
     * @return 大模型配置 DO 列表
     */
    List<GoViewLlmDO> getLlmList();

    List<String> getRemoteModels(@Valid GoViewLlmModelsReqVO reqVO);

    void disableAi();
}
