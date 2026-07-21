package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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
        return selectPage(reqVO, query.orderByDesc(HrmEmployeeDO::getId));
    }

    default List<HrmEmployeeDO> selectList(HrmEmployeePageReqVO reqVO) {
        MPJLambdaWrapperX<HrmEmployeeDO> query = buildQueryWrapper(reqVO);
        appendStatusCategory(query, reqVO);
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

    // TODO @AI：使用 update 默认方法就行
    @SuppressWarnings("UnusedReturnValue")
    default int updateRegularDateById(Long id, LocalDate regularDate) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, id)
                .set(HrmEmployeeDO::getRegularDate, regularDate));
    }

    // TODO @AI：使用 update 默认方法就行
    @SuppressWarnings("UnusedReturnValue")
    default int updateLeaveDateById(Long id, LocalDateTime leaveDate) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, id)
                .set(HrmEmployeeDO::getLeaveDate, leaveDate));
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
        return selectMaps(buildQueryWrapper(reqVO)
                .selectAs(HrmEmployeeDO::getStatus, "status")
                .selectAs(HrmEmployeeDO::getEntryStatus, "entryStatus")
                .selectCount(HrmEmployeeDO::getId, "count")
                .groupBy(HrmEmployeeDO::getStatus, HrmEmployeeDO::getEntryStatus));
    }

    default List<HrmEmployeeDO> selectListByRegularDate(LocalDate regularDate) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getRegularDate, regularDate)
                .ne(HrmEmployeeDO::getStatus, HrmEmployeeStatusEnum.REGULAR.getStatus())
                .orderByDesc(HrmEmployeeDO::getId));
    }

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

    private MPJLambdaWrapperX<HrmEmployeeDO> buildQueryWrapper(HrmEmployeePageReqVO reqVO) {
        MPJLambdaWrapperX<HrmEmployeeDO> query = new MPJLambdaWrapperX<HrmEmployeeDO>()
                .inIfPresent(HrmEmployeeDO::getId, reqVO.getIds())
                .likeIfPresent(HrmEmployeeDO::getName, reqVO.getName())
                .likeIfPresent(HrmEmployeeDO::getJobNumber, reqVO.getJobNumber())
                .likeIfPresent(HrmEmployeeDO::getMobile, reqVO.getMobile())
                .eqIfPresent(HrmEmployeeDO::getSex, reqVO.getSex())
                .betweenIfPresent(HrmEmployeeDO::getEntryDate, reqVO.getEntryDate())
                .eqIfPresent(HrmEmployeeDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(HrmEmployeeDO::getPostName, reqVO.getPostName())
                .betweenIfPresent(HrmEmployeeDO::getRegularDate, reqVO.getRegularDate())
                .likeIfPresent(HrmEmployeeDO::getWorkAddress, reqVO.getWorkAddress())
                .eqIfPresent(HrmEmployeeDO::getChannelId, reqVO.getChannelId())
                .eqIfPresent(HrmEmployeeDO::getType, reqVO.getType());
        if (StrUtil.isNotBlank(reqVO.getSearch())) {
            query.and(wrapper -> wrapper.like(HrmEmployeeDO::getName, reqVO.getSearch())
                    .or().like(HrmEmployeeDO::getJobNumber, reqVO.getSearch()));
        }
        return query;
    }

}
