package cn.iocoder.yudao.module.erp.service.bd.bdrecycle;

import cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdrecycle.ErpBdRecycleDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 回收单 Service 接口
 *
 * @author 管理员
 */
public interface ErpBdRecycleService {

    /**
     * 创建ERP 回收单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createBdRecycle(@Valid ErpBdRecycleSaveReqVO createReqVO);

    /**
     * 更新ERP 回收单
     *
     * @param updateReqVO 更新信息
     */
    void updateBdRecycle(@Valid ErpBdRecycleSaveReqVO updateReqVO);

    /**
     * 删除ERP 回收单
     *
     * @param id 编号
     */
    void deleteBdRecycle(Long id);

    /**
     * 获得ERP 回收单
     *
     * @param id 编号
     * @return ERP 回收单
     */
    ErpBdRecycleDO getBdRecycle(Long id);

    /**
     * 获得ERP 回收单分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 回收单分页
     */
    PageResult<ErpBdRecycleDO> getBdRecyclePage(ErpBdRecyclePageReqVO pageReqVO);

    void updateBdRecycleFp(ErpBdRecycleFpSaveReqVo updateReqVO);

    void updateBdRecycleWeight(ErpBdRecycleWeightSaveReqVo updateReqVO);

    void updateBdRecycleTime(ErpBdRecycleTimeSaveReqVo updateReqVO);
}