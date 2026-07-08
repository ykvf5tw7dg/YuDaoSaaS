package cn.iocoder.yudao.module.fire.service.companyplace;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.companyplace.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.companyplace.CompanyplaceDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 场所 Service 接口
 *
 * @author 芋道源码
 */
public interface CompanyplaceService {

    /**
     * 创建场所
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCompanyplace(@Valid CompanyplaceSaveReqVO createReqVO);

    /**
     * 更新场所
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyplace(@Valid CompanyplaceSaveReqVO updateReqVO);

    /**
     * 删除场所
     *
     * @param id 编号
     */
    void deleteCompanyplace(Long id);

    /**
    * 批量删除场所
    *
    * @param ids 编号
    */
    void deleteCompanyplaceListByIds(List<Long> ids);

    /**
     * 获得场所
     *
     * @param id 编号
     * @return 场所
     */
    CompanyplaceDO getCompanyplace(Long id);

    /**
     * 获得场所分页
     *
     * @param pageReqVO 分页查询
     * @return 场所分页
     */
    PageResult<CompanyplaceDO> getCompanyplacePage(CompanyplacePageReqVO pageReqVO);

}