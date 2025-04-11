package cn.iocoder.yudao.module.system.service.device;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.system.controller.admin.device.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.device.SystemDeviceDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.system.dal.mysql.device.SystemDeviceMapper;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

/**
 * 系统设备 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class SystemDeviceServiceImpl implements SystemDeviceService {

    @Resource
    private SystemDeviceMapper deviceMapper;

    @Resource
    private StringRedisTemplate stringRedisTemplate;


    /**
     * 将设备标记为离线
     * @param sn
     * @return
     */
    @Override
    public boolean downDevice(String sn) {
        //通过sn查设备信息
        SystemDeviceDO systemDeviceDO = getBySn(sn);
        if(systemDeviceDO == null) {
            return false;
        }
        if(!systemDeviceDO.getStatus().equals(1)) {
            return true;
        }
        //更新设备状态
        systemDeviceDO.setStatus(0);
        deviceMapper.updateById(systemDeviceDO);
        return true;
    }

    /**
     * 设备在线
     */
    @Override
    public boolean onlineDevice(String sn) {
        //通过sn查设备信息
        SystemDeviceDO systemDeviceDO = getBySn(sn);
        if(systemDeviceDO == null) {
            return false;
        }
        if(systemDeviceDO.getStatus().equals(1)) {
            return true;
        }
        //更新设备状态
        systemDeviceDO.setStatus(1);
        deviceMapper.updateById(systemDeviceDO);
        //并且将当前时间写入redis
        stringRedisTemplate.opsForValue().set("IOT:"+sn,sn,30, TimeUnit.SECONDS);
        return true;
    }

    /**
     * 通过ids查询设备id的map
     */
    @Override
    public Map<Long,SystemDeviceDO> getSystemDeviceListByIds(List<Long> ids) {
        List<SystemDeviceDO> systemDeviceDOS = deviceMapper.selectBatchIds(ids);
        Map<Long, SystemDeviceDO> systemDeviceDOMap = systemDeviceDOS.stream().collect(Collectors.toMap(SystemDeviceDO::getId, a -> a));
        return systemDeviceDOMap;
    }

    /**
     * 检测设备是否合法
     * @param sn
     * @return
     */
    @Override
    public SystemDeviceDO checkDevice(String sn) {
        SystemDeviceDO systemDeviceDO = getBySn(sn);
        if(systemDeviceDO == null) {
            throw exception(DEVICE_NOT_EXISTS);
        }
        if(!systemDeviceDO.getAllowed()) {
            throw exception(DEVICE_NOT_ALLOWED);
        }
        if(!systemDeviceDO.getStatus().equals(1)) {
            throw exception(DEVICE_NOT_ONLINE);
        }
        return systemDeviceDO;

    }

    public SystemDeviceDO getBySn(String sn) {

     LambdaQueryWrapper<SystemDeviceDO> systemDeviceDOLambdaQueryWrapper = Wrappers.lambdaQuery(SystemDeviceDO.class);
        systemDeviceDOLambdaQueryWrapper.eq(SystemDeviceDO::getSn,sn);
    List<SystemDeviceDO> systemDeviceDOs = deviceMapper.selectList(systemDeviceDOLambdaQueryWrapper);
        if (CollUtil.isNotEmpty(systemDeviceDOs)) {
            return systemDeviceDOs.get(0);
        }
        return null;
    }

    @Override
    public SystemDeviceDO regDevice(SystemDeviceRegReqVO createReqVO) {
        // 插入
        SystemDeviceDO device = BeanUtils.toBean(createReqVO, SystemDeviceDO.class);
        device.setAllowed(false);
        device.setStatus(0);
        device.setName(device.getBrand() + "-" + device.getModel());
        //先查询SN是否存在
        SystemDeviceDO systemDeviceDO = getBySn(device.getSn());

        if (systemDeviceDO != null) {
            return systemDeviceDO;
        }
        deviceMapper.insert(device);
        // 返回
        return device;
    }

    @Override
    public Long createDevice(SystemDeviceSaveReqVO createReqVO) {
        // 插入
        SystemDeviceDO device = BeanUtils.toBean(createReqVO, SystemDeviceDO.class);
        deviceMapper.insert(device);
        // 返回
        return device.getId();
    }

    @Override
    public void updateDevice(SystemDeviceSaveReqVO updateReqVO) {
        // 校验存在
        validateDeviceExists(updateReqVO.getId());
        // 更新
        SystemDeviceDO updateObj = BeanUtils.toBean(updateReqVO, SystemDeviceDO.class);
        deviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteDevice(Long id) {
        // 校验存在
        validateDeviceExists(id);
        // 删除
        deviceMapper.deleteById(id);
    }

    private void validateDeviceExists(Long id) {
        if (deviceMapper.selectById(id) == null) {
            throw exception(DEVICE_NOT_EXISTS);
        }
    }

    @Override
    public SystemDeviceDO getDevice(Long id) {
        return deviceMapper.selectById(id);
    }

    @Override
    public PageResult<SystemDeviceDO> getDevicePage(SystemDevicePageReqVO pageReqVO) {
        return deviceMapper.selectPage(pageReqVO);
    }

}