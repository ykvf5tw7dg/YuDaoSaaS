package com.ruoyi.mes.mission.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.mission.domain.MesMission;
import com.ruoyi.mes.mission.domain.MesMissionInfo;
import com.ruoyi.mes.mission.mapper.MesMissionInfoMapper;
import com.ruoyi.mes.mission.mapper.MesMissionMapper;
import com.ruoyi.mes.mission.service.IMesMissionInfoService;
import com.ruoyi.mes.sensor.service.impl.MesSensorServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 生产任务明细表Service业务层处理
 *
 * @author machi
 * @date 2024-12-10
 */
@Service
public class MesMissionInfoServiceImpl implements IMesMissionInfoService {
    @Autowired
    private MesMissionInfoMapper mesMissionInfoMapper;

    @Autowired
    private MesMissionMapper mesMissionMapper;
    @Autowired
    private MesSensorServiceImpl mesSensorServiceImpl;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 查询生产任务明细表
     *
     * @param id 生产任务明细表主键
     * @return 生产任务明细表
     */
    @Override
    public MesMissionInfo selectMesMissionInfoById(Long id) {
        return mesMissionInfoMapper.selectMesMissionInfoById(id);
    }

    /**
     * 查询生产任务明细表列表
     *
     * @param mesMissionInfo 生产任务明细表
     * @return 生产任务明细表
     */
    @Override
    public List<MesMissionInfo> selectMesMissionInfoList(MesMissionInfo mesMissionInfo) {
        return mesMissionInfoMapper.selectMesMissionInfoList(mesMissionInfo);
    }

    /**
     * 根绝prCode 查询
     * @param code
     * @return
     */
    @Override
    public MesMissionInfo getInfoByCode(String code) {
        return mesMissionInfoMapper.getInfoByCode(code);
    }

    @Override
    public Integer getMissionInfoCount(MesMissionInfo info) {
        return mesMissionInfoMapper.getMissionInfoCount(info);
    }

    /**
     * 新增生产任务明细表
     *
     * @param mesMissionInfo 生产任务明细表
     * @return 结果
     */
    @Override
    public int insertMesMissionInfo(MesMissionInfo mesMissionInfo) {
        int i = mesMissionInfoMapper.insertMesMissionInfo(mesMissionInfo);
        if (i > 0) {
            System.out.println(mesMissionInfo.getId());
        }
        return 0;
    }

    /**
     * 修改生产任务明细表
     *
     * @param mesMissionInfo 生产任务明细表
     * @return 结果
     */
    @Override
    public int updateMesMissionInfo(MesMissionInfo mesMissionInfo) {
        return mesMissionInfoMapper.updateMesMissionInfo(mesMissionInfo);
    }

