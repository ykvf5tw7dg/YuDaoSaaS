package cn.iocoder.yudao.module.oa.service.officesupply;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.*;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeStockRecordDO;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeSupplyDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 办公用品 Service 接口
 *
 * @author gnomeshgh
 */
public interface OfficeSupplyService {

    /**
     * 创建办公用品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSupply(@Valid OfficeSupplySaveReqVO createReqVO);

    /**
     * 更新办公用品
     *
     * @param updateReqVO 更新信息
     */
    void updateSupply(@Valid OfficeSupplySaveReqVO updateReqVO);

    /**
     * 删除办公用品
     *
     * @param id 编号
     */
    void deleteSupply(Long id);

    /**
     * 批量删除办公用品
     *
     * @param ids 编号
     */
    void deleteSupplyListByIds(List<Long> ids);

    /**
     * 获得办公用品
     *
     * @param id 编号
     * @return 办公用品
     */
    OfficeSupplyDO getSupply(Long id);

    /**
     * 获得办公用品分页
     *
     * @param pageReqVO 分页查询
     * @return 办公用品分页
     */
    PageResult<OfficeSupplyDO> getSupplyPage(OfficeSupplyPageReqVO pageReqVO);

    /**
     * 获得库存统计
     *
     * @return 库存统计
     */
    OfficeSupplyStockStatsRespVO getStockStats();

    /**
     * 入库
     *
     * @param supplyId 物品ID
     * @param quantity 入库数量
     * @param remark   备注
     */
    void inbound(Long supplyId, Integer quantity, String remark);

    /**
     * 出库（领用）
     *
     * @param reqVO 出库信息
     */
    void outbound(@Valid OfficeStockRecordSaveReqVO reqVO);

    /**
     * 获得出入库记录分页
     *
     * @param pageReqVO 分页查询
     * @return 出入库记录分页
     */
    PageResult<OfficeStockRecordDO> getStockRecordPage(OfficeStockRecordPageReqVO pageReqVO);

}
