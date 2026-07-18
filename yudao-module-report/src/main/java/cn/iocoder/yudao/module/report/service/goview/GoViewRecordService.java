package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.record.GoViewRecordSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewRecordDO;

import java.util.List;

public interface GoViewRecordService {

    Long createRecord(GoViewRecordSaveReqVO reqVO);

    void updateRecord(GoViewRecordSaveReqVO reqVO);

    void deleteRecord(Long id);

    GoViewRecordDO getRecord(Long id);

    List<GoViewRecordDO> getRecordList();
}
