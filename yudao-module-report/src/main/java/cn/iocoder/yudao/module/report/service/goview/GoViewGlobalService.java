package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.global.GoViewGlobalSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewGlobalDO;

import java.util.List;

public interface GoViewGlobalService {

    Long createGlobal(GoViewGlobalSaveReqVO reqVO);

    void updateGlobal(GoViewGlobalSaveReqVO reqVO);

    void deleteGlobal(Long id);

    GoViewGlobalDO getGlobal(Long id);

    List<GoViewGlobalDO> getGlobalList();
}
