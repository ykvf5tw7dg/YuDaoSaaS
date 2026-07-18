package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.ai.GoViewAiGenerateScreenReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewAiSessionDO;

/**
 * GoView AI 会话 Service 接口
 */
public interface GoViewAiSessionService {

    /**
     * AI 生成大屏
     *
     * @param reqVO 生成请求参数
     * @return AI 会话记录
     */
    GoViewAiSessionDO generateScreen(GoViewAiGenerateScreenReqVO reqVO);
}
