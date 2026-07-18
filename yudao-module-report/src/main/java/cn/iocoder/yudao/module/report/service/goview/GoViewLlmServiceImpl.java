package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.llm.GoViewLlmSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewLlmConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewLlmDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewLlmMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_LLM_NOT_EXISTS;

/**
 * GoView 大模型配置 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoViewLlmServiceImpl implements GoViewLlmService {

    @Resource
    private GoViewLlmMapper goViewLlmMapper;

    @Override
    public Long createLlm(GoViewLlmSaveReqVO reqVO) {
        GoViewLlmDO llm = GoViewLlmConvert.INSTANCE.convert(reqVO);
        goViewLlmMapper.insert(llm);
        return llm.getId();
    }

    @Override
    public void updateLlm(GoViewLlmSaveReqVO reqVO) {
        validateLlmExists(reqVO.getId());
        GoViewLlmDO updateObj = GoViewLlmConvert.INSTANCE.convert(reqVO);
        goViewLlmMapper.updateById(updateObj);
    }

    @Override
    public void deleteLlm(Long id) {
        validateLlmExists(id);
        goViewLlmMapper.deleteById(id);
    }

    @Override
    public GoViewLlmDO getLlm(Long id) {
        return goViewLlmMapper.selectById(id);
    }

    @Override
    public List<GoViewLlmDO> getLlmList() {
        return goViewLlmMapper.selectList();
    }

    private void validateLlmExists(Long id) {
        if (goViewLlmMapper.selectById(id) == null) {
            throw exception(GO_VIEW_LLM_NOT_EXISTS);
        }
    }
}