    /**
     * 批量删除生产任务明细表
     *
     * @param ids 需要删除的生产任务明细表主键
     * @return 结果
     */
    @Override
    public int deleteMesMissionInfoByIds(String ids) {
        return mesMissionInfoMapper.deleteMesMissionInfoByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除生产任务明细表信息
     *
     * @param id 生产任务明细表主键
     * @return 结果
     */
    @Override
    public int deleteMesMissionInfoById(Long id) {
        return mesMissionInfoMapper.deleteMesMissionInfoById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void startWorkMesMissionInfo(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("任务单ID不能为空");
        }
        // 开工前先将任务单的状态修改成已开工
        MesMission mesMission = new MesMission();
        mesMission.setId(id);
        mesMission.setStatus("1");
        int result = mesMissionMapper.updateMesMission(mesMission);
        if (result > 0) {
            // 根据任务单序号来新增任务明细
            mesMission = mesMissionMapper.selectMesMissionById(id);
            if (mesMission == null) {
                throw new RuntimeException("未找到ID为 " + id + " 的任务单");
            }
            String numberRange = mesMission.getNumberRange();
            long number = 0;
            if (StringUtils.isNotEmpty(numberRange)) {
                number = Long.valueOf(numberRange.split("-")[0].trim());
            }

            int num = Integer.parseInt(mesMission.getNum().toString());
            // 校验 number 是否已经存在
            Set<String> insertNumbers = new LinkedHashSet<>();
            for (int i = 0; i < num; i++) {
                String formattedNumber = String.format("%012d", number + i);
                insertNumbers.add(formattedNumber);
            }

            // 查询已存在的 number
            List<MesMissionInfo> mesMissionInfoList = mesMissionInfoMapper.selectMesMissionInfoByNumbers(insertNumbers);
            if (!mesMissionInfoList.isEmpty()) {
                String existingNumbers = mesMissionInfoList.stream()
                        .map(missionInfo -> missionInfo.getNumber().toString())
                        .collect(Collectors.joining(", "));
                throw new RuntimeException("序号:" + existingNumbers + "，已存在！请检查后重试！");
            }


            List<MesMissionInfo> missionInfoList = new ArrayList<>();
            for (String numb : insertNumbers) {
                MesMissionInfo mesMissionInfo = new MesMissionInfo();
                mesMissionInfo.setNumber(numb);
                mesMissionInfo.setMissionId(String.valueOf(id));
                mesMissionInfo.setLineName(mesMission.getLineName());
                mesMissionInfo.setLineId(mesMission.getLineId());
                missionInfoList.add(mesMissionInfo);
            }
            mesMissionInfoMapper.insertBatch(missionInfoList);
        }
    }

    @Override
    public int changeMissionInfoNum(MesMissionInfo missionInfo) {
        String number = missionInfo.getNumber();
        if (StringUtils.isNotEmpty(String.valueOf(missionInfo.getNumber()))) {
            String sql = "UPDATE MES_MISSION_INFO SET IS_CHANGE = 1, is_offline = '1',update_time = now() " +
                    "WHERE NUMBER = ? ";
            jdbcTemplate.update(sql, number);
            if (StringUtils.isNotEmpty(missionInfo.getMissionId())) {
                sql = "UPDATE mes_mission_info " +
                        "SET number = LPAD(number - 1, 12, '0') " +
                        "WHERE number > ? AND mission_id = ? ";
                jdbcTemplate.update(sql, missionInfo.getNumber(), missionInfo.getMissionId());
            }
            // 更新一下任务单的number
            MesMission mesMission = new MesMission();
            mesMission.setId(Long.valueOf(missionInfo.getMissionId()));
            List<MesMission> mesMissions = mesMissionMapper.selectMesMissionList(mesMission);
            if (mesMissions.size() > 0){
                Long num = mesMissions.get(0).getNum();
                mesMission.setNum(num - 1);
                mesMissionMapper.updateMesMission(mesMission);
            }
            return 1;
        }
        return 0;
    }

    @Override
    public int changeMissionInfoLine(MesMissionInfo missionInfo) {
        if (StringUtils.isNotEmpty(missionInfo.getLineId()) && StringUtils.isNotEmpty(missionInfo.getLineName())) {
            String sql = "UPDATE MES_MISSION_INFO SET LINE_ID = ? , LINE_NAME = ?, number = ? WHERE ID = ? ";
            jdbcTemplate.update(sql, missionInfo.getLineId(), missionInfo.getLineName(), missionInfo.getChangeNumber(), missionInfo.getId());
            return 1;
        }
        return 0;
    }

    @Override
    public String importData(List<MesMissionInfo> missionInfoList, String number) {
        if (StringUtils.isNull(missionInfoList) || missionInfoList.size() == 0) {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (MesMissionInfo mesMissionInfo : missionInfoList) {
            try {
                if (mesMissionInfo.getWeight() == null || mesMissionInfo.getNumber() == null){
                    continue;
                }
                int i = mesMissionInfoMapper.updateMesMissionInfoByNumber(mesMissionInfo);
                if (i > 0){
                    successNum++;
                }
                successMsg.append("<br/>" + successNum + "、数据导入成功");
            } catch (Exception e) {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据导入失败：";
                failureMsg.append(msg + e.getMessage());
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public String getMaxNum(String batchCode) {
        if (ObjectUtil.isEmpty(batchCode)) {
            return "";
        }
        String sql  = "SELECT LPAD(IFNULL(MAX(NUMBER), 0), 12, '0') AS NUM FROM MES_MISSION_INFO where mission_id = (select id from mes_mission where batch_code = ?)";
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql, batchCode);
        if (maps.size() > 0 && ObjectUtil.isNotNull(maps.get(0).get("NUM"))) {
            String num = maps.get(0).get("NUM").toString();
            num = num.substring(num.length() - 3);
            if (Integer.parseInt(num) > 502) {
                return "502";
            }
            return num;
        }
        return "";
    }

    @Override
    public List<MesMissionInfo> listInfoByIsOffline() {
        return mesMissionInfoMapper.listInfoByIsOffline();
    }

    @Override
    public List<MesMissionInfo> getinfoLastList(Long missionId) {
        return mesMissionInfoMapper.getinfoLastList(missionId);
    }
}
