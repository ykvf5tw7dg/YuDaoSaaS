package cn.iocoder.yudao.module.infra.controller.admin.autocode;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartPageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartRespVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartSaveReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartSimpleRespVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRuleDO;
import cn.iocoder.yudao.module.infra.service.autocode.part.AutoCodePartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @Author gnomeshgh
 * @Date 2025/9/15
 */
@Tag(name = "INFRA后台 - 编码生成规则组成")
@RestController
@RequestMapping("/infra/auto-code-part")
@Validated
public class AutoCodePartController
{

    @Resource
    private AutoCodePartService autoCodePartService;

    /**
     * 创建编码生成规则组成
     *
     * @param createReqVO 创建编码生成规则组成所需的请求参数对象
     * @return 创建成功的编码生成规则组成的ID
     */
    @PostMapping("/create")
    @Operation(summary = "创建编码生成规则组成")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-part:create')")
    public CommonResult<Long> createAutoCodePart(@Valid @RequestBody AutoCodePartSaveReqVO createReqVO)
    {
        return success(autoCodePartService.createAutoCodePart(createReqVO));
    }

    /**
     * 更新编码生成规则组成
     *
     * @param updateReqVO 包含更新信息的编码生成规则组成请求对象
     * @return 更新是否成功的布尔类型结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新编码生成规则组成")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-part:update')")
    public CommonResult<Boolean> updateAutoCodePart(@Valid @RequestBody AutoCodePartSaveReqVO updateReqVO)
    {
        autoCodePartService.updateAutoCodePart(updateReqVO);
        return success(true);
    }

    /**
     * 删除编码生成规则组成
     *
     * @param partId 编码生成规则组成的编号
     * @return 返回删除是否成功的布尔类型结果
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除编码生成规则组成")
    @Parameter(name = "partId", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('infra:auto-code-part:delete')")
    public CommonResult<Boolean> deleteAutoCodePart(@RequestParam("partId") Long partId)
    {
        autoCodePartService.deleteAutoCodePart(partId);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "partIds", description = "编号", required = true)
    @Operation(summary = "批量删除编码生成规则组成")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-part:delete')")
    public CommonResult<Boolean> deleteAutoCodePartList(@RequestParam("partIds") List<Long> partIds) {
        autoCodePartService.deleteAutoCodePartList(partIds);
        return success(true);
    }

    /**
     * 获得编码生成规则组成
     *
     * @param partId 编码生成规则组成的编号
     * @return CommonResult<AutoCodePartRespVO> 包含编码生成规则组成的响应结果
     */
    @GetMapping("/get")
    @Operation(summary = "获得编码生成规则组成")
    @Parameter(name = "partId", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-part:query')")
    public CommonResult<AutoCodePartRespVO> getAutoCodePart(@RequestParam("partId") Long partId)
    {
        AutoCodePartDO autoCodePart = autoCodePartService.getAutoCodePart(partId);
        return success(BeanUtils.toBean(autoCodePart, AutoCodePartRespVO.class));
    }

    /**
     * 获得编码生成规则组成分页
     *
     * @param pageReqVO 分页查询请求参数对象
     * @return CommonResult<PageResult < AutoCodePartRespVO>> 分页查询结果，包含编码生成规则组成信息
     */
    @GetMapping("/page")
    @Operation(summary = "获得编码生成规则组成分页")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-part:query')")
    public CommonResult<PageResult<AutoCodePartRespVO>> getAutoCodePartPage(@Valid AutoCodePartPageReqVO pageReqVO)
    {
        PageResult<AutoCodePartDO> pageResult = autoCodePartService.getAutoCodePartPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AutoCodePartRespVO.class));
    }

    /**
     * 导出编码生成规则组成 Excel
     *
     * @param pageReqVO 分页查询参数
     * @param response  HTTP响应对象
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出编码生成规则组成 Excel")
    @PreAuthorize("@ss.hasPermission('infra:auto-code-part:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAutoCodePartExcel(@Valid AutoCodePartPageReqVO pageReqVO, HttpServletResponse response) throws IOException
    {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AutoCodePartDO> list = autoCodePartService.getAutoCodePartPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "编码生成规则组成.xlsx", "数据", AutoCodePartRespVO.class, BeanUtils.toBean(list, AutoCodePartRespVO.class));
    }

}
