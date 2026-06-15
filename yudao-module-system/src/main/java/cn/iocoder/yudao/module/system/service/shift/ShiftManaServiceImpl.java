package cn.iocoder.yudao.module.system.service.shift;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.enums.UserTypeEnum;
import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.validation.ValidationUtils;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.module.infra.api.config.ConfigApi;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.shift.vo.ShiftSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.shift.ShiftDO;
import cn.iocoder.yudao.module.system.dal.mysql.shift.ShiftMapper;

import com.google.common.annotations.VisibleForTesting;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.*;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.system.enums.LogRecordConstants.*;

@Service("shiftManaService")
@Slf4j
public class ShiftManaServiceImpl implements ShiftManaService {

	@Resource
	private ShiftMapper shiftMapper;

	@Override
	public Long createShift(ShiftSaveReqVO createReqVO) {
		// TODO Auto-generated method stub
		// 校验班次编码的唯一性
		long count = shiftMapper.selectCountBySchcode(createReqVO.getSchcode());
		if (count > 0) {
			ErrorCode SHIFT_SCHODE_‌DUPLICATE‌ = new ErrorCode(1_003_000_000, "编码已存在");
			throw exception(SHIFT_SCHODE_‌DUPLICATE‌);
		}
		ShiftDO shiftDO = BeanUtils.toBean(createReqVO, ShiftDO.class);
		shiftMapper.insert(shiftDO);
		return shiftDO.getShiftId();
	}

	@Override
	public void updateShift(ShiftSaveReqVO createReqVO) {
		// TODO Auto-generated method stub
		// 校验是否存在
		validateShiftExists(createReqVO.getShiftId());
		// 更新
		ShiftDO updateOjb = BeanUtils.toBean(createReqVO, ShiftDO.class);
		shiftMapper.updateById(updateOjb);
	}

	@Override
	public void deleteShift(Long id) {
		// TODO Auto-generated method stub
		// 校验是否存在
		validateShiftExists(id);

		// 删除
		shiftMapper.deleteById(id);
	}

	@Override
	public ShiftDO getShift(Long id) {
		// TODO Auto-generated method stub
		return shiftMapper.selectById(id);
	}

	@Override
	public PageResult<ShiftDO> getShiftPage(ShiftPageReqVO reqVO) {
		// TODO Auto-generated method stub

		// 分页查询
		return shiftMapper.selectPage(reqVO);
	}

	@Override
	public List<ShiftDO> getShiftlList() {
		return shiftMapper.selectList();
	}

	@VisibleForTesting
	void validateShiftExists(Long id) {
		if (id == null) {
			return;
		}
		if (shiftMapper.selectById(id) == null) {
			ErrorCode SHIFT_NOT_FOUND = new ErrorCode(1_003_000_000, "班次不存在");
			throw exception(SHIFT_NOT_FOUND);
		}
	}

	@Override
    @Transactional(rollbackFor = Exception.class)
	public void deleteShiftList(List<Long> ids) {
		// TODO Auto-generated method stub
		shiftMapper.deleteByIds(ids);

	}

}
