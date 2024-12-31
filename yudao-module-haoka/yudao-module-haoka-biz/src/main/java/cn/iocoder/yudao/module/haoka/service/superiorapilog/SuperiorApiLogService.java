package cn.iocoder.yudao.module.haoka.service.superiorapilog;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapilog.SuperiorApiLogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 订单接口记录 Service 接口
 *
 * @author 芋道源码
 */
public interface SuperiorApiLogService {

    /**
     * 创建订单接口记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSuperiorApiLog(@Valid SuperiorApiLogSaveReqVO createReqVO);

    /**
     * 更新订单接口记录
     *
     * @param updateReqVO 更新信息
     */
    void updateSuperiorApiLog(@Valid SuperiorApiLogSaveReqVO updateReqVO);

    /**
     * 删除订单接口记录
     *
     * @param id 编号
     */
    void deleteSuperiorApiLog(Long id);

    /**
     * 获得订单接口记录
     *
     * @param id 编号
     * @return 订单接口记录
     */
    SuperiorApiLogDO getSuperiorApiLog(Long id);

    /**
     * 获得订单接口记录分页
     *
     * @param pageReqVO 分页查询
     * @return 订单接口记录分页
     */
    PageResult<SuperiorApiLogDO> getSuperiorApiLogPage(SuperiorApiLogPageReqVO pageReqVO);

}
