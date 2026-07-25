package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.trainingexperience.HrmEmployeeTrainingExperienceSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeTrainingExperienceDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeTrainingExperienceMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_TIME_RANGE_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_TRAINING_EXPERIENCE_NOT_EXISTS;

/**
 * HRM 员工培训经历 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeTrainingExperienceServiceImpl implements HrmEmployeeTrainingExperienceService {

    @Resource
    private HrmEmployeeTrainingExperienceMapper trainingExperienceMapper;

    @Resource
    private HrmEmployeeService employeeService;

    @Override
    public Long createTrainingExperience(HrmEmployeeTrainingExperienceSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        validateTrainingExperienceTime(reqVO);

        // 2. 创建培训经历
        HrmEmployeeTrainingExperienceDO trainingExperience = BeanUtils.toBean(
                reqVO, HrmEmployeeTrainingExperienceDO.class);
        trainingExperienceMapper.insert(trainingExperience);
        return trainingExperience.getId();
    }

    @Override
    public void updateTrainingExperience(HrmEmployeeTrainingExperienceSaveReqVO reqVO) {
        // 1. 校验员工和培训经历
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeTrainingExperienceDO trainingExperience = validateTrainingExperienceExists(reqVO.getId());
        // TODO @AI：设置为 null，避免被更新；
        if (notEqual(trainingExperience.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "培训经历");
        }
        validateTrainingExperienceTime(reqVO);

        // 2. 更新培训经历
        trainingExperienceMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeTrainingExperienceDO.class));
    }

    @Override
    public void deleteTrainingExperience(Long id) {
        // 1. 校验员工培训经历存在
        validateTrainingExperienceExists(id);

        // 2. 删除员工培训经历
        trainingExperienceMapper.deleteById(id);
    }

    @Override
    public HrmEmployeeTrainingExperienceDO validateTrainingExperienceExists(Long id) {
        HrmEmployeeTrainingExperienceDO trainingExperience = trainingExperienceMapper.selectById(id);
        if (trainingExperience == null) {
            throw exception(EMPLOYEE_TRAINING_EXPERIENCE_NOT_EXISTS);
        }
        return trainingExperience;
    }

    @Override
    public List<HrmEmployeeTrainingExperienceDO> getTrainingExperienceListByEmployeeId(Long employeeId) {
        return trainingExperienceMapper.selectListByEmployeeId(employeeId);
    }

    // TODO @AI：validator
    private void validateTrainingExperienceTime(HrmEmployeeTrainingExperienceSaveReqVO reqVO) {
        if (reqVO.getStartTime() != null && reqVO.getEndTime() != null
                && reqVO.getEndTime().isBefore(reqVO.getStartTime())) {
            throw exception(EMPLOYEE_TIME_RANGE_INVALID, "培训经历");
        }
    }

}
