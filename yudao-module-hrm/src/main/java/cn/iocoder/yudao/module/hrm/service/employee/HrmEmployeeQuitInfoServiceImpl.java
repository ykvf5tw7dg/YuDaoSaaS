package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeQuitInfoDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeQuitInfoMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_QUIT_INFO_NOT_EXISTS;

/**
 * HRM 员工离职信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeQuitInfoServiceImpl implements HrmEmployeeQuitInfoService {

    @Resource
    private HrmEmployeeQuitInfoMapper quitInfoMapper;

    // TODO DONE @AI：离职由 Employee Service 编排，本 Service 只负责离职信息持久化和查询。
    @Override
    public Long saveQuitInfo(HrmEmployeeQuitInfoDO quitInfo) {
        // TODO DONE @AI：查询已有记录并回填编号后，统一使用 insertOrUpdate 保存。
        HrmEmployeeQuitInfoDO dbQuitInfo = quitInfoMapper.selectByEmployeeId(quitInfo.getEmployeeId());
        quitInfo.setId(dbQuitInfo != null ? dbQuitInfo.getId() : null);
        quitInfoMapper.insertOrUpdate(quitInfo);
        return quitInfo.getId();
    }

    @Override
    public void deleteQuitInfoByEmployeeId(Long employeeId) {
        quitInfoMapper.deleteByEmployeeId(employeeId);
    }

    @Override
    public HrmEmployeeQuitInfoDO getQuitInfoByEmployeeId(Long employeeId) {
        return quitInfoMapper.selectByEmployeeId(employeeId);
    }

    @Override
    public HrmEmployeeQuitInfoDO validateQuitInfoByEmployeeId(Long employeeId) {
        HrmEmployeeQuitInfoDO quitInfo = getQuitInfoByEmployeeId(employeeId);
        if (quitInfo == null) {
            throw exception(EMPLOYEE_QUIT_INFO_NOT_EXISTS);
        }
        return quitInfo;
    }

    @Override
    public List<HrmEmployeeQuitInfoDO> getQuitInfoListByPlanQuitDate(LocalDate planQuitDate) {
        LocalDateTime beginTime = planQuitDate.atStartOfDay();
        return quitInfoMapper.selectListByPlanQuitTimeBetween(beginTime, beginTime.plusDays(1));
    }

}
