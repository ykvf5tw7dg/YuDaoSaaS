package com.ruoyi.mes.home.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * 菜单权限表 sys_home_menu
 *
 * @author ruoyi
 */
public class HomeMenu
{
    private static final long serialVersionUID = 1L;

    /** 菜单ID */
    private Long id;

    /** 菜单名称 */
    private String title;

    /** 父菜单ID */
    private Long pid;

    /** 菜单URL */
    private String href;

    /** 打开方式（menuItem页签 menuBlank新窗口） */
    private String openType;

    /** 类型（M目录 C菜单 F按钮） */
    private String type;

    /** 菜单图标 */
    private String icon;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getPid() {
        return pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }

    public String getHref() {
        return href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public String getOpenType() {
        return openType;
    }

    public void setOpenType(String openType) {
        this.openType = openType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
    /** 子菜单 */
    private List<HomeMenu> children = new ArrayList<HomeMenu>();

    public List<HomeMenu> getChildren()
    {
        return children;
    }

    public void setChildren(List<HomeMenu> children)
    {
        this.children = children;
    }


}
