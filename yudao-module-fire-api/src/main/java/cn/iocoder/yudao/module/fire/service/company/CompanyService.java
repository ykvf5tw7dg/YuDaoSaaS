package cn.iocoder.yudao.module.fire.service.company;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanyPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanySaveReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 企业 Service 接口
 */
public interface CompanyService {

    /**
     * 创建企业
     *
     * 流程：
     * 1. 校验当前租户为运营商类型（tenant_type = '1'）
     * 2. 生成企业编码 = 当前租户代码 + 企业数量序号（4位补零）
     * 3. 创建新的租户（默认第一个套餐，tenant_type = '2'）
     * 4. 在新租户下创建管理员用户并分配角色
     * 5. 保存企业数据
     *
     * @param createReqVO 创建信息（包含企业管理员账号/密码）
     * @return 企业编号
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

    /**
     * 获得企业列表（按 id 批量查询，用于按勾选导出）
     *
     * @param ids 编号列表
     * @return 企业列表
     */
    List<CompanyDO> getCompanyListByIds(List<Long> ids);

    /**
     * 检查账号是否可用（全局查重，忽略租户隔离）
     *
     * @param username 账号
     * @return true = 可用（未被占用），false = 已被占用
     */
    boolean checkUsername(String username);

    /**
     * 获取当前运营商下的企业列表（按 tenantCode 前缀 LIKE 过滤）
     *
     * @return 当前运营商下的企业列表
     */
    List<CompanyDO> getCompanyListForCurrentTenant();

    /**
     * 获取当前租户的企业信息（企业身份专用）
     * 根据当前租户的 tenantCode 精确匹配查询企业
     *
     * @return 当前租户的企业信息，如果不存在则返回 null
     */
    CompanyDO getCurrentTenantCompany();

}
