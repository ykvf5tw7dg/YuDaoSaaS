package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.flow.GoViewFlowSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewFlowConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFlowDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFlowMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FLOW_NOT_EXISTS;

/**
 * GoView 流程编排 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoViewFlowServiceImpl implements GoViewFlowService {

    @Resource
    private GoViewFlowMapper goViewFlowMapper;

    @Override
    public Long createFlow(GoViewFlowSaveReqVO reqVO) {
        GoViewFlowDO flow = GoViewFlowConvert.INSTANCE.convert(reqVO);
        goViewFlowMapper.insert(flow);
        return flow.getId();
    }

    @Override
    public void updateFlow(GoViewFlowSaveReqVO reqVO) {
        validateFlowExists(reqVO.getId());
        GoViewFlowDO updateObj = GoViewFlowConvert.INSTANCE.convert(reqVO);
        goViewFlowMapper.updateById(updateObj);
    }

    @Override
    public void deleteFlow(Long id) {
        validateFlowExists(id);
        goViewFlowMapper.deleteById(id);
    }

    @Override
    public GoViewFlowDO getFlow(Long id) {
        return goViewFlowMapper.selectById(id);
    }

    @Override
    public List<GoViewFlowDO> getFlowList() {
        return goViewFlowMapper.selectList();
    }

    private void validateFlowExists(Long id) {
        if (goViewFlowMapper.selectById(id) == null) {
            throw exception(GO_VIEW_FLOW_NOT_EXISTS);
        }
    }
}
