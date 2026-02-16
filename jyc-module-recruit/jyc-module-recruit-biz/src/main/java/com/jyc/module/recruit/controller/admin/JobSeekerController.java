package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.UserPageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.UserSendMessageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.JobSeekerWithResumeResponse;
import com.jyc.module.recruit.controller.admin.dto.response.UserResponse;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;
import com.jyc.module.recruit.service.JobSeekerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 求职者控制器
 */
@Tag(name = "管理后台 - 求职者管理")
@RestController
@RequestMapping("/recruit/user")
@Validated
public class JobSeekerController {
    
    @Resource
    private JobSeekerService jobSeekerService;
    
    /**
     * 获取所有求职者
     */
    @GetMapping("/list")
    @Operation(summary = "获取所有求职者")
    @PreAuthorize("@ss.hasPermission('recruit:user:query')")
    public CommonResult<PageResult<JobSeekerDO>> getUsers() {
        // 这里为了保持接口一致性，返回PageResult，但实际是获取所有
        List<JobSeekerDO> allUsers = jobSeekerService.getAllUsers();
        PageResult<JobSeekerDO> pageResult = new PageResult<>(allUsers, (long) allUsers.size());
        return success(pageResult);
    }
    
    /**
     * 分页查询求职者（包含简历信息）
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询求职者（包含简历信息）")
    @PreAuthorize("@ss.hasPermission('recruit:user:query')")
    public CommonResult<PageResult<JobSeekerWithResumeResponse>> getUsersPaginated(@Valid @RequestBody UserPageRequest request) {
        PageResult<JobSeekerWithResumeResponse> pageResult = jobSeekerService.getUsersPaginated(request);
        return success(pageResult);
    }
    
    /**
     * 根据ID获取求职者详情
     */
    @GetMapping("/get")
    @Operation(summary = "根据ID获取求职者详情")
    @PreAuthorize("@ss.hasPermission('recruit:user:query')")
    public CommonResult<JobSeekerDO> getUser(@RequestParam("id") Integer userId) {
        JobSeekerDO user = jobSeekerService.getUserById(userId);
        return success(user);
    }
    
    /**
     * 根据ID获取求职者详情（包含响应DTO）
     */
    @GetMapping("/{userId}/detail")
    @Operation(summary = "获取求职者详情（包含响应DTO）")
    @PreAuthorize("@ss.hasPermission('recruit:user:query')")
    public CommonResult<UserResponse> getUserDetail(@PathVariable Integer userId) {
        UserResponse userResponse = jobSeekerService.getUserDetail(userId);
        return success(userResponse);
    }
    
    /**
     * 发送消息给求职者
     */
    @PostMapping("/{userId}/send-message")
    @Operation(summary = "发送消息给求职者")
    @PreAuthorize("@ss.hasPermission('recruit:user:send-message')")
    public CommonResult<String> sendMessage(
            @PathVariable Integer userId,
            @Valid @RequestBody UserSendMessageRequest request) {
        
        // 确保请求中的用户ID与路径参数一致
        request.setUserId(userId);
        boolean success = jobSeekerService.sendMessage(request);
        if (success) {
            return CommonResult.success("消息发送成功");
        } else {
            return CommonResult.error(500, "消息发送失败");
        }
    }
    
    /**
     * 启用求职者
     */
    @PutMapping("/{userId}/enable")
    @Operation(summary = "启用求职者")
    @PreAuthorize("@ss.hasPermission('recruit:user:update')")
    public CommonResult<String> enableUser(@PathVariable Integer userId) {
        boolean success = jobSeekerService.enableUser(userId);
        if (success) {
            return CommonResult.success("启用成功");
        } else {
            return CommonResult.error(500, "启用失败");
        }
    }
    
    /**
     * 禁用求职者
     */
    @PutMapping("/{userId}/disable")
    @Operation(summary = "禁用求职者")
    @PreAuthorize("@ss.hasPermission('recruit:user:update')")
    public CommonResult<String> disableUser(@PathVariable Integer userId) {
        boolean success = jobSeekerService.disableUser(userId);
        if (success) {
            return CommonResult.success("禁用成功");
        } else {
            return CommonResult.error(500, "禁用失败");
        }
    }
}
