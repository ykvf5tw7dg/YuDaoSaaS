package cn.iocoder.yudao.module.fire.service.devicemodel;

import java.util.*;
import cn.iocoder.yudao.module.fire.controller.admin.devicemodel.vo.DeviceModelTreeRespVO;

/**
 * 设备型号分类 Service 接口
 *
 * @author eli
 */
public interface DeviceModelService {

    /**
     * 获取设备型号树形结构
     *
     * @return 树形结构列表
     */
    List<DeviceModelTreeRespVO> getDeviceModelTree();

}
