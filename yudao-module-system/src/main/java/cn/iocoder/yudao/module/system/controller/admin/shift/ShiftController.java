package cn.iocoder.yudao.module.system.controller.admin.shift;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.servlet.ServletUtils;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftRespVO;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.shift.ShiftDO;
import cn.iocoder.yudao.module.system.service.shift.ShiftManaService;
import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;


import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 班次")
@RestController
@RequestMapping("/system/shift")
public class ShiftController {
	@Resource
	private ShiftManaService shiftService;

	@PostMapping("/create")
  //  @PermitAll
 //   @TenantIgnore
	@Operation(summary = "新增班次",description = "接收JSON格式的班次信息进行创建")
//("@ss.hasPermission('system:shift:create')")
//	public CommonResult<Long> createShift(HttpServletRequest request) {

	public CommonResult<Long> createShift(@RequestBody ShiftSaveReqVO createReqVO){
		/*String text = ServletUtils.getBody(request);
		JSONObject obj =  JSONObject.parseObject(text);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		SimpleDateFormat sdf01 = new SimpleDateFormat("HH:mm:ss");
		ShiftSaveReqVO createReqVO = new ShiftSaveReqVO();
		createReqVO.setSchcode(obj.getString("schcode"));
		createReqVO.setShiftName(obj.getString("shiftName"));
		String workCalcUnit = obj.getString("workCalcUnit");
		createReqVO.setWorkCalcUnit(workCalcUnit.charAt(0));
		createReqVO.setShiftType(obj.getString("shiftType"));
		createReqVO.setStandardWorkMins(Integer.parseInt(obj.getString("standardWorkMins")));
		createReqVO.setForcedOtMins(Integer.parseInt(obj.getString("forcedOtMins")));
		createReqVO.setIsCrossDay(Integer.parseInt(obj.getString("isCrossDay")));
		createReqVO.setAllowEarlyMinutes(Integer.parseInt(obj.getString("allowEarlyMinutes")));
		createReqVO.setMealRulesJson(obj.getString("mealRulesJson"));
		createReqVO.setWelGiftMins(Integer.parseInt(obj.getString("welGiftMins")));
		createReqVO.setIsDeepNight(Integer.parseInt(obj.getString("isDeepNight")));
		createReqVO.setNightSubsidy(Double.parseDouble(obj.getString("nightSubsidy")));
		createReqVO.setMealSubsidyCount(Double.parseDouble(obj.getString("mealSubsidyCount")));
		createReqVO.setIgnoreMidPunch(Integer.parseInt(obj.getString("ignoreMidPunch")));
		createReqVO.setRoundMinutes(Integer.parseInt(obj.getString("roundMinutes")));
		createReqVO.setAttOrgCode(obj.getString("attOrgCode"));
		createReqVO.setSortOrder(Integer.parseInt(obj.getString("sortOrder")));
		createReqVO.setCreator(obj.getString("createUser"));
		try{
			Date startTime = sdf.parse(obj.getString("startTime"));
			createReqVO.setStartTime(new Time(startTime.getTime()));
			Date flexibleStart = sdf.parse(obj.getString("flexibleStart"));
			createReqVO.setFlexibleStart(new Time(flexibleStart.getTime()));
			Date endTime = sdf.parse(obj.getString("endTime"));
			createReqVO.setEndTime (new Time(endTime.getTime()));
			Date flexibleEnd = sdf.parse(obj.getString("flexibleEnd"));
			createReqVO.setFlexibleEnd(new Time(flexibleEnd.getTime()));
			Date otStartTime = sdf01.parse(obj.getString("otStartTime"));
			createReqVO.setOtStartTime (new Time(otStartTime.getTime()));
			Date halfDaySplitStart = sdf01.parse(obj.getString("halfDaySplitStart"));
			createReqVO.setHalfDaySplitStart (new Time(halfDaySplitStart.getTime()));
			Date halfDaySplitEnd = sdf01.parse(obj.getString("halfDaySplitEnd"));
			createReqVO.setHalfDaySplitEnd (new Time(halfDaySplitEnd.getTime()));

		} catch (Exception e) {
			e.printStackTrace();
		} */
		Long shiftId = shiftService.createShift(createReqVO);
		return success(shiftId);
	}

