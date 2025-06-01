package com.jyc.module.pelegant.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.jyc.module.pelegant.controller.admin.vo.StudentPageReqVO;
import com.jyc.module.pelegant.dal.dataobject.JobSeekerDO;
import com.jyc.module.pelegant.dal.dataobject.StudentDO;
import com.jyc.module.pelegant.dal.mysql.StudentMapper;
import com.jyc.module.pelegant.service.JobSeekerService;
import com.jyc.module.pelegant.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

/**
 * 学生管理 Service 实现类
 */
@Service
@Validated
public class StudentServiceImpl implements StudentService {

    @Resource
    private StudentMapper studentMapper;
    @Resource
    private JobSeekerService jobSeekerService;

    @Override
    public Long createStudent(StudentDO student) {
        // 校验学号唯一性
        if (studentMapper.selectByStudentId(student.getStudentId()) != null) {
            throw new RuntimeException("学号已存在");
        }
        // 校验邮箱唯一性
        if (studentMapper.selectByEmail(student.getEmail()) != null) {
            throw new RuntimeException("邮箱已存在");
        }

        JobSeekerDO js = new JobSeekerDO();
        js.setEmail(student.getEmail());
        js.setName(student.getName());
        js.setPassword(student.getStudentId());
        js.setMobile("13800000000");
        jobSeekerService.createJobSeeker(js);
        // 插入数据库
        studentMapper.insert(student);
        return student.getId();
    }

    @Override
    public void updateStudent(StudentDO student) {
        // 校验存在
        validateStudentExists(student.getId());
        // 校验学号唯一性
        StudentDO existingStudent = studentMapper.selectByStudentId(student.getStudentId());
        if (existingStudent != null && !existingStudent.getId().equals(student.getId())) {
            throw new RuntimeException("学号已存在");
        }
        // 校验邮箱唯一性
        existingStudent = studentMapper.selectByEmail(student.getEmail());
        if (existingStudent != null && !existingStudent.getId().equals(student.getId())) {
            throw new RuntimeException("邮箱已存在");
        }
        // 更新数据库
        studentMapper.updateById(student);
    }

    @Override
    public void deleteStudent(Long id) {
        // 校验存在
        validateStudentExists(id);
        // 删除数据库
        studentMapper.deleteById(id);
    }

    @Override
    public StudentDO getStudent(Long id) {
        return studentMapper.selectById(id);
    }

    @Override
    public List<StudentDO> getStudentList(List<Long> ids) {
        return studentMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<StudentDO> getStudentPage(StudentPageReqVO pageReqVO) {
        return studentMapper.selectPage(pageReqVO, new LambdaQueryWrapperX<StudentDO>()
                .likeIfPresent(StudentDO::getStudentId, pageReqVO.getStudentId())
                .likeIfPresent(StudentDO::getName, pageReqVO.getName())
                .likeIfPresent(StudentDO::getEmail, pageReqVO.getEmail())
                .likeIfPresent(StudentDO::getMajor, pageReqVO.getMajor())
                .eqIfPresent(StudentDO::getGrade, pageReqVO.getGrade())
                .orderByDesc(StudentDO::getId));
    }

    @Override
    public StudentDO getStudentByStudentId(String studentId) {
        return studentMapper.selectByStudentId(studentId);
    }

    @Override
    public StudentDO getStudentByEmail(String email) {
        return studentMapper.selectByEmail(email);
    }

    private void validateStudentExists(Long id) {
        if (studentMapper.selectById(id) == null) {
            throw new RuntimeException("学生不存在");
        }
    }
}
