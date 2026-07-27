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

import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySlipReadStatusEnum.READ;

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

    // TODO @AI：status 是不是传递下，通过参数？
    default Map<Long, Long> selectReadCountMapBySendRecordIds(Collection<Long> sendRecordIds) {
        QueryWrapperX<HrmSalarySlipDO> query = new QueryWrapperX<>();
        query.select("send_record_id AS sendRecordId", "COUNT(id) AS count")
                .in("send_record_id", sendRecordIds)
                .eq("read_status", READ.getStatus())
                .groupBy("send_record_id");
        return CollectionUtils.convertMap(selectMaps(query),
                record -> MapUtil.getLong(record, "sendRecordId"),
                record -> MapUtil.getLong(record, "count"));
    }

    // TODO @AI：是不是去掉哈？
    default List<HrmSalarySlipDO> selectListBySendRecordId(Long sendRecordId) {
        return selectList(HrmSalarySlipDO::getSendRecordId, sendRecordId);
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

    // TODO @AI：最好 updateObj 传递下，保证通用性；
    default int updateReadStatusByIds(Collection<Long> ids) {
        return update(null, new LambdaUpdateWrapper<HrmSalarySlipDO>()
                .in(HrmSalarySlipDO::getId, ids)
                .set(HrmSalarySlipDO::getReadStatus, READ.getStatus()));
    }

}
