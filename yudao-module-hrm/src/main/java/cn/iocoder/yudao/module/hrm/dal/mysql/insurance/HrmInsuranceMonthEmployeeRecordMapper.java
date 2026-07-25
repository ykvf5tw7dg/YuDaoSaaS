package cn.iocoder.yudao.module.hrm.dal.mysql.insurance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.HrmInsuranceMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceMonthEmployeeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HrmInsuranceMonthEmployeeRecordMapper extends BaseMapperX<HrmInsuranceMonthEmployeeRecordDO> {

    default HrmInsuranceMonthEmployeeRecordDO selectByMonthRecordIdAndEmployeeId(Long monthRecordId, Long employeeId) {
        return selectOne(new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .eq(HrmInsuranceMonthEmployeeRecordDO::getEmployeeId, employeeId));
    }

    default List<HrmInsuranceMonthEmployeeRecordDO> selectListByMonthRecordId(Long monthRecordId) {
        return selectList(new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getId));
    }

    default List<HrmInsuranceMonthEmployeeRecordDO> selectListByMonthRecordIdAndStatus(
            Long monthRecordId, Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .eq(HrmInsuranceMonthEmployeeRecordDO::getStatus, status)
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getId));
    }

    default Long selectCountByMonthRecordId(Long monthRecordId) {
        return selectCount(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId);
    }

    default PageResult<HrmInsuranceMonthEmployeeRecordDO> selectPage(HrmInsuranceMonthEmployeeRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, reqVO.getMonthRecordId())
                .eqIfPresent(HrmInsuranceMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeId())
                .eqIfPresent(HrmInsuranceMonthEmployeeRecordDO::getSchemeId, reqVO.getSchemeId())
                .eqIfPresent(HrmInsuranceMonthEmployeeRecordDO::getStatus, reqVO.getStatus())
                .inIfPresent(HrmInsuranceMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeIds())
                .inIfPresent(HrmInsuranceMonthEmployeeRecordDO::getSchemeId, reqVO.getSchemeIds())
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getId));
    }

    default void deleteByMonthRecordId(Long monthRecordId) {
        delete(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId);
    }

}
