package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.lifecycle.vo.HrmEmployeeLifecycleVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeCertificateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeCertificateMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CERTIFICATE_NOT_EXISTS;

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

    // TODO @AI：新增，修改换成 2 个接口
    @Override
    public Long saveCertificate(HrmEmployeeLifecycleVO.CertificateSaveReqVO reqVO) {
        // 1. 校验员工和证书
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        if (reqVO.getId() != null) {
            validateCertificateExists(reqVO.getId());
        }

        // 2. 新增或更新证书
        HrmEmployeeCertificateDO certificate = BeanUtils.toBean(reqVO, HrmEmployeeCertificateDO.class);
        if (certificate.getId() == null) {
            certificateMapper.insert(certificate);
        } else {
            certificateMapper.updateById(certificate);
        }
        return certificate.getId();
    }

    // TODO @AI：缺少注释；
    @Override
    public void deleteCertificate(Long id) {
        validateCertificateExists(id);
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

}
