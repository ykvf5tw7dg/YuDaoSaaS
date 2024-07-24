package com.jyc.module.pms.controller.admin;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.number.NumberUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.ip.core.utils.AreaUtils;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import com.jyc.module.pms.controller.admin.dto.request.ProjectPageRequest;
import com.jyc.module.pms.controller.admin.dto.request.ProjectSaveRequest;
import com.jyc.module.pms.controller.admin.dto.response.ProjectResponse;
import com.jyc.module.pms.dal.dataobject.PmsProjectDO;
import com.jyc.module.pms.service.ProjectManageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertListByFlatMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "项目管理 - 项目")
@RestController
@RequestMapping("/pms/project")
@Validated
public class ProjectManageController {
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;
    @Resource
    ProjectManageService projectManageService;

    @PostMapping("/create")
    @Operation(summary = "创建项目")
    @PreAuthorize("@ss.hasPermission('pms:project:create')")
    public CommonResult<Long> create(@Valid @RequestBody ProjectSaveRequest request) {
        return success(projectManageService.createProject(request));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目分页")
    @PreAuthorize("@ss.hasPermission('pms:project:query')")
    public CommonResult<PageResult<ProjectResponse>> getCluePage(@Valid ProjectPageRequest request) {
        PageResult<PmsProjectDO> pageResult = projectManageService.getProjectPage(request, getLoginUserId());
        return success(new PageResult<>(buildProjectDetailList(pageResult.getList()), pageResult.getTotal()));
    }
    private List<ProjectResponse> buildProjectDetailList(List<PmsProjectDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1.1 获取客户列表
//        Map<Long,PmsProjectDO > customerMap = customerService.getCustomerMap(
//                convertSet(list, CrmClueDO::getCustomerId));
        // 1.2 获取创建人、负责人列表
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertListByFlatMap(list,
                contact -> Stream.of(NumberUtils.parseLong(contact.getCreator()), contact.getLeaderId())));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        // 2. 转换成 VO
        return BeanUtils.toBean(list, ProjectResponse.class, project -> {
//            project.setAreaName(AreaUtils.format(project.getAreaId()));
            // 2.1 设置客户名称
//            MapUtils.findAndThen(customerMap, project.getCustomerId(), customer -> project.setCustomerName(customer.getName()));
            // 2.2 设置创建人、负责人名称
            MapUtils.findAndThen(userMap, NumberUtils.parseLong(project.getCreator()),
                    user -> project.setCreatorName(user.getNickname()));
            MapUtils.findAndThen(userMap, project.getLeaderId(), user -> {
                project.setLeaderName(user.getNickname());
                MapUtils.findAndThen(deptMap, user.getDeptId(), dept -> project.setLeaderDeptName(dept.getName()));
            });
        });
    }
}
