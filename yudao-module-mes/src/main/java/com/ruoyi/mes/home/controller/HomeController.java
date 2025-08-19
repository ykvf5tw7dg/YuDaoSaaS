package com.ruoyi.mes.home.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.home.domain.HomeMenu;
import com.ruoyi.mes.home.service.IHomeMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;


@Controller
public class HomeController extends BaseController {

    @Autowired
    private IHomeMenuService homeMenuService;

    @GetMapping("/console")
    public String home() {
        return "console/console";
    }

    /**
     * Describe: 根据 username 获取菜单数据
     * Param SysRole
     * Return 执行结果
     */
    @GetMapping("/homemenu")
    @ResponseBody
    public List<HomeMenu> getUserMenu() {
        List<HomeMenu> menus;
        if("admin".equals(ShiroUtils.getLoginName())) {
            menus = homeMenuService.findAllMenus();
        }else{
            Long userId = ShiroUtils.getUserId();
            menus = homeMenuService.findMenusByUserId(userId);
        }
        return homeMenuService.menuList2Tree(menus, 0L);
        //return menus;
    }

    @GetMapping("/equStatus4Today")
    @ResponseBody
    public List<Map<String,Integer>> equStatus4Today() {
        return homeMenuService.equStatus4Today();
    }
    @GetMapping("/equStatus4TenDay")
    @ResponseBody
    public Map<String,Integer[]> equStatus4TenDay() {
        return homeMenuService.equStatus4TenDay();
    }

}
