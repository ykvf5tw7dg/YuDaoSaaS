package cn.iocoder.yudao.module.report.service.goview.flow;

import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.flow.GoViewFlowConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.flow.GoViewFlowDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.flow.GoViewFlowMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FLOW_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 流程编排 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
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
    public List<GoViewFlowDO> getFlowList(Long workspaceId) {
        return goViewFlowMapper.selectList(new LambdaQueryWrapper<GoViewFlowDO>()
                .eq(workspaceId != null, GoViewFlowDO::getWorkspaceId, workspaceId)
                .orderByDesc(GoViewFlowDO::getUpdateTime));
    }

    private void validateFlowExists(Long id) {
        if (goViewFlowMapper.selectById(id) == null) {
            throw exception(GO_VIEW_FLOW_NOT_EXISTS);
        }
    }
}
