package cn.iocoder.yudao.module.system.service.device;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.system.controller.admin.device.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.device.SystemDeviceDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 系统设备 Service 接口
 *
 * @author 管理员
 */
public interface SystemDeviceService {

    boolean downDevice(String sn);

    boolean onlineDevice(String sn);

    Map<Long,SystemDeviceDO> getSystemDeviceListByIds(List<Long> ids);

    SystemDeviceDO checkDevice(String sn);

    SystemDeviceDO regDevice(SystemDeviceRegReqVO createReqVO);

    /**
     * 创建系统设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDevice(@Valid SystemDeviceSaveReqVO createReqVO);

    /**
     * 更新系统设备
     *
     * @param updateReqVO 更新信息
     */
    void updateDevice(@Valid SystemDeviceSaveReqVO updateReqVO);

    /**
     * 删除系统设备
     *
     * @param id 编号
     */
    void deleteDevice(Long id);

    /**
     * 获得系统设备
     *
     * @param id 编号
     * @return 系统设备
     */
    SystemDeviceDO getDevice(Long id);

    /**
     * 获得系统设备分页
     *
     * @param pageReqVO 分页查询
     * @return 系统设备分页
     */
    PageResult<SystemDeviceDO> getDevicePage(SystemDevicePageReqVO pageReqVO);

}