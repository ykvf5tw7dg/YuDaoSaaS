package com.ruoyi.mes.home.mapper;

import com.ruoyi.mes.home.domain.HomeMenu;

import java.util.List;

/**
 * 菜单表 数据层
 *
 * @author ruoyi
 */
public interface HomeMenuMapper
{
    List<HomeMenu> findAllMenus();
    List<HomeMenu> findMenusByUserId(Long userId);
}
