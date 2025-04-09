package cn.iocoder.yudao.module.crm.service.visitor;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * CRM 访客 Service 接口
 *
 * @author 管理员
 */
public interface CrmVisitorService {

    Map<Long,CrmVisitorDO> getCrmVisitorListByIds(List<Long> ids);

    Boolean changeStatus(CrmVisitorChangeStatusReqVO changeStatusReqVO);

    /**
     * 创建CRM 访客
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createVisitor(@Valid CrmVisitorSaveReqVO createReqVO);

    /**
     * 更新CRM 访客
     *
     * @param updateReqVO 更新信息
     */
    void updateVisitor(@Valid CrmVisitorSaveReqVO updateReqVO);

    /**
     * 删除CRM 访客
     *
     * @param id 编号
     */
    void deleteVisitor(Long id);

    /**
     * 获得CRM 访客
     *
     * @param id 编号
     * @return CRM 访客
     */
    CrmVisitorDO getVisitor(Long id);

    /**
     * 获得CRM 访客分页
     *
     * @param pageReqVO 分页查询
     * @return CRM 访客分页
     */
    PageResult<CrmVisitorDO> getVisitorPage(CrmVisitorPageReqVO pageReqVO);

}