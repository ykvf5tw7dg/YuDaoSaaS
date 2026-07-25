package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.certificate.HrmEmployeeCertificateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeCertificateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeCertificateMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CERTIFICATE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_TIME_RANGE_INVALID;

/**
 * HRM 员工证书 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeCertificateServiceImpl implements HrmEmployeeCertificateService {

    @Resource
    private HrmEmployeeCertificateMapper certificateMapper;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    public Long createCertificate(HrmEmployeeCertificateSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        validateCertificateTime(reqVO);

        // 2. 创建证书
        HrmEmployeeCertificateDO certificate = BeanUtils.toBean(reqVO, HrmEmployeeCertificateDO.class);
        certificateMapper.insert(certificate);
        return certificate.getId();
    }

    @Override
    public void updateCertificate(HrmEmployeeCertificateSaveReqVO reqVO) {
        // 1. 校验员工和证书
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeCertificateDO certificate = validateCertificateExists(reqVO.getId());
        if (notEqual(certificate.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "证书");
        }
        validateCertificateTime(reqVO);

        // 2. 更新证书
        certificateMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeCertificateDO.class));
    }

    @Override
    public void deleteCertificate(Long id) {
        // 1. 校验员工证书存在
        validateCertificateExists(id);

        // 2. 删除员工证书
        certificateMapper.deleteById(id);
    }

    @Override
    public HrmEmployeeCertificateDO validateCertificateExists(Long id) {
        HrmEmployeeCertificateDO certificate = certificateMapper.selectById(id);
        if (certificate == null) {
            throw exception(EMPLOYEE_CERTIFICATE_NOT_EXISTS);
        }
        return certificate;
    }

    @Override
    public List<HrmEmployeeCertificateDO> getCertificateListByEmployeeId(Long employeeId) {
        return certificateMapper.selectListByEmployeeId(employeeId);
    }

    // TODO @AI：validator 就行了呀
    private void validateCertificateTime(HrmEmployeeCertificateSaveReqVO reqVO) {
        if (reqVO.getStartTime() != null && reqVO.getEndTime() != null
                && reqVO.getEndTime().isBefore(reqVO.getStartTime())) {
            throw exception(EMPLOYEE_TIME_RANGE_INVALID, "证书有效期");
        }
    }

}
