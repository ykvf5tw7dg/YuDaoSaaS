package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagPageReqVO;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagRespVO;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagUpdateReqVO;
import com.jyc.module.recruit.convert.JobTagConvert;
import com.jyc.module.recruit.dal.dataobject.JobTagDO;
import com.jyc.module.recruit.service.JobTagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 职位标签管理 Controller
 */
@Tag(name = "管理后台 - 职位标签")
@RestController
@RequestMapping("/recruit/job-tag")
@Validated
public class JobTagController {

    @Resource
    private JobTagService jobTagService;

    @PostMapping("/create")
    @Operation(summary = "创建职位标签")
    @PreAuthorize("@ss.hasPermission('recruit:job-tag:create')")
    public CommonResult<Long> createTag(@Valid @RequestBody JobTagCreateReqVO createReqVO) {
        return success(jobTagService.createTag(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新职位标签")
    @PreAuthorize("@ss.hasPermission('recruit:job-tag:update')")
    public CommonResult<Boolean> updateTag(@Valid @RequestBody JobTagUpdateReqVO updateReqVO) {
        jobTagService.updateTag(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除职位标签")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:job-tag:delete')")
    public CommonResult<Boolean> deleteTag(@RequestParam("id") Long id) {
        jobTagService.deleteTag(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得职位标签")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('recruit:job-tag:query')")
    public CommonResult<JobTagRespVO> getTag(@RequestParam("id") Long id) {
        JobTagDO tag = jobTagService.getTag(id);
        return success(JobTagConvert.INSTANCE.convert(tag));
    }

    @GetMapping("/list-all-simple")
    @Operation(summary = "获取职位标签精简信息列表", description = "只包含被开启的职位标签，主要用于前端的下拉选项")
    public CommonResult<List<JobTagRespVO>> getSimpleTagList() {
        // 获标签列表
        List<JobTagDO> list = jobTagService.getTagList();
        // 返回给前端
        return success(JobTagConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得职位标签列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('recruit:job-tag:query')")
    public CommonResult<List<JobTagRespVO>> getTagList(@RequestParam("ids") Collection<Long> ids) {
        List<JobTagDO> list = jobTagService.getTagList(ids);
        return success(JobTagConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得职位标签分页")
    @PreAuthorize("@ss.hasPermission('recruit:job-tag:query')")
    public CommonResult<PageResult<JobTagRespVO>> getTagPage(@Valid JobTagPageReqVO pageVO) {
        PageResult<JobTagDO> pageResult = jobTagService.getTagPage(pageVO);
        return success(new PageResult<>(JobTagConvert.INSTANCE.convertList(pageResult.getList()),
                pageResult.getTotal()));
    }
}