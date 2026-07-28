package cn.iocoder.yudao.module.hrm.dal.mysql.salary;

import cn.hutool.core.map.MapUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.QueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip.HrmSalarySlipPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalarySlipDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Mapper
public interface HrmSalarySlipMapper extends BaseMapperX<HrmSalarySlipDO> {

    default PageResult<HrmSalarySlipDO> selectPage(HrmSalarySlipPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmSalarySlipDO>()
                .eqIfPresent(HrmSalarySlipDO::getSendRecordId, reqVO.getSendRecordId())
                .eqIfPresent(HrmSalarySlipDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmSalarySlipDO::getEmployeeId, reqVO.getEmployeeIds())
                .eqIfPresent(HrmSalarySlipDO::getReadStatus, reqVO.getReadStatus())
                .likeIfPresent(HrmSalarySlipDO::getRemark, reqVO.getRemark())
                .orderByDesc(HrmSalarySlipDO::getId));
    }

    default Map<Long, Long> selectCountMapBySendRecordIdsAndReadStatus(
            Collection<Long> sendRecordIds, Integer readStatus) {
        QueryWrapperX<HrmSalarySlipDO> query = new QueryWrapperX<>();
        query.select("send_record_id AS sendRecordId", "COUNT(id) AS count")
                .in("send_record_id", sendRecordIds)
                .eq("read_status", readStatus)
                .groupBy("send_record_id");
        return CollectionUtils.convertMap(selectMaps(query),
                record -> MapUtil.getLong(record, "sendRecordId"),
                record -> MapUtil.getLong(record, "count"));
    }

    default List<HrmSalarySlipDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmSalarySlipDO>()
                .eq(HrmSalarySlipDO::getEmployeeId, employeeId));
    }

    default List<HrmSalarySlipDO> selectListByMonthEmployeeRecordIds(Collection<Long> monthEmployeeRecordIds) {
        return selectList(new LambdaQueryWrapperX<HrmSalarySlipDO>()
                .in(HrmSalarySlipDO::getMonthEmployeeRecordId, monthEmployeeRecordIds));
    }

    default void deleteBySendRecordId(Long sendRecordId) {
        delete(new LambdaQueryWrapperX<HrmSalarySlipDO>()
                .eq(HrmSalarySlipDO::getSendRecordId, sendRecordId));
    }

    // TODO DONE @AI：更新对象由调用方构造，Mapper 只负责按编号集合定位记录。
    default int updateByIds(Collection<Long> ids, HrmSalarySlipDO updateObj) {
        return update(updateObj, new LambdaUpdateWrapper<HrmSalarySlipDO>()
                .in(HrmSalarySlipDO::getId, ids));
    }

}
