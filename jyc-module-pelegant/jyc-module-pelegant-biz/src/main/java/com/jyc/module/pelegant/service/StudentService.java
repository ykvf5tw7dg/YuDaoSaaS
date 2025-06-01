package com.jyc.module.pelegant.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pelegant.controller.admin.vo.StudentPageReqVO;
import com.jyc.module.pelegant.dal.dataobject.StudentDO;

import java.util.List;

/**
 * 学生管理 Service 接口
 */
public interface StudentService {

    /**
     * 创建学生
     *
     * @param student 学生信息
     * @return 学生编号
     */
    Long createStudent(StudentDO student);

    /**
     * 更新学生
     *
     * @param student 学生信息
     */
    void updateStudent(StudentDO student);

    /**
     * 删除学生
     *
     * @param id 学生编号
     */
    void deleteStudent(Long id);

    /**
     * 获得学生
     *
     * @param id 学生编号
     * @return 学生
     */
    StudentDO getStudent(Long id);

    /**
     * 获得学生列表
     *
     * @param ids 学生编号
     * @return 学生列表
     */
    List<StudentDO> getStudentList(List<Long> ids);

    /**
     * 获得学生分页
     *
     * @param pageReqVO 分页查询条件
     * @return 学生分页
     */
    PageResult<StudentDO> getStudentPage(StudentPageReqVO pageReqVO);

    /**
     * 根据学号获取学生
     *
     * @param studentId 学号
     * @return 学生
     */
    StudentDO getStudentByStudentId(String studentId);

    /**
     * 根据邮箱获取学生
     *
     * @param email 邮箱
     * @return 学生
     */
    StudentDO getStudentByEmail(String email);
}
