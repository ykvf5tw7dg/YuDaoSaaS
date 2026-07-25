package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.educationexperience.HrmEmployeeEducationExperienceSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeEducationExperienceDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeEducationExperienceMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_EDUCATION_EXPERIENCE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_TIME_RANGE_INVALID;

/**
 * HRM 员工教育经历 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeEducationExperienceServiceImpl implements HrmEmployeeEducationExperienceService {

    @Resource
    private HrmEmployeeEducationExperienceMapper educationExperienceMapper;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    public Long createEducationExperience(HrmEmployeeEducationExperienceSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        validateEducationExperienceTime(reqVO);

        // 2. 创建教育经历
        HrmEmployeeEducationExperienceDO educationExperience = BeanUtils.toBean(
                reqVO, HrmEmployeeEducationExperienceDO.class);
        educationExperienceMapper.insert(educationExperience);
        return educationExperience.getId();
    }

    @Override
    public void updateEducationExperience(HrmEmployeeEducationExperienceSaveReqVO reqVO) {
        // 1. 校验员工和教育经历
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeEducationExperienceDO educationExperience = validateEducationExperienceExists(reqVO.getId());
        // TODO @AI：设置为 null，避免被更新；
        if (notEqual(educationExperience.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "教育经历");
        }
        validateEducationExperienceTime(reqVO);

        // 2. 更新教育经历
        educationExperienceMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeEducationExperienceDO.class));
    }

    @Override
    public void deleteEducationExperience(Long id) {
        // 1. 校验员工教育经历存在
        validateEducationExperienceExists(id);

        // 2. 删除员工教育经历
        educationExperienceMapper.deleteById(id);
    }

    @Override
    public HrmEmployeeEducationExperienceDO validateEducationExperienceExists(Long id) {
        HrmEmployeeEducationExperienceDO educationExperience = educationExperienceMapper.selectById(id);
        if (educationExperience == null) {
            throw exception(EMPLOYEE_EDUCATION_EXPERIENCE_NOT_EXISTS);
        }
        return educationExperience;
    }

    @Override
    public List<HrmEmployeeEducationExperienceDO> getEducationExperienceListByEmployeeId(Long employeeId) {
        return educationExperienceMapper.selectListByEmployeeId(employeeId);
    }

    // TODO @AI：validator 就行了呀
    private void validateEducationExperienceTime(HrmEmployeeEducationExperienceSaveReqVO reqVO) {
        if (reqVO.getAdmissionTime() != null && reqVO.getGraduationTime() != null
                && reqVO.getGraduationTime().isBefore(reqVO.getAdmissionTime())) {
            throw exception(EMPLOYEE_TIME_RANGE_INVALID, "教育经历");
        }
    }

}
