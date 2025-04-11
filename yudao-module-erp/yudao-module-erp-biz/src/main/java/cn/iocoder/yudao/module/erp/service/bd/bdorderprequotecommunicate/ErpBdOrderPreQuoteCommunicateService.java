package cn.iocoder.yudao.module.erp.service.bd.bdorderprequotecommunicate;

import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo.ErpBdOrderPreQuoteCommunicatePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo.ErpBdOrderPreQuoteCommunicateSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequotecommunicate.ErpBdOrderPreQuoteCommunicateDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * erp商务预报价沟通 Service 接口
 *
 * @author 管理员
 */
public interface ErpBdOrderPreQuoteCommunicateService {

    /**
     * 创建erp商务预报价沟通
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createBdOrderPreQuoteCommunicate(@Valid ErpBdOrderPreQuoteCommunicateSaveReqVO createReqVO);

    /**
     * 更新erp商务预报价沟通
     *
     * @param updateReqVO 更新信息
     */
    void updateBdOrderPreQuoteCommunicate(@Valid ErpBdOrderPreQuoteCommunicateSaveReqVO updateReqVO);

    /**
     * 删除erp商务预报价沟通
     *
     * @param id 编号
     */
    void deleteBdOrderPreQuoteCommunicate(String id);

    /**
     * 获得erp商务预报价沟通
     *
     * @param id 编号
     * @return erp商务预报价沟通
     */
    ErpBdOrderPreQuoteCommunicateDO getBdOrderPreQuoteCommunicate(String id);

    /**
     * 获得erp商务预报价沟通分页
     *
     * @param pageReqVO 分页查询
     * @return erp商务预报价沟通分页
     */
    PageResult<ErpBdOrderPreQuoteCommunicateDO> getBdOrderPreQuoteCommunicatePage(ErpBdOrderPreQuoteCommunicatePageReqVO pageReqVO);

}