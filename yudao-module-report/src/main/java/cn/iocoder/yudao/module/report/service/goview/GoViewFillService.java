package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.fill.*;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFillDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFillDataDO;

import java.util.List;

public interface GoViewFillService {
    Long createFill(GoViewFillSaveReqVO reqVO);
    void updateFill(GoViewFillSaveReqVO reqVO);
    void deleteFill(Long id);
    GoViewFillDO getFill(Long id);
    PageResult<GoViewFillDO> getFillPage(GoViewFillPageReqVO reqVO);
    List<GoViewFillDO> getEnabledFillList(Long workspaceId);
    Long createFillData(GoViewFillDataSaveReqVO reqVO);
    void updateFillData(GoViewFillDataSaveReqVO reqVO);
    void deleteFillData(Long id);
    GoViewFillDataDO getFillData(Long id);
    PageResult<GoViewFillDataDO> getFillDataPage(GoViewFillDataPageReqVO reqVO);
}
