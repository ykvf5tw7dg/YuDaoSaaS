package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.workexperience.HrmEmployeeWorkExperienceSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeWorkExperienceDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeWorkExperienceMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_TIME_RANGE_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_WORK_EXPERIENCE_NOT_EXISTS;

/**
 * HRM 员工工作经历 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeWorkExperienceServiceImpl implements HrmEmployeeWorkExperienceService {

    @Resource
    private HrmEmployeeWorkExperienceMapper workExperienceMapper;

    @Resource
    private HrmEmployeeService employeeService;

    @Override
    public Long createWorkExperience(HrmEmployeeWorkExperienceSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        validateWorkExperienceTime(reqVO);

        // 2. 创建工作经历
        HrmEmployeeWorkExperienceDO workExperience = BeanUtils.toBean(reqVO, HrmEmployeeWorkExperienceDO.class);
        workExperienceMapper.insert(workExperience);
        return workExperience.getId();
    }

    @Override
    public void updateWorkExperience(HrmEmployeeWorkExperienceSaveReqVO reqVO) {
        // 1. 校验员工和工作经历
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeWorkExperienceDO workExperience = validateWorkExperienceExists(reqVO.getId());
        // TODO @AI：设置为 null，避免被更新；
        if (notEqual(workExperience.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "工作经历");
        }
        validateWorkExperienceTime(reqVO);

        // 2. 更新工作经历
        workExperienceMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeWorkExperienceDO.class));
    }

    @Override
    public void deleteWorkExperience(Long id) {
        // 1. 校验员工工作经历存在
        validateWorkExperienceExists(id);

        // 2. 删除员工工作经历
        workExperienceMapper.deleteById(id);
    }

    @Override
    public HrmEmployeeWorkExperienceDO validateWorkExperienceExists(Long id) {
        HrmEmployeeWorkExperienceDO workExperience = workExperienceMapper.selectById(id);
        if (workExperience == null) {
            throw exception(EMPLOYEE_WORK_EXPERIENCE_NOT_EXISTS);
        }
        return workExperience;
    }

    @Override
    public List<HrmEmployeeWorkExperienceDO> getWorkExperienceListByEmployeeId(Long employeeId) {
        return workExperienceMapper.selectListByEmployeeId(employeeId);
    }

    // TODO @AI：validator
    private void validateWorkExperienceTime(HrmEmployeeWorkExperienceSaveReqVO reqVO) {
        if (reqVO.getStartTime() != null && reqVO.getEndTime() != null
                && reqVO.getEndTime().isBefore(reqVO.getStartTime())) {
            throw exception(EMPLOYEE_TIME_RANGE_INVALID, "工作经历");
        }
    }

}
