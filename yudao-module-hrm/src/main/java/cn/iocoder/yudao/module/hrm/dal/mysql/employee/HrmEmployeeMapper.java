package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.ArrayUtils;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils;
import cn.iocoder.yudao.framework.common.util.object.PageUtils;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeContractDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeBirthdayTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeSurveyTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTodoTypeEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.ADDRESS;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.AGE;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.BIRTHDAY;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.BIRTHDAY_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.COUNTRY;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.DATE_OF_BIRTH;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.EMAIL;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.NAME;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.HIGHEST_EDUCATION;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.ID_NUMBER;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.ID_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.MOBILE;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.NATION;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.NATIVE_PLACE;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.SEX;

import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum.LEFT;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum.PENDING_ENTRY;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum.PENDING_LEAVE;

@Mapper
public interface HrmEmployeeMapper extends BaseMapperX<HrmEmployeeDO> {

    default PageResult<HrmEmployeeDO> selectPage(HrmEmployeePageReqVO reqVO) {
        MPJLambdaWrapperX<HrmEmployeeDO> query = buildQueryWrapper(reqVO);
        appendStatusCategory(query, reqVO);
        appendSurveyType(query, reqVO);
        appendTodoType(query, reqVO);
        PageUtils.buildDefaultSortingField(reqVO, HrmEmployeeDO::getId);
        return selectPage(reqVO, query);
    }

    default List<HrmEmployeeDO> selectList(HrmEmployeePageReqVO reqVO) {
        MPJLambdaWrapperX<HrmEmployeeDO> query = buildQueryWrapper(reqVO);
        appendStatusCategory(query, reqVO);
        appendSurveyType(query, reqVO);
        appendTodoType(query, reqVO);
        return selectList(query.orderByDesc(HrmEmployeeDO::getId));
    }

    default HrmEmployeeDO selectByJobNumber(String jobNumber) {
        return selectOne(HrmEmployeeDO::getJobNumber, jobNumber);
    }

