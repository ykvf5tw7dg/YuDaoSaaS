package cn.iocoder.yudao.module.system.api.shift;

import java.util.List;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.api.shift.dto.ShiftRespDTO;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.shift.ShiftDO;
import cn.iocoder.yudao.module.system.service.shift.ShiftManaService;

public class ShiftManaApiImpl implements ShiftManaApi {
	@Resource
	private ShiftManaService shiftManaService;

	@Override
	public Long createShift(ShiftSaveReqVO shiftDto) {
		// TODO Auto-generated method stub
		return shiftManaService.createShift(shiftDto);
	}

	@Override
	public void updateShift(ShiftSaveReqVO shiftDto) {
		// TODO Auto-generated method stub
		shiftManaService.updateShift(shiftDto);
	}

	@Override
	public void deleteShift(Long id) {
		// TODO Auto-generated method stub
		shiftManaService.deleteShift(id);
	}

	@Override
	public ShiftRespDTO getShift(Long id) {
		// TODO Auto-generated method stub
		  ShiftDO shift = shiftManaService.getShift(id);
		  return BeanUtils.toBean(shift, ShiftRespDTO.class);
	}

	@Override
	public List<ShiftRespDTO> getShiftList(ShiftRespDTO shiftDto) {
		// TODO Auto-generated method stub
		return null;
	}
