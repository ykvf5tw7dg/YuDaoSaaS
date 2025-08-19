package com.ruoyi.mes.factory.mapper;

import com.ruoyi.mes.factory.domain.Factory;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 部门管理 数据层
 *
 * @author ruoyi
 */
public interface FactoryMapper
{
    /**
     * 查询部门人数
     *
     * @param factory 部门信息
     * @return 结果
     */
    int selectDeptCount(Factory factory);

    /**
     * 查询部门管理数据
     *
     * @param factory 部门信息
     * @return 部门信息集合
     */
    List<Factory> selectDeptList(Factory factory);

    /**
     * 删除部门管理信息
     *
     * @param deptId 部门ID
     * @return 结果
     */
    int deleteDeptById(Long deptId);

    /**
     * 新增部门信息
     *
     * @param factory 部门信息
     * @return 结果
     */
    int insertDept(Factory factory);

    /**
     * 修改部门信息
     *
     * @param factory 部门信息
     * @return 结果
     */
    int updateDept(Factory factory);

    /**
     * 修改子元素关系
     *
     * @param depts 子元素
     * @return 结果
     */
    int updateDeptChildren(@Param("depts") List<Factory> depts);

    /**
     * 根据部门ID查询信息
     *
     * @param deptId 部门ID
     * @return 部门信息
     */
    Factory selectDeptById(Long deptId);

    /**
     * 校验部门名称是否唯一
     *
     * @param deptName 部门名称
     * @param parentId 父部门ID
     * @return 结果
     */
    Factory checkDeptNameUnique(@Param("deptName") String deptName, @Param("parentId") Long parentId);


    /**
     * 根据ID查询所有子部门
     *
     * @param deptId 部门ID
     * @return 部门列表
     */
    List<Factory> selectChildrenDeptById(Long deptId);

    /**
     * 根据ID查询所有子部门（正常状态）
     *
     * @param deptId 部门ID
     * @return 子部门数
     */
    int selectNormalChildrenDeptById(Long deptId);
}
