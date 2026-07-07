package cn.iocoder.yudao.module.fire.service.company;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 企业 Service 接口
 *
 * @author 芋道源码
 */
public interface CompanyService {

    /**
     * 创建企业
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCompany(@Valid CompanySaveReqVO createReqVO);

    /**
     * 更新企业
     *
     * @param updateReqVO 更新信息
     */
    void updateCompany(@Valid CompanySaveReqVO updateReqVO);

    /**
     * 删除企业
     *
     * @param id 编号
     */
    void deleteCompany(Long id);

    /**
    * 批量删除企业
    *
    * @param ids 编号
    */
    void deleteCompanyListByIds(List<Long> ids);

    /**
     * 获得企业
     *
     * @param id 编号
     * @return 企业
     */
    CompanyDO getCompany(Long id);

    /**
     * 获得企业分页
     *
     * @param pageReqVO 分页查询
     * @return 企业分页
     */
    PageResult<CompanyDO> getCompanyPage(CompanyPageReqVO pageReqVO);

}