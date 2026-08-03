package cn.iocoder.yudao.module.fire.dal.mysql.device;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import cn.iocoder.yudao.module.fire.controller.admin.device.vo.*;

/**
 * 消防设备 Mapper
 *
 * @author eli
 */
@Mapper
public interface DeviceMapper extends BaseMapperX<DeviceDO> {

    default PageResult<DeviceDO> selectPage(DevicePageReqVO reqVO, String productKey) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeviceDO>()
                .eq(DeviceDO::getProductKey, productKey) // 只查消防产品的设备
                .eqIfPresent(DeviceDO::getEnterpriseId, reqVO.getEnterpriseId())
                .likeIfPresent(DeviceDO::getEnterpriseName, reqVO.getEnterpriseName())
                .eqIfPresent(DeviceDO::getPlace, reqVO.getPlace())
                .eqIfPresent(DeviceDO::getTypeNo, reqVO.getTypeNo())
                .eqIfPresent(DeviceDO::getDeviceTypeCode, reqVO.getDeviceTypeCode())
                .eqIfPresent(DeviceDO::getDeviceType, reqVO.getDeviceType())
                .eqIfPresent(DeviceDO::getDeviceModel, reqVO.getDeviceModel())
                .likeIfPresent(DeviceDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(DeviceDO::getDeviceSn, reqVO.getDeviceSn())
                .eqIfPresent(DeviceDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(DeviceDO::getAccessProtocol, reqVO.getAccessProtocol())
                .eqIfPresent(DeviceDO::getNetworkAccessType, reqVO.getNetworkAccessType())
                .eqIfPresent(DeviceDO::getDeviceStatus, reqVO.getDeviceStatus())
                .eqIfPresent(DeviceDO::getOnlineStatus, reqVO.getOnlineStatus())
                .eqIfPresent(DeviceDO::getOfflineSmsPush, reqVO.getOfflineSmsPush())
                .eqIfPresent(DeviceDO::getIsDetect, reqVO.getIsDetect())
                .eqIfPresent(DeviceDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(DeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceDO::getId));
    }

    /**
     * 统计消防设备各状态数量（全量，不受分页限制）
     */
    DeviceStatisticsRespVO selectStatistics(@Param("productKey") String productKey,
                                            @Param("enterpriseName") String enterpriseName);

}
