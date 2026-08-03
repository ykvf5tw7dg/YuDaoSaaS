package cn.iocoder.yudao.module.fire.service.company;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.place.CompanyPlacePageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.place.CompanyPlaceSaveReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyPlaceDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 场所 Service 接口
 */
public interface CompanyPlaceService {

    /**
     * 创建场所
     *
     * 场所编码 = 所属企业编码 + 该企业场所数量+1（5位补零，如 OP000100001）
     *
     * @param createReqVO 创建信息
     * @return 场所编号
     */
    Long createCompanyPlace(@Valid CompanyPlaceSaveReqVO createReqVO);

    /**
     * 更新场所
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyPlace(@Valid CompanyPlaceSaveReqVO updateReqVO);

    /**
     * 删除场所
     *
     * @param id 编号
     */
    void deleteCompanyPlace(Long id);

    /**
     * 获得场所
     *
     * @param id 编号
     * @return 场所
     */
    CompanyPlaceDO getCompanyPlace(Long id);

    /**
     * 获得场所分页
     *
     * @param pageReqVO 分页查询
     * @return 场所分页
     */
    PageResult<CompanyPlaceDO> getCompanyPlacePage(CompanyPlacePageReqVO pageReqVO);

    /**
     * 获得指定企业的所有场所
     *
     * @param companyId 企业编号
     * @return 场所列表
     */
    List<CompanyPlaceDO> getCompanyPlaceListByCompanyId(Long companyId);

    /**
     * 获得场所列表（按 id 批量查询，用于按勾选导出）
     *
     * @param ids 编号列表
     * @return 场所列表
     */
    List<CompanyPlaceDO> getCompanyPlaceListByIds(List<Long> ids);

}
