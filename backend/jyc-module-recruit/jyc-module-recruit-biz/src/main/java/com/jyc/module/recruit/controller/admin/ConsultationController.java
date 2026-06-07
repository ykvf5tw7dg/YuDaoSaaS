package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.ConsultationVO;
import com.jyc.module.recruit.service.ConsultationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 体验官咨询管理 Controller
 */
@Tag(name = "管理后台 - 体验官咨询管理")
@RestController
@RequestMapping("/recruit/consultation")
@Validated
public class ConsultationController {

    @Resource
    private ConsultationService consultationService;

    /**
     * 分页查询咨询记录
     */
    @GetMapping("/page")
    @Operation(summary = "分页查询咨询记录")
    @PreAuthorize("@ss.hasPermission('recruit:consultation:query')")
    public CommonResult<PageResult<ConsultationVO>> page(
            @Parameter(description = "页码", example = "1")
            @RequestParam(defaultValue = "1") Integer pageNo,
            @Parameter(description = "每页条数", example = "20")
            @RequestParam(defaultValue = "20") Integer pageSize,
            @Parameter(description = "状态筛选")
            @RequestParam(required = false) String status) {
        return success(consultationService.getConsultationPage(pageNo, pageSize, status));
    }

    /**
     * 标记已联系
     */
    @PutMapping("/{id}/contact")
    @Operation(summary = "标记已联系")
    @PreAuthorize("@ss.hasPermission('recruit:consultation:update')")
    public CommonResult<Boolean> markContacted(
            @Parameter(description = "咨询ID", required = true)
            @PathVariable Long id,
            @RequestBody Map<String, Object> body) {
        String contactTimeStr = (String) body.get("contactTime");
        String contactNote = (String) body.get("contactNote");

        LocalDateTime contactTime = null;
        if (contactTimeStr != null && !contactTimeStr.isEmpty()) {
            contactTime = LocalDateTime.parse(contactTimeStr);
        }

        consultationService.markContacted(id, contactTime, contactNote);
        return success(true);
    }
}
