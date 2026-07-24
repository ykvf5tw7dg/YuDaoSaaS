package cn.iocoder.yudao.module.hrm.dal.mysql.attendance;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group.HrmAttendanceGroupPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceGroupDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Mapper
public interface HrmAttendanceGroupMapper extends BaseMapperX<HrmAttendanceGroupDO> {

    default PageResult<HrmAttendanceGroupDO> selectPage(HrmAttendanceGroupPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .likeIfPresent(HrmAttendanceGroupDO::getName, reqVO.getName())
                .eqIfPresent(HrmAttendanceGroupDO::getDefaultStatus, reqVO.getDefaultStatus())
                .orderByDesc(HrmAttendanceGroupDO::getId));
    }

    default HrmAttendanceGroupDO selectByName(String name) {
        return selectOne(new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .eq(HrmAttendanceGroupDO::getName, name));
    }

    default HrmAttendanceGroupDO selectByDefaultStatus() {
        return selectLastOne(new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .eq(HrmAttendanceGroupDO::getDefaultStatus, true)
                .orderByAsc(HrmAttendanceGroupDO::getId));
    }

    default HrmAttendanceGroupDO selectByEmployeeId(Long employeeId) {
        return selectLastOne(new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .apply(MyBatisUtils.findInSet("employee_ids"), employeeId)
                .orderByAsc(HrmAttendanceGroupDO::getId));
    }

    default List<HrmAttendanceGroupDO> selectListByDeptIds(Collection<Long> deptIds) {
        return selectListByScopeIds("dept_ids", deptIds);
    }

    default List<HrmAttendanceGroupDO> selectListByEmployeeIds(Collection<Long> employeeIds) {
        return selectListByScopeIds("employee_ids", employeeIds);
    }

    default List<HrmAttendanceGroupDO> selectListOrderByDefaultStatusAndId() {
        return selectList(new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .orderByDesc(HrmAttendanceGroupDO::getDefaultStatus)
                .orderByDesc(HrmAttendanceGroupDO::getId));
    }

    // TODO DONE @AI：findInSet 只支持单个值；集合查询必须为每个值生成条件并使用 OR 连接，统一封装避免重复。
    // TODO @AI：是不是可以封装一个 findinset 全局的，传入多个值的方法噢？
    private List<HrmAttendanceGroupDO> selectListByScopeIds(String columnName, Collection<Long> scopeIds) {
        if (CollUtil.isEmpty(scopeIds)) {
            return Collections.emptyList();
        }
        String condition = IntStream.range(0, scopeIds.size())
                .mapToObj(index -> MyBatisUtils.findInSetWithParamIndex(columnName, index))
                .collect(Collectors.joining(" OR "));
        return selectList(new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .apply(condition, scopeIds.toArray())
                .orderByDesc(HrmAttendanceGroupDO::getId));
    }

}
