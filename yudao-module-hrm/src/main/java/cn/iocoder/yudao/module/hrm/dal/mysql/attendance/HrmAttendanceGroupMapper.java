package cn.iocoder.yudao.module.hrm.dal.mysql.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group.HrmAttendanceGroupPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceGroupDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

@Mapper
public interface HrmAttendanceGroupMapper extends BaseMapperX<HrmAttendanceGroupDO> {

    default PageResult<HrmAttendanceGroupDO> selectPage(HrmAttendanceGroupPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .likeIfPresent(HrmAttendanceGroupDO::getName, reqVO.getName())
                .eqIfPresent(HrmAttendanceGroupDO::getDefaultSetting, reqVO.getDefaultSetting())
                .orderByDesc(HrmAttendanceGroupDO::getId));
    }

    default HrmAttendanceGroupDO selectByName(String name) {
        return selectOne(new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .eq(HrmAttendanceGroupDO::getName, name));
    }

    // TODO @AI：selectBy 风格；然后 selectLast 可以；
    default HrmAttendanceGroupDO selectDefaultGroup() {
        return selectOne(new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .eq(HrmAttendanceGroupDO::getDefaultSetting, true)
                .last("LIMIT 1"));
    }

    // TODO @AI：selectBy 风格；然后 selectLast 可以；
    default HrmAttendanceGroupDO selectByEmployeeId(Long employeeId) {
        return selectOne(new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .apply(MyBatisUtils.findInSet("employee_ids"), employeeId)
                .orderByDesc(HrmAttendanceGroupDO::getId)
                .last("LIMIT 1"));
    }

    // TODO @AI：是不是 finddept 就行了？不用 while 部分了？
    default List<HrmAttendanceGroupDO> selectListByDeptIds(Collection<Long> deptIds) {
        Iterator<Long> iterator = deptIds.iterator();
        LambdaQueryWrapperX<HrmAttendanceGroupDO> query = new LambdaQueryWrapperX<>();
        query.and(wrapper -> {
            wrapper.apply(MyBatisUtils.findInSet("dept_ids"), iterator.next());
            while (iterator.hasNext()) {
                wrapper.or().apply(MyBatisUtils.findInSet("dept_ids"), iterator.next());
            }
        });
        return selectList(query.orderByDesc(HrmAttendanceGroupDO::getId));
    }

    // TODO @AI：是不是 finddept 就行了？不用 while 部分了？
    default List<HrmAttendanceGroupDO> selectListByEmployeeIds(Collection<Long> employeeIds) {
        Iterator<Long> iterator = employeeIds.iterator();
        LambdaQueryWrapperX<HrmAttendanceGroupDO> query = new LambdaQueryWrapperX<>();
        query.and(wrapper -> {
            wrapper.apply(MyBatisUtils.findInSet("employee_ids"), iterator.next());
            while (iterator.hasNext()) {
                wrapper.or().apply(MyBatisUtils.findInSet("employee_ids"), iterator.next());
            }
        });
        return selectList(query.orderByDesc(HrmAttendanceGroupDO::getId));
    }

    default List<HrmAttendanceGroupDO> selectListOrderByDefaultSettingAndId() {
        return selectList(new LambdaQueryWrapperX<HrmAttendanceGroupDO>()
                .orderByDesc(HrmAttendanceGroupDO::getDefaultSetting)
                .orderByDesc(HrmAttendanceGroupDO::getId));
    }

}
