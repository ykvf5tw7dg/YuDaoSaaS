package cn.iocoder.yudao.module.fire.service.companycontact;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import cn.iocoder.yudao.module.fire.controller.admin.companycontact.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.companycontact.CompanyContactDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO;
import cn.iocoder.yudao.module.fire.dal.mysql.companycontact.CompanyContactMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.device.DeviceMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.devicecontact.DeviceContactMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 企业联系人 Service 实现类
 *
 * @author eli
 */
@Service
@Validated
public class CompanyContactServiceImpl implements CompanyContactService {

    @Resource
    private CompanyContactMapper companyContactMapper;

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private DeviceContactMapper deviceContactMapper;

    @Override
    public Long createCompanyContact(CompanyContactSaveReqVO createReqVO) {
        // 根据设备编号查询企业编号
        Long enterpriseId = queryEnterpriseIdByDeviceId(createReqVO.getDeviceId());
        // 校验同企业电话号码唯一
        CompanyContactDO existing = companyContactMapper.selectByEnterpriseIdAndPhone(enterpriseId, createReqVO.getPhone());
        if (existing != null) {
            throw exception(COMPANY_CONTACT_DUPLICATE);
        }
        // 插入企业联系人
        CompanyContactDO companyContact = CompanyContactDO.builder()
                .enterpriseId(enterpriseId)
                .name(createReqVO.getName())
                .phone(createReqVO.getPhone())
                .smsNotify(createReqVO.getSmsNotify() != null ? createReqVO.getSmsNotify() : Boolean.TRUE)
                .phoneNotify(createReqVO.getPhoneNotify() != null ? createReqVO.getPhoneNotify() : Boolean.TRUE)
                .build();
        companyContactMapper.insert(companyContact);
        return companyContact.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCompanyContact(CompanyContactSaveReqVO updateReqVO) {
        // 校验存在
        CompanyContactDO existing = validateCompanyContactExists(updateReqVO.getId());
        // 若电话变化，校验同企业其他联系人电话不撞号
        if (!existing.getPhone().equals(updateReqVO.getPhone())) {
            CompanyContactDO duplicate = companyContactMapper.selectByEnterpriseIdAndPhone(
                    existing.getEnterpriseId(), updateReqVO.getPhone());
            if (duplicate != null && !duplicate.getId().equals(updateReqVO.getId())) {
                throw exception(COMPANY_CONTACT_DUPLICATE);
            }
        }
        // 更新企业联系人（姓名/电话/企业级开关）
        CompanyContactDO updateObj = CompanyContactDO.builder()
                .id(updateReqVO.getId())
                .name(updateReqVO.getName())
                .phone(updateReqVO.getPhone())
                .smsNotify(updateReqVO.getSmsNotify())
                .phoneNotify(updateReqVO.getPhoneNotify())
                .build();
        companyContactMapper.updateById(updateObj);
        // 同步刷新所有引用该企业联系人的 fire_device_contact 记录的 name/phone 快照
        deviceContactMapper.updateSnapshotByCompanyContactId(updateReqVO.getId(),
                updateReqVO.getName(), updateReqVO.getPhone());
    }

    @Override
    public void deleteCompanyContact(Long id) {
        // 校验存在
        validateCompanyContactExists(id);
        // 校验无设备引用
        Long refCount = deviceContactMapper.selectCountByCompanyContactId(id);
        if (refCount != null && refCount > 0) {
            throw exception(COMPANY_CONTACT_IN_USE); // 已被设备引用，不可删除
        }
        // 删除
        companyContactMapper.deleteById(id);
    }

    @Override
    public CompanyContactDO getCompanyContact(Long id) {
        return companyContactMapper.selectById(id);
    }

    @Override
    public List<CompanyContactDO> getCompanyContactListByDeviceId(Long deviceId) {
        Long enterpriseId = queryEnterpriseIdByDeviceId(deviceId);
        return companyContactMapper.selectListByEnterpriseId(enterpriseId);
    }

    /**
     * 校验企业联系人是否存在
     */
    private CompanyContactDO validateCompanyContactExists(Long id) {
        CompanyContactDO companyContact = companyContactMapper.selectById(id);
        if (companyContact == null) {
            throw exception(COMPANY_CONTACT_NOT_EXISTS);
        }
        return companyContact;
    }

    /**
     * 根据设备编号查询企业编号
     */
    private Long queryEnterpriseIdByDeviceId(Long deviceId) {
        DeviceDO device = deviceMapper.selectById(deviceId);
        if (device == null || device.getEnterpriseId() == null) {
            throw exception(DEVICE_NOT_EXISTS);
        }
        return device.getEnterpriseId();
    }

}