    default List<HrmEmployeeDO> selectListByEntryStatus(Collection<Integer> entryStatuses) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .in(HrmEmployeeDO::getEntryStatus, entryStatuses)
                .orderByDesc(HrmEmployeeDO::getId));
    }

    default List<HrmEmployeeDO> selectListByDeptIds(Collection<Long> deptIds) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .in(HrmEmployeeDO::getDeptId, deptIds)
                .orderByDesc(HrmEmployeeDO::getId));
    }

    default List<HrmEmployeeDO> selectListByLeaderEmployeeId(Long leaderEmployeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getLeaderEmployeeId, leaderEmployeeId)
                .orderByAsc(HrmEmployeeDO::getName)
                .orderByDesc(HrmEmployeeDO::getId));
    }

    default HrmEmployeeDO selectByUserId(Long userId) {
        return selectOne(HrmEmployeeDO::getUserId, userId);
    }

    default HrmEmployeeDO selectByMobile(String mobile) {
        return selectOne(HrmEmployeeDO::getMobile, mobile);
    }

    default HrmEmployeeDO selectByCandidateId(Long candidateId) {
        return selectOne(HrmEmployeeDO::getCandidateId, candidateId);
    }

    default List<HrmEmployeeDO> selectListByCandidateIds(Collection<Long> candidateIds) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .in(HrmEmployeeDO::getCandidateId, candidateIds));
    }

    @SuppressWarnings("UnusedReturnValue")
    default int updateChannelIdByChannelId(Long channelId, Long newChannelId) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getChannelId, channelId)
                .set(HrmEmployeeDO::getChannelId, newChannelId));
    }

    @SuppressWarnings("UnusedReturnValue")
    default int updateLeaveDateById(Long id, LocalDateTime leaveDate) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, id)
                .set(HrmEmployeeDO::getLeaveDate, leaveDate));
    }

    @SuppressWarnings("UnusedReturnValue")
    default int updatePositionById(Long id, Long deptId, String postName, String postLevel,
                                   String workAddress, Long leaderEmployeeId) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, id)
                .set(HrmEmployeeDO::getDeptId, deptId)
                .set(HrmEmployeeDO::getPostName, postName)
                .set(HrmEmployeeDO::getPostLevel, postLevel)
                .set(HrmEmployeeDO::getWorkAddress, workAddress)
                .set(HrmEmployeeDO::getLeaderEmployeeId, leaderEmployeeId));
    }

    @SuppressWarnings("UnusedReturnValue")
    default int updateForEntryById(HrmEmployeeDO updateObj) {
        return update(updateObj, new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, updateObj.getId())
                .set(updateObj.getDeptId() == null, HrmEmployeeDO::getDeptId, null)
                .set(updateObj.getPostName() == null, HrmEmployeeDO::getPostName, null)
                .set(updateObj.getPostLevel() == null, HrmEmployeeDO::getPostLevel, null)
                .set(updateObj.getWorkAddress() == null, HrmEmployeeDO::getWorkAddress, null)
                .set(updateObj.getLeaderEmployeeId() == null, HrmEmployeeDO::getLeaderEmployeeId, null)
                .set(updateObj.getRegularDate() == null, HrmEmployeeDO::getRegularDate, null)
                .set(HrmEmployeeDO::getLeaveDate, null));
    }

    @SuppressWarnings("UnusedReturnValue")
    default int updateProfile(HrmEmployeeDO updateObj, Set<String> updateFields) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .set(updateFields.contains(NAME.getName()), HrmEmployeeDO::getName, updateObj.getName())
                .set(updateFields.contains(MOBILE.getName()), HrmEmployeeDO::getMobile, updateObj.getMobile())
                .set(updateFields.contains(COUNTRY.getName()), HrmEmployeeDO::getCountry, updateObj.getCountry())
                .set(updateFields.contains(NATION.getName()), HrmEmployeeDO::getNation, updateObj.getNation())
                .set(updateFields.contains(ID_TYPE.getName()), HrmEmployeeDO::getIdType, updateObj.getIdType())
                .set(updateFields.contains(ID_NUMBER.getName()), HrmEmployeeDO::getIdNumber, updateObj.getIdNumber())
                .set(updateFields.contains(SEX.getName()), HrmEmployeeDO::getSex, updateObj.getSex())
                .set(updateFields.contains(EMAIL.getName()), HrmEmployeeDO::getEmail, updateObj.getEmail())
                .set(updateFields.contains(NATIVE_PLACE.getName()), HrmEmployeeDO::getNativePlace, updateObj.getNativePlace())
                .set(updateFields.contains(DATE_OF_BIRTH.getName()), HrmEmployeeDO::getDateOfBirth, updateObj.getDateOfBirth())
                .set(updateFields.contains(BIRTHDAY_TYPE.getName()), HrmEmployeeDO::getBirthdayType, updateObj.getBirthdayType())
                .set(updateFields.contains(BIRTHDAY.getName()), HrmEmployeeDO::getBirthday, updateObj.getBirthday())
                .set(updateFields.contains(AGE.getName()), HrmEmployeeDO::getAge, updateObj.getAge())
                .set(updateFields.contains(ADDRESS.getName()), HrmEmployeeDO::getAddress, updateObj.getAddress())
                .set(updateFields.contains(HIGHEST_EDUCATION.getName()), HrmEmployeeDO::getHighestEducation, updateObj.getHighestEducation())
                .eq(HrmEmployeeDO::getId, updateObj.getId()));
    }

    default List<Map<String, Object>> selectCountListByStatus(HrmEmployeePageReqVO reqVO) {
        MPJLambdaWrapperX<HrmEmployeeDO> query = buildQueryWrapper(reqVO);
        appendSurveyType(query, reqVO);
        appendTodoType(query, reqVO);
        return selectMaps(query.selectAs(HrmEmployeeDO::getStatus, "status")
                .selectAs(HrmEmployeeDO::getEntryStatus, "entryStatus")
                .selectFunc("COUNT(DISTINCT %s)",
                        arg -> arg.accept(HrmEmployeeDO::getId), "count")
                .groupBy(HrmEmployeeDO::getStatus, HrmEmployeeDO::getEntryStatus));
    }

    default List<Map<String, Object>> selectCountListByDeptIdAndType(Collection<Integer> entryStatuses) {
        return selectMaps(new MPJLambdaWrapperX<HrmEmployeeDO>()
                .selectAs(HrmEmployeeDO::getDeptId, "deptId")
                .selectAs(HrmEmployeeDO::getType, "type")
                .selectCount(HrmEmployeeDO::getId, "count")
                .in(HrmEmployeeDO::getEntryStatus, entryStatuses)
                .groupBy(HrmEmployeeDO::getDeptId, HrmEmployeeDO::getType));
    }

    default Long selectCountBySurveyType(Integer surveyType) {
        HrmEmployeePageReqVO reqVO = new HrmEmployeePageReqVO();
        reqVO.setSurveyType(surveyType);
        return selectCountListByStatus(reqVO).stream()
                .mapToLong(item -> ((Number) item.get("count")).longValue())
                .sum();
    }

    default List<HrmEmployeeDO> selectListByRegularDate(LocalDate regularDate) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .ge(HrmEmployeeDO::getRegularDate, LocalDateTimeUtils.getDayBeginTime(regularDate))
                .le(HrmEmployeeDO::getRegularDate, LocalDateTimeUtils.getDayEndTime(regularDate))
                .ne(HrmEmployeeDO::getStatus, HrmEmployeeStatusEnum.REGULAR.getStatus())
                .orderByDesc(HrmEmployeeDO::getId));
    }

    // TODO DONE @AI：补充员工状态筛选规则说明。
    /**
     * 追加员工状态筛选条件。状态页签包含入职状态与员工状态的组合语义；
     * 未选择页签时，使用请求中的原始入职状态和员工状态条件。
     */
    private void appendStatusCategory(MPJLambdaWrapperX<HrmEmployeeDO> queryWrapper, HrmEmployeePageReqVO reqVO) {
        Integer statusCategory = reqVO.getStatusCategory();
        if (statusCategory == null) {
            queryWrapper.eqIfPresent(HrmEmployeeDO::getEntryStatus, reqVO.getEntryStatus())
                    .eqIfPresent(HrmEmployeeDO::getStatus, reqVO.getStatus());
            return;
        }
        HrmEmployeeStatusTabEnum statusTab = HrmEmployeeStatusTabEnum.valueOf(statusCategory);
        if (HrmEmployeeStatusTabEnum.ACTIVE == statusTab) {
            queryWrapper.in(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.ACTIVE_STATUSES);
        } else if (HrmEmployeeStatusTabEnum.FULL_TIME == statusTab) {
            queryWrapper.in(HrmEmployeeDO::getStatus, HrmEmployeeStatusEnum.FULL_TIME_STATUSES)
                    .in(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.ACTIVE_STATUSES);
        } else if (HrmEmployeeStatusTabEnum.PENDING_ENTRY == statusTab) {
            queryWrapper.eq(HrmEmployeeDO::getEntryStatus, PENDING_ENTRY.getStatus());
        } else if (HrmEmployeeStatusTabEnum.PENDING_LEAVE == statusTab) {
            queryWrapper.eq(HrmEmployeeDO::getEntryStatus, PENDING_LEAVE.getStatus());
        } else if (HrmEmployeeStatusTabEnum.LEFT == statusTab) {
            queryWrapper.eq(HrmEmployeeDO::getEntryStatus, LEFT.getStatus());
        } else {
            queryWrapper.eq(HrmEmployeeDO::getStatus, statusCategory)
                    .in(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.ACTIVE_STATUSES);
        }
    }

    // TODO DONE @AI：补充员工待办筛选规则说明。
    /**
     * 追加当月员工待办筛选条件。
     */
    private void appendTodoType(MPJLambdaWrapperX<HrmEmployeeDO> query, HrmEmployeePageReqVO reqVO) {
        Integer todoType = reqVO.getTodoType();
        if (todoType == null) {
            return;
        }
        LocalDate monthStartDate = LocalDate.now().withDayOfMonth(1);
        LocalDateTime monthBeginTime = monthStartDate.atStartOfDay();
        LocalDateTime nextMonthBeginTime = monthStartDate.plusMonths(1).atStartOfDay();
        if (HrmEmployeeTodoTypeEnum.PENDING_LEAVE.getType().equals(todoType)) {
            query.ge(HrmEmployeeDO::getLeaveDate, monthBeginTime)
                    .lt(HrmEmployeeDO::getLeaveDate, nextMonthBeginTime);
        } else if (HrmEmployeeTodoTypeEnum.CONTRACT_EXPIRE.getType().equals(todoType)) {
            query.innerJoin(HrmEmployeeContractDO.class, HrmEmployeeContractDO::getEmployeeId,
                            HrmEmployeeDO::getId)
                    .ge(HrmEmployeeContractDO::getEndTime, monthBeginTime)
                    .lt(HrmEmployeeContractDO::getEndTime, nextMonthBeginTime)
                    .distinct();
        } else if (HrmEmployeeTodoTypeEnum.REGULAR.getType().equals(todoType)) {
            query.eq(HrmEmployeeDO::getStatus, HrmEmployeeStatusEnum.PROBATION.getStatus())
                    .ge(HrmEmployeeDO::getRegularDate, monthBeginTime)
                    .lt(HrmEmployeeDO::getRegularDate, nextMonthBeginTime);
        } else if (HrmEmployeeTodoTypeEnum.PENDING_ENTRY.getType().equals(todoType)) {
            query.ge(HrmEmployeeDO::getEntryDate, monthBeginTime)
                    .lt(HrmEmployeeDO::getEntryDate, nextMonthBeginTime);
        } else if (HrmEmployeeTodoTypeEnum.BIRTHDAY.getType().equals(todoType)) {
            query.and(wrapper -> wrapper.and(solar -> solar
                            .eq(HrmEmployeeDO::getBirthdayType,
                                    HrmEmployeeBirthdayTypeEnum.SOLAR.getType())
                            .in(HrmEmployeeDO::getBirthday, reqVO.getTodoSolarBirthdays()))
                    .or(lunar -> lunar.eq(HrmEmployeeDO::getBirthdayType,
                                    HrmEmployeeBirthdayTypeEnum.LUNAR.getType())
                            .in(HrmEmployeeDO::getBirthday, reqVO.getTodoLunarBirthdays())));
        }
    }

    // TODO DONE @AI：补充首页员工概览筛选规则说明。
    /**
     * 追加当月首页员工概览筛选条件。
     */
    private void appendSurveyType(MPJLambdaWrapperX<HrmEmployeeDO> query, HrmEmployeePageReqVO reqVO) {
        Integer surveyType = reqVO.getSurveyType();
        if (surveyType == null) {
            return;
        }
        LocalDate monthStartDate = LocalDate.now().withDayOfMonth(1);
        LocalDateTime monthBeginTime = monthStartDate.atStartOfDay();
        LocalDateTime nextMonthBeginTime = monthStartDate.plusMonths(1).atStartOfDay();
        if (HrmEmployeeSurveyTypeEnum.ENTRY.getType().equals(surveyType)) {
            query.ne(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.PENDING_ENTRY.getStatus())
                    .ge(HrmEmployeeDO::getEntryDate, monthBeginTime)
                    .lt(HrmEmployeeDO::getEntryDate, nextMonthBeginTime);
        } else if (HrmEmployeeSurveyTypeEnum.LEAVE.getType().equals(surveyType)) {
            query.eq(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.LEFT.getStatus())
                    .ge(HrmEmployeeDO::getLeaveDate, monthBeginTime)
                    .lt(HrmEmployeeDO::getLeaveDate, nextMonthBeginTime);
        } else if (HrmEmployeeSurveyTypeEnum.REGULAR.getType().equals(surveyType)) {
            appendChangeRecordSurvey(query, HrmEmployeeChangeTypeEnum.REGULAR.getType(),
                    monthBeginTime, nextMonthBeginTime);
        } else if (HrmEmployeeSurveyTypeEnum.TRANSFER.getType().equals(surveyType)) {
            appendChangeRecordSurvey(query, HrmEmployeeChangeTypeEnum.TRANSFER.getType(),
                    monthBeginTime, nextMonthBeginTime);
        } else if (HrmEmployeeSurveyTypeEnum.PENDING_ENTRY.getType().equals(surveyType)) {
            query.eq(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.PENDING_ENTRY.getStatus())
                    .ge(HrmEmployeeDO::getEntryDate, monthBeginTime)
                    .lt(HrmEmployeeDO::getEntryDate, nextMonthBeginTime);
        } else if (HrmEmployeeSurveyTypeEnum.PENDING_LEAVE.getType().equals(surveyType)) {
            query.eq(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.PENDING_LEAVE.getStatus())
                    .ge(HrmEmployeeDO::getLeaveDate, monthBeginTime)
                    .lt(HrmEmployeeDO::getLeaveDate, nextMonthBeginTime);
        }
    }

    // TODO DONE @AI：补充异动记录概览筛选规则说明。
    /**
     * 根据当月生效的指定异动记录筛选员工。
     */
    private void appendChangeRecordSurvey(MPJLambdaWrapperX<HrmEmployeeDO> query, Integer changeType,
                                          LocalDateTime monthBeginTime, LocalDateTime nextMonthBeginTime) {
        query.innerJoin(HrmEmployeeChangeRecordDO.class, HrmEmployeeChangeRecordDO::getEmployeeId,
                        HrmEmployeeDO::getId)
                .eq(HrmEmployeeChangeRecordDO::getType, changeType)
                .ge(HrmEmployeeChangeRecordDO::getEffectTime, monthBeginTime)
                .lt(HrmEmployeeChangeRecordDO::getEffectTime, nextMonthBeginTime)
                .distinct();
    }

    private MPJLambdaWrapperX<HrmEmployeeDO> buildQueryWrapper(HrmEmployeePageReqVO reqVO) {
        MPJLambdaWrapperX<HrmEmployeeDO> query = new MPJLambdaWrapperX<HrmEmployeeDO>()
                .inIfPresent(HrmEmployeeDO::getId, reqVO.getIds())
                .likeIfPresent(HrmEmployeeDO::getName, reqVO.getName())
                .likeIfPresent(HrmEmployeeDO::getJobNumber, reqVO.getJobNumber())
                .likeIfPresent(HrmEmployeeDO::getMobile, reqVO.getMobile())
                .eqIfPresent(HrmEmployeeDO::getSex, reqVO.getSex())
                .eqIfPresent(HrmEmployeeDO::getDeptId, reqVO.getDeptId())
                .inIfPresent(HrmEmployeeDO::getDeptId, reqVO.getDeptIds())
                .likeIfPresent(HrmEmployeeDO::getPostName, reqVO.getPostName())
                .likeIfPresent(HrmEmployeeDO::getWorkAddress, reqVO.getWorkAddress())
                .eqIfPresent(HrmEmployeeDO::getChannelId, reqVO.getChannelId())
                .eqIfPresent(HrmEmployeeDO::getType, reqVO.getType());
        if (CollUtil.isNotEmpty(reqVO.getExcludeIds())) {
            query.notIn(HrmEmployeeDO::getId, reqVO.getExcludeIds());
        }
        appendTimeRange(query, HrmEmployeeDO::getEntryDate, reqVO.getEntryDate());
        appendTimeRange(query, HrmEmployeeDO::getRegularDate, reqVO.getRegularDate());
        query.ltIfPresent(HrmEmployeeDO::getEntryDate, ArrayUtils.get(reqVO.getActiveTime(), 1));
        LocalDateTime activeBeginTime = ArrayUtils.get(reqVO.getActiveTime(), 0);
        if (activeBeginTime != null) {
            query.and(wrapper -> wrapper.isNull(HrmEmployeeDO::getLeaveDate)
                    .or().ge(HrmEmployeeDO::getLeaveDate, activeBeginTime));
        }
        if (StrUtil.isNotBlank(reqVO.getSearch())) {
            query.and(wrapper -> wrapper.like(HrmEmployeeDO::getName, reqVO.getSearch())
                    .or().like(HrmEmployeeDO::getJobNumber, reqVO.getSearch())
                    .or().like(HrmEmployeeDO::getMobile, reqVO.getSearch()));
        }
        return query;
    }

    // TODO DONE @AI：时间范围固定使用起止时间数组，通过 ArrayUtils 安全读取边界。
    /**
     * 追加左闭右开的时间范围筛选条件。
     */
    private void appendTimeRange(MPJLambdaWrapperX<HrmEmployeeDO> query,
                                 SFunction<HrmEmployeeDO, LocalDateTime> column,
                                 LocalDateTime[] dateRange) {
        query.geIfPresent(column, ArrayUtils.get(dateRange, 0))
                .ltIfPresent(column, ArrayUtils.get(dateRange, 1));
    }

}
