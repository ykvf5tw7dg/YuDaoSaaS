package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.pushchannel.GoViewPushSendReqVO;

public interface GoViewPushRuntimeService {
    void send(GoViewPushSendReqVO reqVO);
}
