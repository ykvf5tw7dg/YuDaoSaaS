package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.contract.HrmEmployeeContractSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeContractDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeContractMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeContractTypeEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.List;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CONTRACT_DATA_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CONTRACT_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;

/**
 * HRM 员工合同 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeContractServiceImpl implements HrmEmployeeContractService {

    @Resource
    private HrmEmployeeContractMapper contractMapper;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    public Long createContract(HrmEmployeeContractSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        validateContract(reqVO);

        // 2. 创建合同
        HrmEmployeeContractDO contract = BeanUtils.toBean(reqVO, HrmEmployeeContractDO.class);
        contractMapper.insert(contract);
        return contract.getId();
    }

    @Override
    public void updateContract(HrmEmployeeContractSaveReqVO reqVO) {
        // 1. 校验员工和合同
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeContractDO contract = validateContractExists(reqVO.getId());
        // TODO @AI：设置为空，避免被更新；
        if (notEqual(contract.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "合同");
        }
        validateContract(reqVO);

        // 2. 更新合同
        contractMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeContractDO.class));
        if (reqVO.getTerm() == null) {
            contractMapper.updateTermById(reqVO.getId(), null);
        }
    }

    @Override
    public void deleteContract(Long id) {
        // 1. 校验员工合同存在
        validateContractExists(id);

        // 2. 删除员工合同
        contractMapper.deleteById(id);
    }

    @Override
    public HrmEmployeeContractDO validateContractExists(Long id) {
        HrmEmployeeContractDO contract = contractMapper.selectById(id);
        if (contract == null) {
            throw exception(EMPLOYEE_CONTRACT_NOT_EXISTS);
        }
        return contract;
    }

    @Override
    public List<HrmEmployeeContractDO> getContractListByEmployeeId(Long employeeId) {
        return contractMapper.selectListByEmployeeId(employeeId);
    }

    @Override
    public Long getExpireEmployeeCountInMonth(LocalDate monthStartDate, LocalDate nextMonthStartDate) {
        return contractMapper.selectCountByEndTimeBetween(
                monthStartDate.atStartOfDay(), nextMonthStartDate.atStartOfDay());
    }

    // TODO @AI：validator 就行了呀
    private void validateContract(HrmEmployeeContractSaveReqVO reqVO) {
        // 1. 校验合同起止时间
        if (reqVO.getEndTime().isBefore(reqVO.getStartTime())) {
            throw exception(EMPLOYEE_CONTRACT_DATA_INVALID, "结束时间不能早于开始时间");
        }
        // 2. 无固定期限劳动合同不保存期限，其他合同期限必填
        if (HrmEmployeeContractTypeEnum.NON_FIXED_TERM_LABOR_CONTRACT.getType().equals(reqVO.getType())) {
            reqVO.setTerm(null);
        } else if (reqVO.getTerm() == null) {
            throw exception(EMPLOYEE_CONTRACT_DATA_INVALID, "合同期限不能为空");
        }
    }

}
