package com.ruoyi.mes.home.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.mes.equipment.mapper.EquipmentMapper;
import com.ruoyi.mes.home.domain.HomeMenu;
import com.ruoyi.mes.home.service.IHomeMenuService;
import com.ruoyi.mes.home.mapper.HomeMenuMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 菜单 业务层处理
 *
 * @author ruoyi
 */
@Service
public class HomeMenuServiceImpl implements IHomeMenuService
{

    @Autowired
    private HomeMenuMapper homeMenuMapper;

    @Autowired
    private EquipmentMapper equipmentMapper;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Override
    public List<HomeMenu> findAllMenus(){
        return homeMenuMapper.findAllMenus();
    }
    /**
     * Describe: 获取用户菜单
     * Param: username
     * Return: Result
     */
    @Override
    public List<HomeMenu> findMenusByUserId(Long userId) {
        return homeMenuMapper.findMenusByUserId(userId);
    }

    /**
     * Describe: 递归获取菜单tree
     * Param: sysMenus
     * Return: 操作结果
     */
    @Override
    public List<HomeMenu> menuList2Tree(List<HomeMenu> homeMenus, Long pId) {
        List<HomeMenu> list = new ArrayList<>();
        for (HomeMenu menu : homeMenus) {
            if (pId-menu.getPid()==0) {
                menu.setChildren(menuList2Tree(homeMenus, menu.getId()));
                list.add(menu);
            }
        }
        return list;
    }
    //获取当天的数据
    @Override
    public List<Map<String,Integer>> equStatus4Today(){
        List<Map<String,Integer>> maps=new ArrayList<>();
        List<Map<String,Object>> mapList=jdbcTemplate.queryForList("select id from mes_equipment where status='0'");
        Map<String,Integer> map=new LinkedHashMap<>();
        map.put("lx",mapList.size());
        mapList=jdbcTemplate.queryForList("select id from mes_equipment where status='1'");
        map.put("yx",mapList.size());
        mapList=jdbcTemplate.queryForList("select id from mes_equipment where status='2'");
        map.put("dj",mapList.size());
        mapList=jdbcTemplate.queryForList("select id from mes_equipment where status='3'");
        map.put("tj",mapList.size());
        mapList=jdbcTemplate.queryForList("select id from mes_equipment where status='4'");
        map.put("gz",mapList.size());
        maps.add(map);
        return maps;
    }
    //获取近10天的统计数据
    @Override
    public Map<String,Integer[]> equStatus4TenDay(){
        String today = DateUtils.getDate();
        List<Equipment> equipmentList=equipmentMapper.selectEquipmentList(null);
        Map<String,Integer[]> map=new LinkedHashMap<>();
        String tenDay=DateUtils.getDate();
        for(int i=-10;i<0;i++){
            Integer[] status=new Integer[]{0,0,0,0,0};
            for(Equipment equ:equipmentList){
                int intM=0;
                List<Map<String,Object>> mapList=jdbcTemplate.queryForList("select s.status from mes_statistics_equ s WHERE create_date='"+tenDay+"' and equ_id="+equ.getId());
                if(mapList.size()>0){
                    intM=Integer.parseInt(mapList.get(0).get("STATUS").toString());
                }
                status[intM]++;
            }
            map.put(tenDay,status);
            tenDay=DateUtils.parseDateToStr("yyyy-MM-dd",DateUtils.addDays(new Date(),i));
        }
        return map;
    }

    public static void main(String[] args) {
        System.out.println(DateUtils.parseDateToStr("yyyy-MM-dd",DateUtils.addDays(new Date(),-10)));
    }
}
