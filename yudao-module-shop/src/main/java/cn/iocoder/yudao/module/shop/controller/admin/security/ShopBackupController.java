package cn.iocoder.yudao.module.shop.controller.admin.security;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupDeleteRecordPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupDeleteRecordRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupFilePageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupFileRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupModuleRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupRespVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupDeleteRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupRecordDO;
import cn.iocoder.yudao.module.shop.service.security.ShopBackupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 数据备份")
@RestController
@RequestMapping("/shop/backup")
@Validated
public class ShopBackupController {

    @Resource
    private ShopBackupService backupService;

    @PostMapping("/create")
    @Operation(summary = "创建数据备份")
    @PreAuthorize("@ss.hasPermission('shop:backup:create')")
    public CommonResult<Long> createBackup(@Valid @RequestBody ShopBackupCreateReqVO createReqVO) {
        return success(backupService.createBackup(createReqVO));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除数据备份")
    @Parameter(name = "id", description = "备份记录编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:backup:delete')")
    public CommonResult<Boolean> deleteBackup(@RequestParam("id") Long id) {
        backupService.deleteBackup(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除数据备份")
    @Parameter(name = "ids", description = "备份记录编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('shop:backup:delete')")
    public CommonResult<Boolean> deleteBackupList(@RequestParam("ids") String ids) {
        List<Long> idList = Arrays.stream(ids.split(","))
                .filter(id -> !id.isBlank())
                .map(Long::valueOf)
                .toList();
        backupService.deleteBackupList(idList);
        return success(true);
    }

    @DeleteMapping("/delete-file")
    @Operation(summary = "删除真实存在的备份文件")
    @Parameter(name = "filePath", description = "备份文件路径", required = true)
    @PreAuthorize("@ss.hasPermission('shop:backup:delete')")
    public CommonResult<Boolean> deleteBackupFile(@RequestParam("filePath") String filePath) {
        backupService.deleteBackupFile(filePath);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取数据备份分页")
    @PreAuthorize("@ss.hasPermission('shop:backup:query')")
    public CommonResult<PageResult<ShopBackupRespVO>> getBackupPage(@Validated ShopBackupPageReqVO pageReqVO) {
        PageResult<ShopBackupRecordDO> pageResult = backupService.getBackupPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopBackupRespVO.class));
    }

    @GetMapping("/delete-record-page")
    @Operation(summary = "获取备份清理记录分页")
    @PreAuthorize("@ss.hasPermission('shop:backup:query')")
    public CommonResult<PageResult<ShopBackupDeleteRecordRespVO>> getBackupDeleteRecordPage(@Validated ShopBackupDeleteRecordPageReqVO pageReqVO) {
        PageResult<ShopBackupDeleteRecordDO> pageResult = backupService.getBackupDeleteRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopBackupDeleteRecordRespVO.class));
    }

    @GetMapping("/file-page")
    @Operation(summary = "获取备份文件分页")
    @PreAuthorize("@ss.hasAnyPermissions('shop:backup:query', 'shop:backup:delete', 'shop:restore:query', 'shop:restore:create')")
    public CommonResult<PageResult<ShopBackupFileRespVO>> getBackupFilePage(@Validated ShopBackupFilePageReqVO pageReqVO) {
        return success(backupService.getBackupFilePage(pageReqVO));
    }

    @GetMapping("/modules")
    @Operation(summary = "获取备份恢复模块清单")
    @PreAuthorize("@ss.hasAnyPermissions('shop:backup:query', 'shop:backup:create', 'shop:restore:create')")
    public CommonResult<List<ShopBackupModuleRespVO>> getBackupModules() {
        return success(backupService.getBackupModules());
    }

    @GetMapping("/current-schema-version")
    @Operation(summary = "获取当前 Shop 数据库版本")
    @PreAuthorize("@ss.hasAnyPermissions('shop:backup:query', 'shop:backup:create', 'shop:restore:query', 'shop:restore:create')")
    public CommonResult<String> getCurrentSchemaVersion() {
        return success(backupService.getCurrentSchemaVersion());
    }

}
