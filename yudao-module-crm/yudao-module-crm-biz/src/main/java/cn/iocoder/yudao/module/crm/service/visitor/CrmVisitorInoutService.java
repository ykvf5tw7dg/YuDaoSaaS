package cn.iocoder.yudao.module.crm.service.visitor;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorInoutPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorInoutSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorInoutDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * CRM 访客出入记录 Service 接口
 *
 * @author 管理员
 */
public interface CrmVisitorInoutService {

    /**
     * 创建CRM 访客出入记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createVisitorInout(@Valid CrmVisitorInoutSaveReqVO createReqVO);

    /**
     * 更新CRM 访客出入记录
     *
     * @param updateReqVO 更新信息
     */
    void updateVisitorInout(@Valid CrmVisitorInoutSaveReqVO updateReqVO);

    /**
     * 删除CRM 访客出入记录
     *
     * @param id 编号
     */
    void deleteVisitorInout(Long id);

    /**
     * 获得CRM 访客出入记录
     *
     * @param id 编号
     * @return CRM 访客出入记录
     */
    CrmVisitorInoutDO getVisitorInout(Long id);

    /**
     * 获得CRM 访客出入记录分页
     *
     * @param pageReqVO 分页查询
     * @return CRM 访客出入记录分页
     */
    PageResult<CrmVisitorInoutDO> getVisitorInoutPage(CrmVisitorInoutPageReqVO pageReqVO);

}