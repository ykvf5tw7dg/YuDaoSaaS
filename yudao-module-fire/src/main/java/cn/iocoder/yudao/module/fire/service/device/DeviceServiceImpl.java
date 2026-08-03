package cn.iocoder.yudao.module.fire.service.device;

import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.*;
import cn.iocoder.yudao.module.fire.config.FireDeviceProperties;
import cn.iocoder.yudao.module.fire.controller.admin.device.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.fire.dal.mysql.device.DeviceMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 消防设备 Service 实现类
 *
 * @author eli
 */
@Service
@Validated
public class DeviceServiceImpl implements DeviceService {

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private FireDeviceProperties fireDeviceProperties;

    @Override
    public Long createDevice(DeviceSaveReqVO createReqVO) {
        // 校验默认产品配置
        validateDefaultProductConfigured();
        // 转换 VO → DO
        DeviceDO device = BeanUtils.toBean(createReqVO, DeviceDO.class);
        // 处理 latitude/longitude String → BigDecimal
        device.setLatitude(parseBigDecimal(createReqVO.getLatitude()));
        device.setLongitude(parseBigDecimal(createReqVO.getLongitude()));
        // 自动填充 IoT 必填字段
        device.setProductId(fireDeviceProperties.getDefaultProductId());
        device.setProductKey(fireDeviceProperties.getDefaultProductKey());
        device.setIotDeviceType(0); // 直连设备
        device.setState(0); // 未激活
        device.setDeviceSecret(UUID.randomUUID().toString().replace("-", ""));
        // 自动填充设备分组（可选）
        if (fireDeviceProperties.getDefaultDeviceGroupId() != null) {
            device.setGroupIds(Set.of(fireDeviceProperties.getDefaultDeviceGroupId()));
        }
        // 插入
        deviceMapper.insert(device);
        return device.getId();
    }

    @Override
    public void updateDevice(DeviceSaveReqVO updateReqVO) {
        // 校验存在
        validateDeviceExists(updateReqVO.getId());
        // 转换 VO → DO
        DeviceDO updateObj = BeanUtils.toBean(updateReqVO, DeviceDO.class);
        // 禁止修改 deviceName（IoT 设备名称在产品内唯一）
        updateObj.setDeviceName(null);
        // 处理 latitude/longitude String → BigDecimal
        updateObj.setLatitude(parseBigDecimal(updateReqVO.getLatitude()));
        updateObj.setLongitude(parseBigDecimal(updateReqVO.getLongitude()));
        // 更新
        deviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteDevice(Long id) {
        validateDeviceExists(id);
        deviceMapper.deleteById(id);
    }

    @Override
    public void deleteDeviceListByIds(List<Long> ids) {
        deviceMapper.deleteByIds(ids);
    }

    private void validateDeviceExists(Long id) {
        DeviceDO device = deviceMapper.selectById(id);
        if (device == null || !fireDeviceProperties.getDefaultProductKey().equals(device.getProductKey())) {
            throw exception(DEVICE_NOT_EXISTS);
        }
    }

    private void validateDefaultProductConfigured() {
        if (fireDeviceProperties.getDefaultProductId() == null
                || fireDeviceProperties.getDefaultProductId() <= 0
                || StrUtil.isBlank(fireDeviceProperties.getDefaultProductKey())) {
            throw exception(FIRE_DEFAULT_PRODUCT_NOT_CONFIGURED);
        }
    }

    private BigDecimal parseBigDecimal(String value) {
        if (StrUtil.isBlank(value)) {
            return null;
        }
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public DeviceDO getDevice(Long id) {
        DeviceDO device = deviceMapper.selectById(id);
        // 只返回消防产品的设备
        if (device != null && !fireDeviceProperties.getDefaultProductKey().equals(device.getProductKey())) {
            return null;
        }
        return device;
    }

    @Override
    public PageResult<DeviceDO> getDevicePage(DevicePageReqVO pageReqVO) {
        return deviceMapper.selectPage(pageReqVO, fireDeviceProperties.getDefaultProductKey());
    }

    @Override
    public DeviceStatisticsRespVO getDeviceStatistics(String enterpriseName) {
        return deviceMapper.selectStatistics(fireDeviceProperties.getDefaultProductKey(), enterpriseName);
    }

    @Override
    public List<DeviceDO> getDeviceListByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        return deviceMapper.selectBatchIds(ids);
    }

}