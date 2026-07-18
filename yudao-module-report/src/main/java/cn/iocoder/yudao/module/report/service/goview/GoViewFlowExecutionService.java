package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.flow.GoViewFlowExecuteReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.flow.GoViewFlowExecutionRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.flow.GoViewFlowNodeLogRespVO;

import java.util.List;

public interface GoViewFlowExecutionService {
    GoViewFlowExecutionRespVO execute(GoViewFlowExecuteReqVO reqVO);
    List<GoViewFlowExecutionRespVO> getExecutionList(Long flowId);
    List<GoViewFlowNodeLogRespVO> getNodeLogList(Long executionId);
}
