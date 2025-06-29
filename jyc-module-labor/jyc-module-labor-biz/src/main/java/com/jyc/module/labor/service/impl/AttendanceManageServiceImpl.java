package com.jyc.module.labor.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.jyc.module.labor.dal.dataobject.AttendanceDO;
import com.jyc.module.labor.dal.mysql.AttendanceMapper;
import com.jyc.module.labor.controller.admin.dto.request.AttendancePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.AttendanceSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.AttendanceResponse;
import com.jyc.module.labor.service.AttendanceManageService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.stream.Collectors;

@Service
@Validated
public class AttendanceManageServiceImpl implements AttendanceManageService {

    @Resource
    private AttendanceMapper attendanceMapper;

    @Override
    public Long createAttendance(AttendanceSaveRequest request) {
        AttendanceDO attendance = BeanUtils.toBean(request, AttendanceDO.class);
        attendanceMapper.insert(attendance);
        return attendance.getId();
    }

    @Override
    public void updateAttendance(AttendanceSaveRequest request) {
        AttendanceDO attendance = BeanUtils.toBean(request, AttendanceDO.class);
        attendanceMapper.updateById(attendance);
    }

    @Override
    public void deleteAttendance(Long id) {
        attendanceMapper.deleteById(id);
    }

    @Override
    public PageResult<AttendanceResponse> getAttendancePage(AttendancePageRequest request) {
        Page<AttendanceDO> page = new Page<>(request.getPageNo(), request.getPageSize());
        IPage<AttendanceDO> pageResult = attendanceMapper.selectPage(page, new LambdaQueryWrapper<AttendanceDO>()
            .eq(StrUtil.isNotBlank(request.getIdCardNumber()), AttendanceDO::getIdCardNumber, request.getIdCardNumber())
            .like(StrUtil.isNotBlank(request.getUsername()), AttendanceDO::getUsername, request.getUsername())
            .like(StrUtil.isNotBlank(request.getDispatchCompany()), AttendanceDO::getDispatchCompany, request.getDispatchCompany())
            .eq(StrUtil.isNotBlank(request.getAttendancePeriod()), AttendanceDO::getAttendancePeriod, request.getAttendancePeriod())
        );
        return new PageResult<>(
            pageResult.getRecords().stream()
                .map(attendance -> BeanUtils.toBean(attendance, AttendanceResponse.class)).collect(Collectors.toList()),
            pageResult.getTotal());
    }
}
