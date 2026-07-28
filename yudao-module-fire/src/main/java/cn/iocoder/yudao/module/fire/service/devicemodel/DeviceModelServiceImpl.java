package cn.iocoder.yudao.module.fire.service.devicemodel;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.fire.controller.admin.devicemodel.vo.DeviceModelTreeRespVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.devicemodel.DeviceModelDO;
import cn.iocoder.yudao.module.fire.dal.mysql.devicemodel.DeviceModelMapper;

/**
 * 设备型号分类 Service 实现类
 *
 * @author eli
 */
@Service
@Validated
public class DeviceModelServiceImpl implements DeviceModelService {

    @Resource
    private DeviceModelMapper deviceModelMapper;

    @Override
    public List<DeviceModelTreeRespVO> getDeviceModelTree() {
        // 1. 查询全部启用的设备型号
        List<DeviceModelDO> list = deviceModelMapper.selectListByStatus(1);

        // 2. 转换为 VO
        List<DeviceModelTreeRespVO> voList = list.stream().map(item -> {
            DeviceModelTreeRespVO vo = new DeviceModelTreeRespVO();
            vo.setCode(item.getCode());
            vo.setParentCode(item.getParentCode());
            vo.setName(item.getName());
            vo.setFinalLevel(item.getFinalLevel());
            vo.setOrderNum(item.getOrderNum());
            vo.setChildren(new ArrayList<>());
            return vo;
        }).collect(Collectors.toList());

        // 3. 构建树形结构
        Map<String, DeviceModelTreeRespVO> codeMap = voList.stream()
                .collect(Collectors.toMap(DeviceModelTreeRespVO::getCode, v -> v));

        List<DeviceModelTreeRespVO> tree = new ArrayList<>();
        for (DeviceModelTreeRespVO vo : voList) {
            if ("0".equals(vo.getParentCode())) {
                tree.add(vo);
            } else {
                DeviceModelTreeRespVO parent = codeMap.get(vo.getParentCode());
                if (parent != null) {
                    parent.getChildren().add(vo);
                }
            }
        }

        // 4. 清理空 children 列表（末级节点不需要空数组）
        cleanEmptyChildren(tree);

        return tree;
    }

    private void cleanEmptyChildren(List<DeviceModelTreeRespVO> nodes) {
        for (DeviceModelTreeRespVO node : nodes) {
            if (node.getChildren() == null || node.getChildren().isEmpty()) {
                node.setChildren(null);
            } else {
                cleanEmptyChildren(node.getChildren());
            }
        }
    }

}
