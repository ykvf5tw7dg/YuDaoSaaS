package cn.iocoder.yudao.module.system.api.shift;

import java.util.List;

import cn.iocoder.yudao.module.system.shift.dto.ShiftRespDTO;

public interface ShiftManaApi {
	 /**
     * 保存班次信息
     *
     */
	int saveShift(ShiftRespDTO shiftDto);
	 /**
     * 更新班次信息
     *
     */
	int editShift(ShiftRespDTO shiftDto);
	 /**
     * 删除班次信息
     *
     */
	int deleteShift(Long id);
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
public interface ShiftManaApi {

}