	@PostMapping("update")
 	@Operation(summary = "更新班次",description = "接收JSON格式的班次信息进行更新")
 //	@PermitAll
 //	@TenantIgnore
 //	public CommonResult<Boolean> updateShift(HttpServletRequest request) {
	public CommonResult<Boolean> updateShift(@RequestBody ShiftSaveReqVO createReqVO){
		/*String text = ServletUtils.getBody(request);
		JSONObject obj =  JSONObject.parseObject(text);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		SimpleDateFormat sdf01 = new SimpleDateFormat("HH:mm:ss");

		ShiftSaveReqVO createReqVO = new ShiftSaveReqVO();
		createReqVO.setShiftId(Long.parseLong(obj.getString("shiftId")));
	 	createReqVO.setSchcode(obj.getString("schcode"));
		createReqVO.setShiftName(obj.getString("shiftName"));
		String workCalcUnit = obj.getString("workCalcUnit");
		createReqVO.setWorkCalcUnit(workCalcUnit.charAt(0));
		createReqVO.setShiftType(obj.getString("shiftType"));
		createReqVO.setStandardWorkMins(Integer.parseInt(obj.getString("standardWorkMins")));
		createReqVO.setForcedOtMins(Integer.parseInt(obj.getString("forcedOtMins")));
		createReqVO.setIsCrossDay(Integer.parseInt(obj.getString("isCrossDay")));
		createReqVO.setAllowEarlyMinutes(Integer.parseInt(obj.getString("allowEarlyMinutes")));
		createReqVO.setMealRulesJson(obj.getString("mealRulesJson"));
		createReqVO.setWelGiftMins(Integer.parseInt(obj.getString("welGiftMins")));
		createReqVO.setIsDeepNight(Integer.parseInt(obj.getString("isDeepNight")));
		createReqVO.setNightSubsidy(Double.parseDouble(obj.getString("nightSubsidy")));
		createReqVO.setMealSubsidyCount(Double.parseDouble(obj.getString("mealSubsidyCount")));
		createReqVO.setIgnoreMidPunch(Integer.parseInt(obj.getString("ignoreMidPunch")));
		createReqVO.setRoundMinutes(Integer.parseInt(obj.getString("roundMinutes")));
		createReqVO.setAttOrgCode(obj.getString("attOrgCode"));
		createReqVO.setSortOrder(Integer.parseInt(obj.getString("sortOrder")));
		createReqVO.setUpdater(obj.getString("createUser"));
		try{
			Date startTime = sdf.parse(obj.getString("startTime"));
			createReqVO.setStartTime(new Time(startTime.getTime()));
			Date flexibleStart = sdf.parse(obj.getString("flexibleStart"));
			createReqVO.setFlexibleStart(new Time(flexibleStart.getTime()));
			Date endTime = sdf.parse(obj.getString("endTime"));
			createReqVO.setEndTime (new Time(endTime.getTime()));
			Date flexibleEnd = sdf.parse(obj.getString("flexibleEnd"));
			createReqVO.setFlexibleEnd(new Time(flexibleEnd.getTime()));
			Date otStartTime = sdf01.parse(obj.getString("otStartTime"));
			createReqVO.setOtStartTime (new Time(otStartTime.getTime()));
			Date halfDaySplitStart = sdf01.parse(obj.getString("halfDaySplitStart"));
			createReqVO.setHalfDaySplitStart (new Time(halfDaySplitStart.getTime()));
			Date halfDaySplitEnd = sdf01.parse(obj.getString("halfDaySplitEnd"));
			createReqVO.setHalfDaySplitEnd (new Time(halfDaySplitEnd.getTime()));

		} catch (Exception e) {
			e.printStackTrace();
		}*/

		shiftService.updateShift(createReqVO);
		return success(true);
	}


	@DeleteMapping("/delete")
	@Operation(summary = "删除班次")
	@Parameter(name = "id", description = "id", required = true)
//   @PermitAll
//	@TenantIgnore
	public CommonResult<Boolean> deleteShift(@RequestParam("id") Long id) {
		shiftService.deleteShift(id);
		return success(true);
	}

	@DeleteMapping("/delete-list")
	@Parameter(name = "ids", description = "id列表", required = true)
	@Operation(summary = "批量删除班次")
//	@PreAuthorize("@ss.hasPermission('system:shift:delete')")
//	@PermitAll
//	@TenantIgnore
	public CommonResult<Boolean> deleteShiftList(@RequestParam("ids") List<Long> ids) {
		shiftService.deleteShiftList(ids);
		return success(true);
	}

	@GetMapping(value = "/get")
	@Operation(summary = "获得班次信息")
	@Parameter(name = "id", description = "id", required = true, example = "1024")
//   @PermitAll
//	@TenantIgnore
	public CommonResult<ShiftSaveReqVO> getShift(@RequestParam("id") Long id) {
		ShiftDO post = shiftService.getShift(id);
		return success(BeanUtils.toBean(post, ShiftSaveReqVO.class));
	}

	@GetMapping("/page")
	@Operation(summary = "班次分页列表")
	//@PreAuthorize("@ss.hasPermission('system:shift:query')")
//	@PermitAll
//	@TenantIgnore
	public CommonResult<PageResult<ShiftSaveReqVO>> getShiftPage(@Valid ShiftPageReqVO pageReqVO) {
		// 获得分页列表
		PageResult<ShiftDO> pageResult = shiftService.getShiftPage(pageReqVO);
		return success(BeanUtils.toBean(pageResult, ShiftSaveReqVO.class));

	}

	@GetMapping("/getList")
//	@PermitAll
//	@TenantIgnore
	public CommonResult<List<ShiftRespVO>> getShiftList() {
		List<ShiftDO> list = shiftService.getShiftlList();
 		list.sort(Comparator.comparing(ShiftDO::getShiftId));
		return success(BeanUtils.toBean(list, ShiftRespVO.class));
	}

	@PostMapping("/test")
 	@PermitAll
 	@TenantIgnore
	public String createShift01(@RequestBody ShiftSaveReqVO request) {
		String abc = request.getSchcode();
		return null;
	}
}
