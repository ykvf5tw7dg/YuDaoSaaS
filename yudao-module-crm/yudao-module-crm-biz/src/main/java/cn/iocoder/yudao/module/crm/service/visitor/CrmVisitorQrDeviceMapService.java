package cn.iocoder.yudao.module.crm.service.visitor;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrDeviceMapBatchSaveReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrDeviceMapChangeStatusSaveReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrDeviceMapPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrDeviceMapSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDeviceMapDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import java.util.List;
import java.util.Map;

/**
 * CRM 访客码授权 Service 接口
 *
 * @author 管理员
 */
public interface CrmVisitorQrDeviceMapService {

    Boolean changeStatus(CrmVisitorQrDeviceMapChangeStatusSaveReqVO changeStatusReqVO);

    Map<Long,List<CrmVisitorQrDeviceMapDO>> getDeviceIdsByQrId(List<Long> qrId);

    Boolean createVisitorQrDeviceMapBatch(CrmVisitorQrDeviceMapBatchSaveReqVO createReqVO);

    /**
     * 创建CRM 访客码授权
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createVisitorQrDeviceMap(@Valid CrmVisitorQrDeviceMapSaveReqVO createReqVO);

    /**
     * 更新CRM 访客码授权
     *
     * @param updateReqVO 更新信息
     */
    void updateVisitorQrDeviceMap(@Valid CrmVisitorQrDeviceMapSaveReqVO updateReqVO);

    /**
     * 删除CRM 访客码授权
     *
     * @param id 编号
     */
    void deleteVisitorQrDeviceMap(Long id);

    /**
     * 获得CRM 访客码授权
     *
     * @param id 编号
     * @return CRM 访客码授权
     */
    CrmVisitorQrDeviceMapDO getVisitorQrDeviceMap(Long id);

    /**
     * 获得CRM 访客码授权分页
     *
     * @param pageReqVO 分页查询
     * @return CRM 访客码授权分页
     */
    PageResult<CrmVisitorQrDeviceMapDO> getVisitorQrDeviceMapPage(CrmVisitorQrDeviceMapPageReqVO pageReqVO);

}