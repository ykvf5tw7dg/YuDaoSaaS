package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.ai.GoViewAiGenerateScreenReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewAiSessionDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewAiSessionMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;

/**
 * GoView AI 会话 Service 实现类
 */
@Service
@Validated
public class GoViewAiSessionServiceImpl implements GoViewAiSessionService {

    @Resource
    private GoViewAiSessionMapper goViewAiSessionMapper;

    @Override
    public GoViewAiSessionDO generateScreen(GoViewAiGenerateScreenReqVO reqVO) {
        GoViewAiSessionDO session = GoViewAiSessionDO.builder()
                .workspaceId(reqVO.getWorkspaceId())
                .prompt(reqVO.getPrompt())
                .title(reqVO.getPrompt())
                .status(0)
                .build();
        goViewAiSessionMapper.insert(session);
        return session;
    }
}
