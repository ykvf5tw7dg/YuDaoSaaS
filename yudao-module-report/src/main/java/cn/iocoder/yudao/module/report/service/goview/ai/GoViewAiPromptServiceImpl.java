package cn.iocoder.yudao.module.report.service.goview.ai;

import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiPromptSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.ai.GoViewAiPromptConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewAiPromptDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.ai.GoViewAiPromptMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_AI_PROMPT_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView AI提示词模板 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewAiPromptServiceImpl implements GoViewAiPromptService {

    @Resource
    private GoViewAiPromptMapper goViewAiPromptMapper;

    @Override
    public Long createAiPrompt(GoViewAiPromptSaveReqVO reqVO) {
        GoViewAiPromptDO aiPrompt = GoViewAiPromptConvert.INSTANCE.convert(reqVO);
        goViewAiPromptMapper.insert(aiPrompt);
        return aiPrompt.getId();
    }

    @Override
    public void updateAiPrompt(GoViewAiPromptSaveReqVO reqVO) {
        validateAiPromptExists(reqVO.getId());
        GoViewAiPromptDO updateObj = GoViewAiPromptConvert.INSTANCE.convert(reqVO);
        goViewAiPromptMapper.updateById(updateObj);
    }

    @Override
    public void deleteAiPrompt(Long id) {
        validateAiPromptExists(id);
        goViewAiPromptMapper.deleteById(id);
    }

    @Override
    public GoViewAiPromptDO getAiPrompt(Long id) {
        return goViewAiPromptMapper.selectById(id);
    }

    @Override
    public List<GoViewAiPromptDO> getAiPromptList() {
        return goViewAiPromptMapper.selectList();
    }

    private void validateAiPromptExists(Long id) {
        if (goViewAiPromptMapper.selectById(id) == null) {
            throw exception(GO_VIEW_AI_PROMPT_NOT_EXISTS);
        }
    }
}
