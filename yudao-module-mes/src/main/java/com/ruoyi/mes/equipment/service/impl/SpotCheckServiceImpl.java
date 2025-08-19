package com.ruoyi.mes.equipment.service.impl;

import cn.hutool.core.util.IdUtil;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.mes.equipment.domain.MainTain;
import com.ruoyi.mes.equipment.domain.SpotCheck;
import com.ruoyi.mes.equipment.domain.SpotcheckConfig;
import com.ruoyi.mes.equipment.mapper.MainTainMapper;
import com.ruoyi.mes.equipment.mapper.SpotCheckMapper;
import com.ruoyi.mes.equipment.mapper.SpotcheckConfigMapper;
import com.ruoyi.mes.equipment.service.ISpotCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * 公告 服务层实现
 *
 * @author ruoyi
 * @date 2018-06-25
 */
@Service
@Transactional
public class SpotCheckServiceImpl implements ISpotCheckService
{
    @Autowired
    private SpotCheckMapper spotCheckMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private MainTainMapper mainTainMapper;
    @Autowired
    private SpotcheckConfigMapper spotcheckConfigMapper;

    private static int count = 0;
    private static LocalDate tomorrow = LocalDate.now().plus(1,ChronoUnit.DAYS);
    /**
     * 查询公告信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    @Override
    public SpotCheck selectSpotCheckById(Long id)
    {
        return spotCheckMapper.selectSpotCheckById(id);
    }

    /**
     * 查询公告列表
     *
     * @param spotCheck 设备信息
     * @return 设备集合
     */
    @Override
    public List<SpotCheck> selectSpotCheckList(SpotCheck spotCheck)
    {
        return spotCheckMapper.selectSpotCheckList(spotCheck);
    }

    /**
     * 新增公告
     *
     * @param spotCheck 设备信息
     * @return 结果
     */
    @Override
    public int insertSpotCheck(SpotCheck spotCheck)
    {
//        String status="1";
//        if("0".equals(spotCheck.getStatus())) {
//            status="2";
//        }
        //更新设备状态
        // jdbcTemplate.update("update mes_equipment set status='"+status+"' where id=" + spotCheck.getEquNameCode());
        String uuid = IdUtil.getSnowflakeNextIdStr();
        if(spotCheck.getMaintainStatus().equals("1")){
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            /*生成维修单号*/
            SimpleDateFormat sdf1 = new SimpleDateFormat("yyMMdd-HHmmss");
            Date date = new Date();
            String timeUUID = sdf1.format(date);
            Random random = new Random();
            int a = random.nextInt(90)+10;
            timeUUID = timeUUID + - + a;
            MainTain mainTain = new MainTain();
            mainTain.setEquName(spotCheck.getEquName());
            mainTain.setEquNameCode(spotCheck.getEquNameCode());
            mainTain.setContact(spotCheck.getContact());
            // mainTain.setWorkDate(spotCheck.getCreateTime());
            mainTain.setIdentCode(uuid);
            mainTain.setMaintainCode(timeUUID);
            String format = sdf.format(date);
            mainTain.setWorkDate(format);
            mainTainMapper.insertMainTain(mainTain);
        }

        LocalDate today = LocalDate.now();
        if (today.isEqual(tomorrow)){
            count = 0;
            tomorrow = LocalDate.now().plus(1,ChronoUnit.DAYS);
        }else{
            count++;
        }

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMdd");
        String format = dtf.format(today);
        String code = format + "T" + String.format("%03d",count);
        spotCheck.setOrderCode(code);
        int i = 0;
        /*判断是否存在点检记录*/
        if (count == 1){
            SpotCheck spotCheckByOrderCode = spotCheckMapper.getSpotCheckByOrderCode(code);
            if (spotCheckByOrderCode==null){
                spotCheck.setOrderCode(code);
            }else {
                SpotCheck spotCheckByTime = spotCheckMapper.getSpotCheckByTime();
                String orderCode = spotCheckByTime.getOrderCode();
                String afterCode = orderCode.substring(orderCode.indexOf("T")+1);
                Integer num = Integer.parseInt(afterCode)+1;
                String newCode = format + "T" + String.format("%03d",num);
                spotCheck.setOrderCode(newCode);
            }
        }
        i = spotCheckMapper.insertSpotCheck(spotCheck);
        if (i>0){
            Integer equId = spotCheck.getEquId();
            SpotcheckConfig spotcheckConfig = spotcheckConfigMapper.selectByEquId(equId);
            if (spotcheckConfig!=null){
                spotcheckConfig.setStatus(1);
                String workDateStr = spotCheck.getWorkDate();
                spotcheckConfig.setSpotTimeLast(workDateStr);
                DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate workDate = LocalDate.parse(workDateStr,dtf1);
                LocalDate localDate = workDate.plusDays(spotcheckConfig.getSpotcheckCycle());
                spotcheckConfig.setSpotTimeNext(localDate.format(dtf1));
                spotcheckConfigMapper.updateByPrimaryKeySelective(spotcheckConfig);
            }else {
                throw new ServiceException("请先配置点检设备");
            }
        }
        return i;
    }

    /**
     * 修改公告
     *
     * @param spotCheck 设备信息
     * @return 结果
     */
    @Override
    public int updateSpotCheck(SpotCheck spotCheck)
    {
//        String status="1";
//        if("0".equals(spotCheck.getStatus())) {
//            status="2";
//        }
//        //更新设备状态
//        jdbcTemplate.update("update mes_equipment set status='"+status+"' where equ_code=" + "'"+spotCheck.getEquNameCode()+"'");
        return spotCheckMapper.updateSpotCheck(spotCheck);
    }

    /**
     * 删除公告对象
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteSpotCheckByIds(String ids)
    {
        return spotCheckMapper.deleteSpotCheckByIds(Convert.toStrArray(ids));
    }

    /**
     * 一键审批
     *
     * @param ids
     * @return
     */
    @Override
    public int updStatus(List<Integer> ids) {
        return spotCheckMapper.updStatus(ids);
    }
}
