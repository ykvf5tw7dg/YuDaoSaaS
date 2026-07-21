package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusTabEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import cn.hutool.core.util.StrUtil;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.util.Arrays;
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
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.EMPLOYEE_NAME;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.HIGHEST_EDUCATION;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.ID_NUMBER;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.ID_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.MOBILE;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.NATION;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.NATIVE_PLACE;
import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum.SEX;

import static cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum.ACTIVE;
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

    // TODO @AI：是不是叫 selectList 就好了
    default List<HrmEmployeeDO> selectListByExportReqVO(HrmEmployeePageReqVO reqVO) {
        MPJLambdaWrapperX<HrmEmployeeDO> query = buildQueryWrapper(reqVO);
        appendStatusCategory(query, reqVO);
        return selectList(query.orderByDesc(HrmEmployeeDO::getId));
    }

    default HrmEmployeeDO selectByJobNumber(String jobNumber) {
        return selectOne(HrmEmployeeDO::getJobNumber, jobNumber);
    }

    // TODO @AI：selectListByStatus 就好了？
    default List<HrmEmployeeDO> selectListByEntryStatuses(Collection<Integer> entryStatuses) {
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

    @SuppressWarnings("UnusedReturnValue")
    default int updateRegularDateById(Long id, LocalDate regularDate) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, id)
                .set(HrmEmployeeDO::getRegularDate, regularDate));
    }

    @SuppressWarnings("UnusedReturnValue")
    default int updateProfile(HrmEmployeeDO updateObj, Set<String> updateFields) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .set(updateFields.contains(EMPLOYEE_NAME.getFieldName()), HrmEmployeeDO::getEmployeeName, updateObj.getEmployeeName())
                .set(updateFields.contains(MOBILE.getFieldName()), HrmEmployeeDO::getMobile, updateObj.getMobile())
                .set(updateFields.contains(COUNTRY.getFieldName()), HrmEmployeeDO::getCountry, updateObj.getCountry())
                .set(updateFields.contains(NATION.getFieldName()), HrmEmployeeDO::getNation, updateObj.getNation())
                .set(updateFields.contains(ID_TYPE.getFieldName()), HrmEmployeeDO::getIdType, updateObj.getIdType())
                .set(updateFields.contains(ID_NUMBER.getFieldName()), HrmEmployeeDO::getIdNumber, updateObj.getIdNumber())
                .set(updateFields.contains(SEX.getFieldName()), HrmEmployeeDO::getSex, updateObj.getSex())
                .set(updateFields.contains(EMAIL.getFieldName()), HrmEmployeeDO::getEmail, updateObj.getEmail())
                .set(updateFields.contains(NATIVE_PLACE.getFieldName()), HrmEmployeeDO::getNativePlace, updateObj.getNativePlace())
                .set(updateFields.contains(DATE_OF_BIRTH.getFieldName()), HrmEmployeeDO::getDateOfBirth, updateObj.getDateOfBirth())
                .set(updateFields.contains(BIRTHDAY_TYPE.getFieldName()), HrmEmployeeDO::getBirthdayType, updateObj.getBirthdayType())
                .set(updateFields.contains(BIRTHDAY.getFieldName()), HrmEmployeeDO::getBirthday, updateObj.getBirthday())
                .set(updateFields.contains(AGE.getFieldName()), HrmEmployeeDO::getAge, updateObj.getAge())
                .set(updateFields.contains(ADDRESS.getFieldName()), HrmEmployeeDO::getAddress, updateObj.getAddress())
                .set(updateFields.contains(HIGHEST_EDUCATION.getFieldName()), HrmEmployeeDO::getHighestEducation, updateObj.getHighestEducation())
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
        List<Integer> activeEntryStatuses = Arrays.asList(ACTIVE.getStatus(), PENDING_LEAVE.getStatus());
        if (HrmEmployeeStatusTabEnum.ACTIVE == statusTab) {
            queryWrapper.in(HrmEmployeeDO::getEntryStatus, activeEntryStatuses);
        } else if (HrmEmployeeStatusTabEnum.FULL_TIME == statusTab) {
            queryWrapper.in(HrmEmployeeDO::getStatus, Arrays.asList(
                            HrmEmployeeStatusEnum.REGULAR.getStatus(), HrmEmployeeStatusEnum.PROBATION.getStatus()))
                    .in(HrmEmployeeDO::getEntryStatus, activeEntryStatuses);
        } else if (HrmEmployeeStatusTabEnum.PENDING_ENTRY == statusTab) {
            queryWrapper.eq(HrmEmployeeDO::getEntryStatus, PENDING_ENTRY.getStatus());
        } else if (HrmEmployeeStatusTabEnum.PENDING_LEAVE == statusTab) {
            queryWrapper.eq(HrmEmployeeDO::getEntryStatus, PENDING_LEAVE.getStatus());
        } else if (HrmEmployeeStatusTabEnum.LEFT == statusTab) {
            queryWrapper.eq(HrmEmployeeDO::getEntryStatus, LEFT.getStatus());
        } else {
            queryWrapper.eq(HrmEmployeeDO::getStatus, statusCategory)
                    .in(HrmEmployeeDO::getEntryStatus, activeEntryStatuses);
        }
    }

    private MPJLambdaWrapperX<HrmEmployeeDO> buildQueryWrapper(HrmEmployeePageReqVO reqVO) {
        MPJLambdaWrapperX<HrmEmployeeDO> query = new MPJLambdaWrapperX<HrmEmployeeDO>()
                .inIfPresent(HrmEmployeeDO::getId, reqVO.getIds())
                .likeIfPresent(HrmEmployeeDO::getEmployeeName, reqVO.getEmployeeName())
                .likeIfPresent(HrmEmployeeDO::getJobNumber, reqVO.getJobNumber())
                .likeIfPresent(HrmEmployeeDO::getMobile, reqVO.getMobile())
                .eqIfPresent(HrmEmployeeDO::getSex, reqVO.getSex())
                .betweenIfPresent(HrmEmployeeDO::getEntryDate, reqVO.getEntryDate())
                .eqIfPresent(HrmEmployeeDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(HrmEmployeeDO::getPostName, reqVO.getPostName())
                .betweenIfPresent(HrmEmployeeDO::getRegularDate, reqVO.getRegularDate())
                .likeIfPresent(HrmEmployeeDO::getWorkAddress, reqVO.getWorkAddress())
                .eqIfPresent(HrmEmployeeDO::getType, reqVO.getType());
        if (StrUtil.isNotBlank(reqVO.getSearch())) {
            query.and(wrapper -> wrapper.like(HrmEmployeeDO::getEmployeeName, reqVO.getSearch())
                    .or().like(HrmEmployeeDO::getJobNumber, reqVO.getSearch()));
        }
        return query;
    }

}
