package cn.iocoder.yudao.module.business.service.settlement;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.business.controller.admin.order.vo.OrderPageReqVO;
import cn.iocoder.yudao.module.business.controller.admin.settlement.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.settlement.SettlementDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 结算 Service 接口
 *
 * @author 德鲁艾萌
 */
public interface SettlementService {

    /**
     * 创建结算
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSettlement(@Valid OrderPageReqVO createReqVO);

    /**
     * 更新结算
     *
     * @param updateReqVO 更新信息
     */
    void updateSettlement(@Valid SettlementSaveReqVO updateReqVO);

    /**
     * 删除结算
     *
     * @param id 编号
     */
    void deleteSettlement(Long id);

    /**
    * 批量删除结算
    *
    * @param ids 编号
    */
    void deleteSettlementListByIds(List<Long> ids);

    /**
     * 获得结算
     *
     * @param id 编号
     * @return 结算
     */
    SettlementDO getSettlement(Long id);

    /**
     * 获得结算分页
     *
     * @param pageReqVO 分页查询
     * @return 结算分页
     */
    PageResult<SettlementDO> getSettlementPage(SettlementPageReqVO pageReqVO);


    /**
     * 获得结算详情
     *
     * @param id 编号
     * @return 结算详情
     */
    SettlementDetailVO getSettlementDetail(Long id);


    /**
     * 结算
     *
     * @param id 编号
     */
    void settlement(Long id);


}