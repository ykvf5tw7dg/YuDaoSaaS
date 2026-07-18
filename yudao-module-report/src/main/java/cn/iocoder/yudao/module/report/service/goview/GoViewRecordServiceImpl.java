package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.record.GoViewRecordSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewRecordConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewRecordDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewRecordMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_RECORD_NOT_EXISTS;

@Service
@Validated
public class GoViewRecordServiceImpl implements GoViewRecordService {

    @Resource
    private GoViewRecordMapper recordMapper;

    @Override
    public Long createRecord(GoViewRecordSaveReqVO reqVO) {
        GoViewRecordDO record = GoViewRecordConvert.INSTANCE.convert(reqVO);
        recordMapper.insert(record);
        return record.getId();
    }

    @Override
    public void updateRecord(GoViewRecordSaveReqVO reqVO) {
        validateRecordExists(reqVO.getId());
        GoViewRecordDO updateObj = GoViewRecordConvert.INSTANCE.convert(reqVO);
        recordMapper.updateById(updateObj);
    }

    @Override
    public void deleteRecord(Long id) {
        validateRecordExists(id);
        recordMapper.deleteById(id);
    }

    @Override
    public GoViewRecordDO getRecord(Long id) {
        return recordMapper.selectById(id);
    }

    @Override
    public List<GoViewRecordDO> getRecordList() {
        return recordMapper.selectList();
    }

    private void validateRecordExists(Long id) {
        if (recordMapper.selectById(id) == null) {
            throw exception(GO_VIEW_RECORD_NOT_EXISTS);
        }
    }
}
