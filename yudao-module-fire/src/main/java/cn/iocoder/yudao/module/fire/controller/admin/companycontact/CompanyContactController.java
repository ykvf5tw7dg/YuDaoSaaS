package cn.iocoder.yudao.module.fire.controller.admin.companycontact;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import java.util.List;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.module.fire.controller.admin.companycontact.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.companycontact.CompanyContactDO;
import cn.iocoder.yudao.module.fire.service.companycontact.CompanyContactService;

@Tag(name = "管理后台 - 企业联系人")
@RestController
@RequestMapping("/fire/company-contact")
@Validated
public class CompanyContactController {

    @Resource
    private CompanyContactService companyContactService;

    @PostMapping("/create")
    @Operation(summary = "创建企业联系人")
    @PreAuthorize("@ss.hasPermission('fire:company-contact:create')")
    public CommonResult<Long> createCompanyContact(@Valid @RequestBody CompanyContactSaveReqVO createReqVO) {
        return success(companyContactService.createCompanyContact(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新企业联系人")
    @PreAuthorize("@ss.hasPermission('fire:company-contact:update')")
    public CommonResult<Boolean> updateCompanyContact(@Valid @RequestBody CompanyContactSaveReqVO updateReqVO) {
        companyContactService.updateCompanyContact(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除企业联系人")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:company-contact:delete')")
    public CommonResult<Boolean> deleteCompanyContact(@RequestParam("id") Long id) {
        companyContactService.deleteCompanyContact(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得企业联系人")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fire:company-contact:query')")
    public CommonResult<CompanyContactRespVO> getCompanyContact(@RequestParam("id") Long id) {
        CompanyContactDO companyContact = companyContactService.getCompanyContact(id);
        return success(BeanUtils.toBean(companyContact, CompanyContactRespVO.class));
    }

    @GetMapping("/list-by-device")
    @Operation(summary = "根据设备编号查询企业联系人列表")
    @Parameter(name = "deviceId", description = "设备编号", required = true, example = "2048")
    @PreAuthorize("@ss.hasPermission('fire:company-contact:query')")
    public CommonResult<List<CompanyContactRespVO>> getCompanyContactListByDeviceId(@RequestParam("deviceId") Long deviceId) {
        List<CompanyContactDO> list = companyContactService.getCompanyContactListByDeviceId(deviceId);
        return success(BeanUtils.toBean(list, CompanyContactRespVO.class));
    }

}
