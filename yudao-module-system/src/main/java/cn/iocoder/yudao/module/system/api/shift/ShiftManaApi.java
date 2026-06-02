package cn.iocoder.yudao.module.system.api.shift;

import java.util.List;

import cn.iocoder.yudao.module.system.api.shift.dto.ShiftRespDTO;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftSaveReqVO;


public interface ShiftManaApi {
	 /**
     * 保存班次信息
     *
     */
	Long createShift(ShiftSaveReqVO shiftDto);
	 /**
     * 更新班次信息
     *
     */
	void updateShift(ShiftSaveReqVO shiftDto);
	 /**
     * 删除班次信息
     *
     */
	void deleteShift(Long id);
	 /**
     * 获取班次信息
     *
     */
	ShiftRespDTO getShift(Long id);
	 /**
     * 获取班次信息
     *
     */
	List<ShiftRespDTO> getShiftList(ShiftRespDTO shiftDto);
}

