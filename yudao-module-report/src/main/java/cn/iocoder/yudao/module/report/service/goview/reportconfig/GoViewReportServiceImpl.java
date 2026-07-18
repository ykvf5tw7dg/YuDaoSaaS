package cn.iocoder.yudao.module.report.service.goview.reportconfig;

import cn.iocoder.yudao.module.report.controller.admin.goview.reportconfig.vo.GoViewReportSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.reportconfig.GoViewReportConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.reportconfig.GoViewReportDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.reportconfig.GoViewReportMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_REPORT_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 报表配置 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewReportServiceImpl implements GoViewReportService {

    @Resource
    private GoViewReportMapper goViewReportMapper;

    @Override
    public Long createReport(GoViewReportSaveReqVO reqVO) {
        GoViewReportDO report = GoViewReportConvert.INSTANCE.convert(reqVO);
        goViewReportMapper.insert(report);
        return report.getId();
    }

    @Override
    public void updateReport(GoViewReportSaveReqVO reqVO) {
        validateReportExists(reqVO.getId());
        GoViewReportDO updateObj = GoViewReportConvert.INSTANCE.convert(reqVO);
        goViewReportMapper.updateById(updateObj);
    }

    @Override
    public void deleteReport(Long id) {
        validateReportExists(id);
        goViewReportMapper.deleteById(id);
    }

    @Override
    public GoViewReportDO getReport(Long id) {
        return goViewReportMapper.selectById(id);
    }

    @Override
    public List<GoViewReportDO> getReportList() {
        return goViewReportMapper.selectList();
    }

    private void validateReportExists(Long id) {
        if (goViewReportMapper.selectById(id) == null) {
            throw exception(GO_VIEW_REPORT_NOT_EXISTS);
        }
    }
}
