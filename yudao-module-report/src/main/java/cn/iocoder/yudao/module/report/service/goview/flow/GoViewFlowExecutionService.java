package cn.iocoder.yudao.module.report.service.goview.flow;

import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowExecuteReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowExecutionRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowNodeLogRespVO;

import java.util.List;

public interface GoViewFlowExecutionService {
    GoViewFlowExecutionRespVO execute(GoViewFlowExecuteReqVO reqVO);
    List<GoViewFlowExecutionRespVO> getExecutionList(Long flowId);
    List<GoViewFlowNodeLogRespVO> getNodeLogList(Long executionId);
}
