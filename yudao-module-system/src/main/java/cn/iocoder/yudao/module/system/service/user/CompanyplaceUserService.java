package cn.iocoder.yudao.module.system.service.user;

import java.util.List;

/**
 * 用户场所权限 Service 接口
 */
public interface CompanyplaceUserService {

    /**
     * 保存用户的企业场所权限（先删后插）
     *
     * @param userId            用户 ID
     * @param companyPlaceIds   企业 ID 列表（选中"全部企业"时传空列表）
     */
    void saveUserCompanyplacePermissions(Long userId, List<Long> companyPlaceIds);

    /**
     * 获取用户已授权的企业 ID 列表
     *
     * @param userId 用户 ID
     * @return 企业 ID 列表
     */
    List<Long> getUserCompanyplaceIds(Long userId);

    /**
     * 构建企业-场所树形结构
     *
     * 返回结构：
     * [
     *   { id: 0, name: '全部企业', children: [
     *       { id: companyId1, name: '企业A', tenantCode: 'OP0001', children: [
     *           { id: placeId1, name: '场所X', tenantCode: 'OP000100001' }
     *       ]}
     *   ]}
     * ]
     *
     * @return 树形结构
     */
    List<?> buildCompanyPlaceTree();

}
