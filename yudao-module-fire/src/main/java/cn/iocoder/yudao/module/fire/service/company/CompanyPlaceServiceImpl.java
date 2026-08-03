package cn.iocoder.yudao.module.fire.service.company;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.place.CompanyPlacePageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.place.CompanyPlaceSaveReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyPlaceDO;
import cn.iocoder.yudao.module.fire.dal.mysql.company.CompanyMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.company.CompanyPlaceMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.device.DeviceMapper;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.tenant.TenantDO;
import cn.iocoder.yudao.module.system.dal.mysql.tenant.TenantMapper;
import cn.iocoder.yudao.module.fire.enums.CompanyErrorCodeConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import jakarta.annotation.Resource;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 场所 Service 实现类
 */
@Service
@Validated
@Slf4j
public class CompanyPlaceServiceImpl implements CompanyPlaceService {

    @Resource
    private CompanyPlaceMapper companyPlaceMapper;
    @Resource
    private CompanyMapper companyMapper;
    @Resource
    private DeviceMapper deviceMapper;
    @Resource
    private TenantMapper tenantMapper;

    @Override
    public Long createCompanyPlace(CompanyPlaceSaveReqVO createReqVO) {
        // 1. 校验企业存在
        CompanyDO company = companyMapper.selectById(createReqVO.getCompanyId());
        if (company == null) {
            throw exception(CompanyErrorCodeConstants.COMPANY_NOT_EXISTS);
        }

        // 2. 生成场所租户编码：企业租户编码 + 该企业最大序号+1（5位补零）
        String placeTenantCode = generatePlaceTenantCode(company.getTenantCode(), createReqVO.getCompanyId());

        // 3. 插入场所记录（使用 BeanUtils 完整复制所有字段，避免遗漏）
        CompanyPlaceDO place = BeanUtils.toBean(createReqVO, CompanyPlaceDO.class);
        place.setTenantCode(placeTenantCode);
        if (place.getStatus() == null) {
            place.setStatus(0);
        }
        place.setTenantId(company.getTenantId());
        companyPlaceMapper.insert(place);
        return place.getId();
    }

    /**
     * 生成场所租户编码：企业租户编码 + 该企业场所数量+1（5位补零）
     * 示例：企业租户编码为 OP0001 → OP000100001, OP000100002, ...
     */
    private String generatePlaceTenantCode(String companyTenantCode, Long companyId) {
        Long count = companyPlaceMapper.selectCount(CompanyPlaceDO::getCompanyId, companyId);
        int nextSeq = count.intValue() + 1;
        return String.format("%s%05d", companyTenantCode, nextSeq);
    }

    @Override
    public void updateCompanyPlace(CompanyPlaceSaveReqVO updateReqVO) {
        CompanyPlaceDO place = companyPlaceMapper.selectById(updateReqVO.getId());
        if (place == null) {
            throw exception(CompanyErrorCodeConstants.COMPANY_PLACE_NOT_EXISTS);
        }
        // 使用 BeanUtils 完整复制所有字段（tenantCode 不会被更新，因为 VO 中没有此字段）
        CompanyPlaceDO updateObj = BeanUtils.toBean(updateReqVO, CompanyPlaceDO.class);
        companyPlaceMapper.updateById(updateObj);
    }

    @Override
    public void deleteCompanyPlace(Long id) {
        CompanyPlaceDO place = companyPlaceMapper.selectById(id);
        if (place == null) {
            throw exception(CompanyErrorCodeConstants.COMPANY_PLACE_NOT_EXISTS);
        }
        // 校验：场所下有设备则不能删除（设备通过 企业ID + 场所名称 关联，iot_device 无 placeId 字段）
        Long deviceCount = deviceMapper.selectCount(new LambdaQueryWrapperX<DeviceDO>()
                .eq(DeviceDO::getEnterpriseId, place.getCompanyId())
                .eq(DeviceDO::getPlace, place.getName()));
        if (deviceCount != null && deviceCount > 0) {
            throw exception(CompanyErrorCodeConstants.COMPANY_PLACE_HAS_DEVICE);
        }
        companyPlaceMapper.deleteById(id);
    }

    @Override
    public CompanyPlaceDO getCompanyPlace(Long id) {
        return companyPlaceMapper.selectById(id);
    }

    @Override
    public PageResult<CompanyPlaceDO> getCompanyPlacePage(CompanyPlacePageReqVO pageReqVO) {
        // 权限过滤逻辑
        Long currentTenantId = TenantContextHolder.getTenantId();
        if (currentTenantId != null) {
            TenantDO currentTenant = tenantMapper.selectById(currentTenantId);
            if (currentTenant != null && StrUtil.isNotBlank(currentTenant.getTenantCode())) {
                // 如果前端传了 tenantCodePrefix（点击树节点），则按前缀过滤（Mapper 中用子查询）
                if (StrUtil.isBlank(pageReqVO.getTenantCodePrefix())) {
                    // 没有传 tenantCodePrefix 时，按当前租户的 tenantCode 过滤
                    pageReqVO.setTenantCode(currentTenant.getTenantCode());
                }
                // 如果传了 tenantCodePrefix，不做任何设置，让 Mapper 用子查询过滤
            }
        }
        return companyPlaceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CompanyPlaceDO> getCompanyPlaceListByCompanyId(Long companyId) {
        return companyPlaceMapper.selectList(CompanyPlaceDO::getCompanyId, companyId);
    }

    @Override
    public List<CompanyPlaceDO> getCompanyPlaceListByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        return companyPlaceMapper.selectBatchIds(ids);
    }

}
