package cn.iocoder.yudao.module.erp.service.bd.bdorderprequote;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.BdOrderPreQuoteExpeditedIfWinReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.BdOrderPreQuotePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.BdOrderPreQuoteSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.BdOrderPreQuoteUpdateStatusReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.BdOrderPreQuoteDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import jakarta.validation.Valid;

/**
 * erp商务预报价 Service 接口
 *
 * @author Panda Shen
 */
public interface BdOrderPreQuoteService {

    /**
     * 创建erp商务预报价
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createBdOrderPreQuote(@Valid BdOrderPreQuoteSaveReqVO createReqVO);

    void updateBdOrderPreQuoteStatus(BdOrderPreQuoteUpdateStatusReqVO updateReqVO);

    void updateBdOrderPreQuoteExpeditedIfWin(BdOrderPreQuoteExpeditedIfWinReqVO updateReqVO);

    /**
     * 更新erp商务预报价
     *
     * @param updateReqVO 更新信息
     */
    void updateBdOrderPreQuote(@Valid BdOrderPreQuoteSaveReqVO updateReqVO);

    /**
     * 删除erp商务预报价
     *
     * @param id 编号
     */
    void deleteBdOrderPreQuote(String id);

    /**
     * 获得erp商务预报价
     *
     * @param id 编号
     * @return erp商务预报价
     */
    BdOrderPreQuoteDO getBdOrderPreQuote(String id);

    /**
     * 获得erp商务预报价分页
     *
     * @param pageReqVO 分页查询
     * @return erp商务预报价分页
     */
    PageResult<BdOrderPreQuoteDO> getBdOrderPreQuotePage(BdOrderPreQuotePageReqVO pageReqVO);

    // ==================== 子表（Erp单据文件） ====================

    /**
     * 获得Erp单据文件列表
     *
     * @param orderId 关联单号
     * @return Erp单据文件列表
     */
    List<OrderFileDO> getOrderFileListByOrderId(String orderId);

    void updatePickUser(BdOrderPreQuoteSaveReqVO updateReqVO);
}