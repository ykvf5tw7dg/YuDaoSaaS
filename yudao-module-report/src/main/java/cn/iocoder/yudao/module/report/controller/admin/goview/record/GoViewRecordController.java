package cn.iocoder.yudao.module.report.controller.admin.goview.record;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordExecuteReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.data.vo.GoViewDataRespVO;
import cn.iocoder.yudao.module.report.convert.goview.record.GoViewRecordConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.record.GoViewRecordDO;
import cn.iocoder.yudao.module.report.service.goview.record.GoViewRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - GoView 数据集")
@RestController
@RequestMapping("/report/go-view/record")
@Validated
public class GoViewRecordController {

    @Resource
    private GoViewRecordService goViewRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建数据集")
    @PreAuthorize("@ss.hasPermission('report:go-view-record:create')")
    public CommonResult<Long> createRecord(@Valid @RequestBody GoViewRecordSaveReqVO reqVO) {
        return success(goViewRecordService.createRecord(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新数据集")
    @PreAuthorize("@ss.hasPermission('report:go-view-record:update')")
    public CommonResult<Boolean> updateRecord(@Valid @RequestBody GoViewRecordSaveReqVO reqVO) {
        goViewRecordService.updateRecord(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除数据集")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-record:delete')")
    public CommonResult<Boolean> deleteRecord(@RequestParam("id") Long id) {
        goViewRecordService.deleteRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得数据集")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('report:go-view-record:query')")
    public CommonResult<GoViewRecordRespVO> getRecord(@RequestParam("id") Long id) {
        GoViewRecordDO record = goViewRecordService.getRecord(id);
        return success(GoViewRecordConvert.INSTANCE.convert(record));
    }

    @GetMapping("/list")
    @Operation(summary = "获得数据集列表")
    @PreAuthorize("@ss.hasPermission('report:go-view-record:query')")
    public CommonResult<List<GoViewRecordRespVO>> getRecordList(
            @RequestParam(value = "workspaceId", required = false) Long workspaceId) {
        return success(GoViewRecordConvert.INSTANCE.convertList(goViewRecordService.getRecordList(workspaceId)));
    }

    @PostMapping("/execute")
    @Operation(summary = "执行数据集", description = "当前支持静态数据、SQL 和数据填报；其它类型由实时适配器处理")
    @PreAuthorize("@ss.hasPermission('report:go-view-record:execute')")
    public CommonResult<GoViewDataRespVO> executeRecord(@Valid @RequestBody GoViewRecordExecuteReqVO reqVO) {
        return success(goViewRecordService.executeRecord(reqVO));
    }
}
