package cn.iocoder.yudao.module.crm.service.visitor;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrChangeStatusReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrChangeTimeReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * CRM 访客码 Service 接口
 *
 * @author 管理员
 */
public interface CrmVisitorQrService {

    CrmVisitorQrDO selectByPhone(String mobile);

    CrmVisitorQrDO checkQr(String qrCode);

    Boolean xq(CrmVisitorQrChangeTimeReqVO crmVisitorQrChangeTimeReqVO);

    Boolean changeStatus(CrmVisitorQrChangeStatusReqVO changeStatusReqVO);

    /**
     * 创建CRM 访客码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCrmVisitorQr(@Valid CrmVisitorQrSaveReqVO createReqVO);

    /**
     * 更新CRM 访客码
     *
     * @param updateReqVO 更新信息
     */
    void updateCrmVisitorQr(@Valid CrmVisitorQrSaveReqVO updateReqVO);

    /**
     * 删除CRM 访客码
     *
     * @param id 编号
     */
    void deleteCrmVisitorQr(Long id);

    /**
     * 获得CRM 访客码
     *
     * @param id 编号
     * @return CRM 访客码
     */
    CrmVisitorQrDO getCrmVisitorQr(Long id);

    /**
     * 获得CRM 访客码分页
     *
     * @param pageReqVO 分页查询
     * @return CRM 访客码分页
     */
    PageResult<CrmVisitorQrDO> getCrmVisitorQrPage(CrmVisitorQrPageReqVO pageReqVO);

}