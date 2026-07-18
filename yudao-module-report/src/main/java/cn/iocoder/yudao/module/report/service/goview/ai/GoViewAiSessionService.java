package cn.iocoder.yudao.module.report.service.goview.ai;

import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiGenerateScreenReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiGenerateComponentReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiDatasourceReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewAiSessionDO;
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

    /** AI 生成单个组件的可应用配置 JSON。 */
    String generateComponent(GoViewAiGenerateComponentReqVO reqVO);

    /** 为数据库表字段生成描述，或基于数据库结构回答分析问题。 */
    String processDatasource(GoViewAiDatasourceReqVO reqVO);
}
