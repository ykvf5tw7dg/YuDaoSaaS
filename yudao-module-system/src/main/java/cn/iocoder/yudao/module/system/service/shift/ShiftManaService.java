package cn.iocoder.yudao.module.system.service.shift;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftSaveReqVO;
 import cn.iocoder.yudao.module.system.dal.dataobject.shift.ShiftDO;
import cn.iocoder.yudao.module.system.dal.dataobject.sms.SmsChannelDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface ShiftManaService {
	/**
     * 保存班次信息
     *
     */
	Long createShift(@Valid ShiftSaveReqVO createReqVO);
	 /**
     * 更新班次信息
     *
     */
	void updateShift(@Valid ShiftSaveReqVO createReqVO);
	 /**
     * 删除班次信息
     *
     */
	void deleteShift(Long id);
	
	/**
     * 批量删除用户
     *
     * @param ids 用户编号数组
     */
    void deleteShiftList(List<Long> ids); 
	 /**
     * 获取班次信息
     *
     */
	ShiftDO getShift(Long id);
	 /**
     * 获取分页列表
     *
     */
	PageResult<ShiftDO> getShiftPage(ShiftPageReqVO reqVO);
	List<ShiftDO> getShiftlList();
}
