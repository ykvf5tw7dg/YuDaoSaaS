package cn.iocoder.yudao.module.hrm.service.employee.employment;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeChangeRecordCreateReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.employment.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.employment.HrmEmployeeChangeRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.module.hrm.enums.employee.employment.HrmEmployeeChangeTypeEnum.*;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.getDayBeginTime;
import static java.util.Arrays.asList;

/**
 * HRM 员工异动记录 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeChangeRecordServiceImpl implements HrmEmployeeChangeRecordService {

    @Resource
    private HrmEmployeeChangeRecordMapper changeRecordMapper;

    @Override
    public void createEmployeeChangeRecord(HrmEmployeeChangeRecordCreateReqVO createReqVO) {
        // 转正、调岗、晋升、降级和转全职按自然日生效；再入职保留实际入职时间
        if (!REHIRE.getType().equals(createReqVO.getType())) {
            createReqVO.setEffectTime(getDayBeginTime(createReqVO.getEffectTime()));
        }
        changeRecordMapper.insert(BeanUtils.toBean(createReqVO, HrmEmployeeChangeRecordDO.class));
    }

    @Override
    public List<HrmEmployeeChangeRecordDO> getEmployeeChangeRecordListByEmployeeId(Long employeeId) {
        return changeRecordMapper.selectListByEmployeeId(employeeId);
    }

    @Override
    public List<HrmEmployeeChangeRecordDO> getEmployeeChangeRecordListByEffectTime(LocalDate effectTime) {
        return changeRecordMapper.selectListByEffectTimeAndTypeIn(effectTime, asList(
                REGULAR.getType(), TRANSFER.getType(), PROMOTION.getType(), DEMOTION.getType(), FULL_TIME.getType()));
    }

    @Override
    public List<HrmEmployeeChangeRecordDO> getEmployeeChangeRecordListByEmployeeIdsAndEffectTimeBetween(
            Collection<Long> employeeIds, LocalDateTime[] effectTimes) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return changeRecordMapper.selectListByEmployeeIdsAndEffectTimeBetween(
                employeeIds, effectTimes);
    }

}
