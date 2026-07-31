package cn.iocoder.yudao.module.fire.service.devicecontact;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.stream.Collectors;
import cn.iocoder.yudao.module.fire.controller.admin.devicecontact.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact.DeviceContactDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.companycontact.CompanyContactDO;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.fire.dal.mysql.devicecontact.DeviceContactMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.companycontact.CompanyContactMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 设备联系人 Service 实现类
 *
 * @author eli
 */
@Service
@Validated
@Slf4j
public class DeviceContactServiceImpl implements DeviceContactService {

    private static final int MAX_CONTACT_COUNT = 14;

    @Resource
    private DeviceContactMapper deviceContactMapper;

    @Resource
    private CompanyContactMapper companyContactMapper;

    @Override
    public Long createDeviceContact(DeviceContactSaveReqVO createReqVO) {
        // 校验上限
        Long count = deviceContactMapper.selectCountByDeviceId(createReqVO.getDeviceId());
        if (count >= MAX_CONTACT_COUNT) {
            throw exception(DEVICE_CONTACT_MAX_LIMIT);
        }
        // 校验同设备不重复关联同一企业联系人
        DeviceContactDO existRef = deviceContactMapper.selectByDeviceIdAndCompanyContactId(
                createReqVO.getDeviceId(), createReqVO.getCompanyContactId());
        if (existRef != null) {
            throw exception(DEVICE_CONTACT_DUPLICATE);
        }
        // 查企业联系人填快照
        CompanyContactDO companyContact = companyContactMapper.selectById(createReqVO.getCompanyContactId());
        if (companyContact == null) {
            throw exception(COMPANY_CONTACT_NOT_EXISTS);
        }
        // 插入
        DeviceContactDO deviceContact = DeviceContactDO.builder()
                .deviceId(createReqVO.getDeviceId())
                .companyContactId(createReqVO.getCompanyContactId())
                .name(companyContact.getName())
                .phone(companyContact.getPhone())
                .smsNotify(createReqVO.getSmsNotify() != null ? createReqVO.getSmsNotify() : Boolean.FALSE)
                .phoneNotify(createReqVO.getPhoneNotify() != null ? createReqVO.getPhoneNotify() : Boolean.FALSE)
                .build();
        deviceContactMapper.insert(deviceContact);
        return deviceContact.getId();
    }

    @Override
    public int batchCreateDeviceContact(Long deviceId, List<DeviceContactBatchReqVO> list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        int success = 0;
        for (DeviceContactBatchReqVO item : list) {
            try {
                // 构造内部 VO 复用 createDeviceContact 逻辑
                DeviceContactSaveReqVO inner = new DeviceContactSaveReqVO();
                inner.setDeviceId(deviceId);
                inner.setCompanyContactId(item.getCompanyContactId());
                inner.setSmsNotify(item.getSmsNotify());
                inner.setPhoneNotify(item.getPhoneNotify());
                createDeviceContact(inner);
                success++;
            } catch (Exception e) {
                log.warn("[batchCreateDeviceContact] 批量关联失败 deviceId={}, companyContactId={}", deviceId, item.getCompanyContactId(), e);
            }
        }
        return success;
    }

    @Override
    public void updateDeviceContact(DeviceContactSaveReqVO updateReqVO) {
        // 校验存在
        validateDeviceContactExists(updateReqVO.getId());
        // 仅更新设备级 smsNotify/phoneNotify（不修改 name/phone/companyContactId）
        DeviceContactDO updateObj = DeviceContactDO.builder()
                .id(updateReqVO.getId())
                .smsNotify(updateReqVO.getSmsNotify())
                .phoneNotify(updateReqVO.getPhoneNotify())
                .build();
        deviceContactMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceContact(Long id) {
        // 校验存在
        validateDeviceContactExists(id);
        // 物理删除（避免逻辑删除后唯一索引冲突导致无法重新关联）
        deviceContactMapper.deleteByIdPhysical(id);
    }

    private void validateDeviceContactExists(Long id) {
        if (deviceContactMapper.selectById(id) == null) {
            throw exception(DEVICE_CONTACT_NOT_EXISTS);
        }
    }

    @Override
    public DeviceContactDO getDeviceContact(Long id) {
        return deviceContactMapper.selectById(id);
    }

    @Override
    public List<DeviceContactDO> getDeviceContactListByDeviceId(Long deviceId) {
        return deviceContactMapper.selectListByDeviceId(deviceId);
    }

    @Override
    public List<DeviceContactRespVO> getDeviceContactRespListByDeviceId(Long deviceId) {
        List<DeviceContactDO> list = deviceContactMapper.selectListByDeviceId(deviceId);
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        // 批量查企业联系人，组装企业级开关
        List<Long> companyContactIds = list.stream()
                .map(DeviceContactDO::getCompanyContactId)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
        Map<Long, CompanyContactDO> companyContactMap = new HashMap<>();
        if (!companyContactIds.isEmpty()) {
            List<CompanyContactDO> companyContacts = companyContactMapper.selectByIds(companyContactIds);
            for (CompanyContactDO cc : companyContacts) {
                companyContactMap.put(cc.getId(), cc);
            }
        }
        // 组装 RespVO
        List<DeviceContactRespVO> result = new ArrayList<>(list.size());
        for (DeviceContactDO dc : list) {
            DeviceContactRespVO respVO = BeanUtils.toBean(dc, DeviceContactRespVO.class);
            CompanyContactDO cc = companyContactMap.get(dc.getCompanyContactId());
            if (cc != null) {
                respVO.setCompanySmsNotify(cc.getSmsNotify());
                respVO.setCompanyPhoneNotify(cc.getPhoneNotify());
                // 实时取企业联系人的最新姓名/电话（快照可能滞后）
                respVO.setName(cc.getName());
                respVO.setPhone(cc.getPhone());
            }
            result.add(respVO);
        }
        return result;
    }

}
