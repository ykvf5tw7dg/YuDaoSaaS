package com.jyc.module.pelegant.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jyc.module.pelegant.dal.dataobject.StudentDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StudentMapper extends BaseMapperX<StudentDO> {
    /**
     * 根据学号查询学生
     * @param studentId 学号
     * @return 学生信息
     */
    default StudentDO selectByStudentId(String studentId) {
        LambdaQueryWrapper<StudentDO> query = new LambdaQueryWrapper<>();
        query.eq(StudentDO::getStudentId, studentId);
        return selectOne(query);
    }

    /**
     * 根据邮箱查询学生
     * @param email 邮箱
     * @return 学生信息
     */
    default StudentDO selectByEmail(String email) {
        LambdaQueryWrapper<StudentDO> query = new LambdaQueryWrapper<>();
        query.eq(StudentDO::getEmail, email);
        return selectOne(query);
    }

    /**
     * 根据姓名查询学生列表
     * @param name 姓名
     * @return 学生信息列表
     */
    default StudentDO selectByName(String name) {
        LambdaQueryWrapper<StudentDO> query = new LambdaQueryWrapper<>();
        query.eq(StudentDO::getName, name);
        return selectOne(query);
    }
}
