package cn.iocoder.yudao.module.fire.service.device;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.device.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 消防设备 Service 接口
 *
 * @author eli
 */
public interface DeviceService {

    /**
     * 创建消防设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDevice(@Valid DeviceSaveReqVO createReqVO);

    /**
     * 更新消防设备
     *
     * @param updateReqVO 更新信息
     */
    void updateDevice(@Valid DeviceSaveReqVO updateReqVO);

    /**
     * 删除消防设备
     *
     * @param id 编号
     */
    void deleteDevice(Long id);

    /**
    * 批量删除消防设备
    *
    * @param ids 编号
    */
    void deleteDeviceListByIds(List<Long> ids);

    /**
     * 获得消防设备
     *
     * @param id 编号
     * @return 消防设备
     */
    DeviceDO getDevice(Long id);

    /**
     * 获得消防设备分页
     *
     * @param pageReqVO 分页查询
     * @return 消防设备分页
     */
    PageResult<DeviceDO> getDevicePage(DevicePageReqVO pageReqVO);

    /**
     * 获得消防设备列表（按 id 批量查询，用于按勾选导出）
     *
     * @param ids 编号列表
     * @return 消防设备列表
     */
    List<DeviceDO> getDeviceListByIds(List<Long> ids);

    /**
     * 获得消防设备统计（全量，不受分页限制）
     *
     * @param enterpriseName 企业名称（可选，用于左侧树过滤）
     * @return 统计数据
     */
    DeviceStatisticsRespVO getDeviceStatistics(String enterpriseName);

}