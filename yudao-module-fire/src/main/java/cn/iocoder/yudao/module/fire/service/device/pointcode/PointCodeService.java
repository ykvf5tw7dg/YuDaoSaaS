package cn.iocoder.yudao.module.fire.service.device.pointcode;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.device.pointcode.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.pointcode.PointCodeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 点码表 Service 接口
 *
 * @author 芋道源码
 */
public interface PointCodeService {

    /**
     * 创建点码表
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPointCode(@Valid PointCodeSaveReqVO createReqVO);

    /**
     * 更新点码表
     *
     * @param updateReqVO 更新信息
     */
    void updatePointCode(@Valid PointCodeSaveReqVO updateReqVO);

    /**
     * 删除点码表
     *
     * @param id 编号
     */
    void deletePointCode(Long id);

    /**
     * 批量删除点码表
     *
     * @param ids 编号
     */
    void deletePointCodeListByIds(List<Long> ids);

    /**
     * 获得点码表
     *
     * @param id 编号
     * @return 点码表
     */
    PointCodeDO getPointCode(Long id);

    /**
     * 获得点码表分页
     *
     * @param pageReqVO 分页查询
     * @return 点码表分页
     */
    PageResult<PointCodeDO> getPointCodePage(PointCodePageReqVO pageReqVO);

    /**
     * 导入点码表
     *
     * @param importList 导入数据
     * @param updateSupport 是否支持更新
     * @return 导入结果
     */
    String importPointCodeList(List<PointCodeImportVO> importList, Boolean updateSupport);

}
