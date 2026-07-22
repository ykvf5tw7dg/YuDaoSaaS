package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.quitinfo.HrmEmployeeQuitInfoSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeQuitInfoDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeQuitInfoMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
        Long quitInfoId = saveQuitInfoRecord(quitInfo);

        // 3.1 默认更新为待离职状态
        // TODO DONE @AI：一次性日期判断使用 plannedForFuture 语义变量，不额外抽取 afterToday 方法。
        LocalDate today = LocalDate.now();
        boolean plannedForFuture = reqVO.getPlanQuitTime().toLocalDate().isAfter(today);
        Integer entryStatus = HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus();
        Integer companyAge = null;
        // 3.2 已到离职日期时覆盖为已离职状态并结算司龄
        // TODO DONE @AI：先设置默认待离职状态，仅在离职已生效时覆盖状态并计算司龄。
        if (!plannedForFuture) {
            entryStatus = HrmEmployeeEntryStatusEnum.LEFT.getStatus();
            // TODO DONE @AI：司龄计算复用 HrmEmployeeUtils，避免把 HRM 业务语义放入通用 DateUtils。
            companyAge = HrmEmployeeUtils.calculateCompanyAge(employee.getCompanyAgeStartDate(),
                    reqVO.getPlanQuitTime().toLocalDate());
        }
        employeeService.updateEmployeeQuitStatus(
                reqVO.getEmployeeId(), entryStatus, reqVO.getPlanQuitTime(), companyAge);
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
        // TODO DONE @AI：离职 Service 通过 Employee Service 更新员工主档，不直接依赖 Employee Mapper。
        employeeService.cancelEmployeeQuit(employeeId);
    }

    @Override
    public Long saveQuitInfo(HrmEmployeeQuitInfoDO quitInfo) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(quitInfo.getEmployeeId());

        // 2. 新增或更新离职信息
        return saveQuitInfoRecord(quitInfo);
    }

    private Long saveQuitInfoRecord(HrmEmployeeQuitInfoDO quitInfo) {
        // TODO DONE @AI：查询已有记录并回填编号后，统一使用 insertOrUpdate 保存。
        HrmEmployeeQuitInfoDO dbQuitInfo = quitInfoMapper.selectByEmployeeId(quitInfo.getEmployeeId());
        if (dbQuitInfo != null) {
            quitInfo.setId(dbQuitInfo.getId());
        }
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
