package cn.iocoder.yudao.module.oa.service.workreport;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;
import cn.iocoder.yudao.module.oa.controller.admin.workreport.vo.*;
import cn.iocoder.yudao.module.oa.convert.WorkReportConvert;
import cn.iocoder.yudao.module.oa.dal.dataobject.workreport.WorkReportDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;

import cn.iocoder.yudao.module.oa.dal.mysql.workreport.WorkReportMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.oa.enums.ErrorCodeConstants.*;

/**
 * 工作汇报 Service 实现类
 *
 * @author gnomeshgh
 */
@Service
@Validated
public class WorkReportServiceImpl implements WorkReportService {

    @Resource
    private WorkReportMapper workReportMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    @Override
    public Long saveWorkReport(WorkReportSaveReqVO createReqVO) {
        // 插入
        WorkReportDO workReport = WorkReportConvert.INSTANCE.convert(createReqVO);
        workReport.setStatus("draft");
        workReport.setCreatorName(SecurityFrameworkUtils.getLoginUserNickname());
        workReport.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        workReportMapper.insert(workReport);
        // 返回
        return workReport.getId();
    }

    @Override
    public Long submitWorkReport(WorkReportSaveReqVO saveReqVO) {
        WorkReportDO workReport;
        if (saveReqVO.getId() != null) {
            // 更新已有记录
            validateWorkReportExists(saveReqVO.getId());
            workReport = WorkReportConvert.INSTANCE.convert(saveReqVO);
        } else {
            // 新建
            workReport = WorkReportConvert.INSTANCE.convert(saveReqVO);
            workReport.setCreatorName(SecurityFrameworkUtils.getLoginUserNickname());
            workReport.setDeptId(SecurityFrameworkUtils.getLoginUserDeptId());
        }
        workReport.setStatus("submitted");
        workReportMapper.insertOrUpdate(workReport);
        // 返回
        return workReport.getId();
    }

    @Override
    public void updateWorkReport(WorkReportSaveReqVO updateReqVO) {
        // 校验存在
        validateWorkReportExists(updateReqVO.getId());
        // 更新
        WorkReportDO updateObj = WorkReportConvert.INSTANCE.convert(updateReqVO);
        workReportMapper.updateById(updateObj);
    }

    @Override
    public void deleteWorkReport(Long id) {
        // 校验存在
        validateWorkReportExists(id);
        // 删除
        workReportMapper.deleteById(id);
    }

    @Override
    public void deleteWorkReportListByIds(List<Long> ids) {
        workReportMapper.deleteByIds(ids);
    }

    private void validateWorkReportExists(Long id) {
        if (workReportMapper.selectById(id) == null) {
            throw exception(WORK_REPORT_NOT_EXISTS);
        }
    }

    @Override
    public WorkReportRespVO getWorkReport(Long id) {
        WorkReportDO workReport = workReportMapper.selectById(id);
        if (workReport == null) {
            throw exception(WORK_REPORT_NOT_EXISTS);
        }
        return WorkReportConvert.INSTANCE.convert(workReport);
    }

    @Override
    public PageResult<WorkReportRespVO> getMyReportPage(WorkReportPageReqVO pageReqVO) {
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<WorkReportDO> pageResult = workReportMapper.selectPage(pageReqVO,
                new LambdaQueryWrapperX<WorkReportDO>()
                        .eq(WorkReportDO::getCreator, String.valueOf(loginUserId))
                        .likeIfPresent(WorkReportDO::getTitle, pageReqVO.getTitle())
                        .eqIfPresent(WorkReportDO::getReportType, pageReqVO.getReportType())
                        .eqIfPresent(WorkReportDO::getStatus, pageReqVO.getStatus())
                        .betweenIfPresent(WorkReportDO::getCreateTime, pageReqVO.getCreateTime())
                        .orderByDesc(WorkReportDO::getId));
        return WorkReportConvert.INSTANCE.convertPage(pageResult);
    }

    @Override
    public PageResult<WorkReportRespVO> getSubordinateReportPage(WorkReportPageReqVO pageReqVO) {
        Long loginUserDeptId = SecurityFrameworkUtils.getLoginUserDeptId();

        // 获取下级部门
        Set<Long> deptIds = new HashSet<>();
        if (loginUserDeptId != null) {
            deptIds.add(loginUserDeptId);
            List<DeptRespDTO> childDeptList = deptApi.getChildDeptList(loginUserDeptId);
            if (CollUtil.isNotEmpty(childDeptList)) {
                deptIds.addAll(childDeptList.stream().map(DeptRespDTO::getId).collect(Collectors.toSet()));
            }
        }

        // 获取这些部门下的所有用户
        Set<Long> userIds = new HashSet<>();
        if (CollUtil.isNotEmpty(deptIds)) {
            List<AdminUserRespDTO> users = adminUserApi.getUserListByDeptIds(deptIds);
            if (CollUtil.isNotEmpty(users)) {
                userIds = users.stream().map(AdminUserRespDTO::getId).collect(Collectors.toSet());
            }
        }

        // 如果没有找到下级用户，返回空结果
        if (CollUtil.isEmpty(userIds)) {
            PageResult<WorkReportDO> emptyResult = new PageResult<>();
            emptyResult.setList(new ArrayList<>());
            emptyResult.setTotal(0L);
            return WorkReportConvert.INSTANCE.convertPage(emptyResult);
        }

        // 转换用户ID为字符串（BaseDO 的 creator 字段是 String 类型）
        Set<String> userIdStrings = userIds.stream().map(String::valueOf).collect(Collectors.toSet());

        // 查询这些用户的汇报
        PageResult<WorkReportDO> pageResult = workReportMapper.selectPage(pageReqVO,
                new LambdaQueryWrapperX<WorkReportDO>()
                        .in(WorkReportDO::getCreator, userIdStrings)
                        .likeIfPresent(WorkReportDO::getTitle, pageReqVO.getTitle())
                        .eqIfPresent(WorkReportDO::getReportType, pageReqVO.getReportType())
                        .eqIfPresent(WorkReportDO::getStatus, pageReqVO.getStatus())
                        .betweenIfPresent(WorkReportDO::getCreateTime, pageReqVO.getCreateTime())
                        .orderByDesc(WorkReportDO::getId));
        return WorkReportConvert.INSTANCE.convertPage(pageResult);
    }

}
