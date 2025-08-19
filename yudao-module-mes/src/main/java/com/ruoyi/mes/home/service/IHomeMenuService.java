package com.ruoyi.mes.home.service;

import com.ruoyi.mes.home.domain.HomeMenu;

import java.util.List;
import java.util.Map;

/**
 * 菜单 业务层
 *
 * @author ruoyi
 */
public interface IHomeMenuService
{

    List<HomeMenu> findAllMenus();
    /**
     * 根据用户ID查询菜单
     *
     * @param userId 用户信息
     * @return 菜单列表
     */
    List<HomeMenu> findMenusByUserId(Long userId);

    /**
     * Describe: 递归获取菜单tree
     * Param: homeMenus
     * Return: 操作结果
     */
    List<HomeMenu> menuList2Tree(List<HomeMenu> homeMenus,Long pId);

    List<Map<String,Integer>> equStatus4Today();
    Map<String,Integer[]> equStatus4TenDay();
}
