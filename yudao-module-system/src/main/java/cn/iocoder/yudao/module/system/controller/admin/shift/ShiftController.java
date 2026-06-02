package cn.iocoder.yudao.module.system.controller.admin.shift;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftRespVO;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.shift.ShiftDO;
import cn.iocoder.yudao.module.system.service.shift.ShiftManaService;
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

@Tag(name = "管理后台 - 班次")
@RestController
@RequestMapping("/system/shift")
@Validated
public class ShiftController {
	@Resource
	private ShiftManaService shiftService;

	@PostMapping("/create")
	@Operation(summary = "新增班次")
	@PreAuthorize("@ss.hasPermission('system:shift:create')")
	public CommonResult<Long> createShift(@Valid @RequestBody ShiftSaveReqVO createReqVO) {
		Long shiftId = shiftService.createShift(createReqVO);
		return success(shiftId);
	}

	@PutMapping("update")
	@Operation(summary = "修改班次")
	@PreAuthorize("@ss.hasPermission('system:shift:update')")
	public CommonResult<Boolean> updateUser(@Valid @RequestBody ShiftSaveReqVO reqVO) {
		shiftService.updateShift(reqVO);
		return success(true);
	}

	@DeleteMapping("/delete")
	@Operation(summary = "删除班次")
	@Parameter(name = "id", description = "id", required = true, example = "1024")
	@PreAuthorize("@ss.hasPermission('system:shift:delete')")
	public CommonResult<Boolean> deleteUser(@RequestParam("id") Long id) {
		shiftService.deleteShift(id);
		return success(true);
	}

	@DeleteMapping("/delete-list")
	@Parameter(name = "ids", description = "编号列表", required = true)
	@Operation(summary = "批量删除班次")
	@PreAuthorize("@ss.hasPermission('system:shift:delete')")
	public CommonResult<Boolean> deleteUserList(@RequestParam("ids") List<Long> ids) {
		shiftService.deleteShiftList(ids);
		return success(true);
	}

	@GetMapping(value = "/get")
	@Operation(summary = "获得班次信息")
	@Parameter(name = "id", description = "id", required = true, example = "1024")
	@PreAuthorize("@ss.hasPermission('system:shift:query')")
	public CommonResult<ShiftRespVO> getPost(@RequestParam("id") Long id) {
		ShiftDO post = shiftService.getShift(id);
		return success(BeanUtils.toBean(post, ShiftRespVO.class));
	}

	@GetMapping("/page")
	@Operation(summary = "获得班次分页列表")
	@PreAuthorize("@ss.hasPermission('system:shift:query')")
	public CommonResult<PageResult<ShiftRespVO>> getUserPage(@Valid ShiftPageReqVO pageReqVO) {
		// 获得分页列表
		PageResult<ShiftDO> pageResult = shiftService.getShiftPage(pageReqVO);
		return success(BeanUtils.toBean(pageResult, ShiftRespVO.class));

	}
}
