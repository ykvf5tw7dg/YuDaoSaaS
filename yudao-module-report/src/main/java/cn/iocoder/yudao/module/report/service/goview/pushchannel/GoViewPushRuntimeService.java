package cn.iocoder.yudao.module.report.service.goview.pushchannel;

import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushSendReqVO;

public interface GoViewPushRuntimeService {
    void send(GoViewPushSendReqVO reqVO);
}
