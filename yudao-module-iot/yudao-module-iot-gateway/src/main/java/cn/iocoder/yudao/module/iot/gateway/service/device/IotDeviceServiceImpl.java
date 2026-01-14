package cn.iocoder.yudao.module.iot.gateway.service.device;

import cn.hutool.core.lang.Assert;
import cn.iocoder.yudao.framework.common.core.KeyValue;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.iot.core.biz.IotDeviceCommonApi;
import cn.iocoder.yudao.module.iot.core.biz.dto.IotDeviceGetReqDTO;
import cn.iocoder.yudao.module.iot.core.biz.dto.IotDeviceRespDTO;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;

import static cn.iocoder.yudao.framework.common.util.cache.CacheUtils.buildAsyncReloadingCache;

/**
 * IoT 设备信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Slf4j
public class IotDeviceServiceImpl implements IotDeviceService {

    private static final Duration CACHE_EXPIRE = Duration.ofMinutes(1);

    /**
     * 通过 id 查询设备的缓存
     */
    private final LoadingCache<Long, IotDeviceRespDTO> deviceCaches = buildAsyncReloadingCache(
            CACHE_EXPIRE,
            new CacheLoader<>() {

                @Override
                public IotDeviceRespDTO load(Long id) {
                    CommonResult<IotDeviceRespDTO> result = deviceApi.getDevice(new IotDeviceGetReqDTO().setId(id));
                    IotDeviceRespDTO device = result.getCheckedData();
                    Assert.notNull(device, "设备({}) 不能为空", id);
                    // 相互缓存
                    deviceCaches2.put(new KeyValue<>(device.getProductKey(), device.getDeviceName()), device);
                    return device;
                }

            });

    /**
     * 通过 productKey + deviceName 查询设备的缓存
     */
    private final LoadingCache<KeyValue<String, String>, IotDeviceRespDTO> deviceCaches2 = buildAsyncReloadingCache(
            CACHE_EXPIRE,
            new CacheLoader<>() {

                @Override
                public IotDeviceRespDTO load(KeyValue<String, String> kv) {
                    CommonResult<IotDeviceRespDTO> result = deviceApi.getDevice(new IotDeviceGetReqDTO()
                            .setProductKey(kv.getKey()).setDeviceName(kv.getValue()));
                    IotDeviceRespDTO device = result.getCheckedData();
                    Assert.notNull(device, "设备({}/{}) 不能为空", kv.getKey(), kv.getValue());
                    // 相互缓存
                    deviceCaches.put(device.getId(), device);
                    return device;
                }
            });

    @Resource
    private IotDeviceCommonApi deviceApi;

    @Override
    public IotDeviceRespDTO getDeviceFromCache(String productKey, String deviceName) {
        return deviceCaches2.getUnchecked(new KeyValue<>(productKey, deviceName));
    }

    @Override
    public IotDeviceRespDTO getDeviceFromCache(Long id) {
        return deviceCaches.getUnchecked(id);
    }

    @Override
    public IotDeviceRespDTO getDeviceByPassword(String password) {
        try {
            // 1. 通过密码查询设备
            CommonResult<IotDeviceRespDTO> result = deviceApi.getDevice(
                    new IotDeviceGetReqDTO() .setDevicePassword(password));

            // 2. 检查查询结果
            if (result == null || !result.isSuccess()) {
                log.warn("[getDeviceByPassword][查询失败,密码: {}, 错误: {}]",
                        password, result != null ? result.getMsg() : "result is null");
                return null;
            }

            IotDeviceRespDTO device = result.getData();
            if (device == null) {
                log.warn("[getDeviceByPassword][设备不存在,密码: {}]", password);
                return null;
            }

            // 3. 更新缓存
            deviceCaches.put(device.getId(), device);
            deviceCaches2.put(new KeyValue<>(device.getProductKey(), device.getDeviceName()), device);

            log.info("[getDeviceByPassword][查询成功,设备: {}, ID: {}]", device.getDeviceName(), device.getId());
            return device;

        } catch (Exception e) {
            log.error("[getDeviceByPassword][查询异常,密码: {}]", password, e);
            return null;
        }
    }

}
