package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.aiprompt.GoViewAiPromptSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewAiPromptDO;

import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView AI提示词模板 Service 接口
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewAiPromptService {

    /**
     * 创建AI提示词
     *
     * @param reqVO AI提示词信息
     * @return 新创建的AI提示词编号
     */
    Long createAiPrompt(@Valid GoViewAiPromptSaveReqVO reqVO);

    /**
     * 更新AI提示词
     *
     * @param reqVO AI提示词更新信息（必须包含 id）
     */
    void updateAiPrompt(@Valid GoViewAiPromptSaveReqVO reqVO);

    /**
     * 删除AI提示词（逻辑删除）
     *
     * @param id AI提示词编号
     */
    void deleteAiPrompt(Long id);

    /**
     * 获得单个AI提示词详情
     *
     * @param id AI提示词编号
     * @return AI提示词 DO，不存在时抛 GO_VIEW_AI_PROMPT_NOT_EXISTS 异常
     */
    GoViewAiPromptDO getAiPrompt(Long id);

    /**
     * 获得所有AI提示词列表
     *
     * @return AI提示词 DO 列表
     */
    List<GoViewAiPromptDO> getAiPromptList();
}
