package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.quitinfo.HrmEmployeeQuitInfoSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeQuitInfoDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeQuitInfoMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_QUIT_CANCEL_STATUS_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_QUIT_INFO_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_QUIT_STATUS_INVALID;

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
    @Resource
    private HrmEmployeeMapper employeeMapper;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long saveQuitInfo(HrmEmployeeQuitInfoSaveReqVO reqVO) {
        // 1. 校验员工状态
        HrmEmployeeDO employee = employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        if (!HrmEmployeeEntryStatusEnum.ACTIVE.getStatus().equals(employee.getEntryStatus())
                && !HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus().equals(employee.getEntryStatus())) {
            throw exception(EMPLOYEE_QUIT_STATUS_INVALID);
        }
        HrmEmployeeQuitInfoDO quitInfo = BeanUtils.toBean(reqVO, HrmEmployeeQuitInfoDO.class)
                .setOldEmployeeStatus(employee.getStatus());

        // 2. 保存离职信息
        Long quitInfoId = saveQuitInfo(quitInfo);

        // 3. 更新员工离职状态
        // TODO @AI：看看是不是抽一个 afterToday 方法。
        LocalDate today = LocalDate.now();
        boolean alreadyLeft = !reqVO.getPlanQuitTime().toLocalDate().isAfter(today);
        HrmEmployeeDO updateObj = new HrmEmployeeDO().setId(reqVO.getEmployeeId())
                .setEntryStatus(alreadyLeft ? HrmEmployeeEntryStatusEnum.LEFT.getStatus()
                        : HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus())
                .setLeaveDate(reqVO.getPlanQuitTime());
        // TODO @AI：是不是上面设置默认的 entrystatus；然后这里根据判断，在设置额外的 entrystatus；
        if (alreadyLeft) {
            updateObj.setCompanyAge(calculateCompanyAge(employee.getCompanyAgeStartDate(),
                    reqVO.getPlanQuitTime().toLocalDate()));
        }
        employeeMapper.updateById(updateObj);
        return quitInfoId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelQuitInfo(Long employeeId) {
        // 1. 校验员工和离职信息
        HrmEmployeeDO employee = employeeService.validateEmployeeExists(employeeId);
        if (!HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus().equals(employee.getEntryStatus())) {
            throw exception(EMPLOYEE_QUIT_CANCEL_STATUS_INVALID);
        }
        validateQuitInfoByEmployeeId(employeeId);

        // 2. 删除离职信息
        deleteQuitInfoByEmployeeId(employeeId);

        // 3. 恢复员工在职状态
        // TODO @AI：是不是通过 update；service 不要有 mapper；
        employeeMapper.update(null, new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, employeeId)
                .set(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.ACTIVE.getStatus())
                .set(HrmEmployeeDO::getLeaveDate, null));
    }

    @Override
    public Long saveQuitInfo(HrmEmployeeQuitInfoDO quitInfo) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(quitInfo.getEmployeeId());

        // 2. 新增或更新离职信息
        // TODO @AI：insertOrUpdate？方法简化下？
        HrmEmployeeQuitInfoDO dbQuitInfo = quitInfoMapper.selectByEmployeeId(quitInfo.getEmployeeId());
        if (dbQuitInfo == null) {
            quitInfoMapper.insert(quitInfo);
        } else {
            quitInfo.setId(dbQuitInfo.getId());
            quitInfoMapper.updateById(quitInfo);
        }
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

    // TODO @AI：这种要抽个工具方法么？在 DateuTILS 里？
    private Integer calculateCompanyAge(LocalDateTime companyAgeStartDate, LocalDate targetDate) {
        if (companyAgeStartDate == null || companyAgeStartDate.toLocalDate().isAfter(targetDate)) {
            return 0;
        }
        return Math.max(Period.between(companyAgeStartDate.toLocalDate(), targetDate).getYears(), 0);
    }

}
