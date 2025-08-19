package com.ruoyi.mes.mission.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.common.service.ValveRest;
import com.ruoyi.mes.mission.domain.MesMissionInfo;
import com.ruoyi.mes.mission.mapper.MesMissionInfoMapper;
import com.ruoyi.mes.mission.service.IMesMissionInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.mission.mapper.MesMissionMapper;
import com.ruoyi.mes.mission.domain.MesMission;
import com.ruoyi.mes.mission.service.IMesMissionService;
import com.ruoyi.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

/**
 * 生产任务Service业务层处理
 * 
 * @author machi
 * @date 2024-12-06
 */
@Service
public class MesMissionServiceImpl implements IMesMissionService 
{
    @Autowired
    private MesMissionMapper mesMissionMapper;

    @Autowired
    private MesMissionInfoMapper mesMissionInfoMapper;
    @Autowired
    private ValveRest valveRest;
    @Autowired
    private IMesMissionInfoService mesMissionInfoService;


    /**
     * 查询生产任务
     * 
     * @param id 生产任务主键
     * @return 生产任务
     */
    @Override
    public MesMission selectMesMissionById(Long id)
    {
        return mesMissionMapper.selectMesMissionById(id);
    }

    @Override
    public MesMission getImgByCode(String code) {
        return mesMissionMapper.getImgByCode(code);
    }

    /**
     * 查询生产任务列表
     * 
     * @param mesMission 生产任务
     * @return 生产任务
     */
    @Override
    public List<MesMission> selectMesMissionList(MesMission mesMission)
    {
        return mesMissionMapper.selectMesMissionList(mesMission);
    }

    /**
     * 新增生产任务
     * 
     * @param mesMission 生产任务
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertMesMission(MesMission mesMission)
    {
        int i = mesMissionMapper.insertMesMission(mesMission);
        if (i > 0) {
            // 新增后直接开工
            mesMissionInfoService.startWorkMesMissionInfo(mesMission.getId());
        }
        return 1;
    }

    /**
     * 修改生产任务
     * 
     * @param mesMission 生产任务
     * @return 结果
     */
    @Override
    public int updateMesMission(MesMission mesMission)
    {
        return mesMissionMapper.updateMesMission(mesMission);
    }

    /**
     * 批量删除生产任务
     * 
     * @param ids 需要删除的生产任务主键
     * @return 结果
     */
    @Override
    public int deleteMesMissionByIds(String ids) {
        String[] strArray = Convert.toStrArray(ids);
        MesMissionInfo mesMissionInfo = new MesMissionInfo();
        String alreadyUsedNumbers = "";
        for (String s : strArray) {
            mesMissionInfo.setMissionId(s);
            List<MesMissionInfo> mesMissionInfoList = mesMissionInfoService.selectMesMissionInfoList(mesMissionInfo);
            if (!mesMissionInfoList.isEmpty()) {
                        alreadyUsedNumbers = mesMissionInfoList.stream()
                        .filter(missionInfo -> missionInfo.getWeight() != null)
                        .map(missionInfo -> missionInfo.getNumber().toString())
                        .collect(Collectors.joining(", "));
            }
        }
        if (StringUtils.isNotEmpty(alreadyUsedNumbers)) {
            throw new RuntimeException("序号:" + alreadyUsedNumbers + "，已绑定了数据，不能删除！");
        }
        int i = mesMissionInfoMapper.deleteMesMissionInfoByMissionIds(Convert.toStrArray(ids));
        if (i > 0) {
            mesMissionMapper.deleteMesMissionByIds(Convert.toStrArray(ids));
        }
        return 1;
    }

    /**
     * 删除生产任务信息
     * 
     * @param id 生产任务主键
     * @return 结果
     */
    @Override
    public int deleteMesMissionById(Long id)
    {
        return mesMissionMapper.deleteMesMissionById(id);
    }

    @Override
    public List<MesMissionInfo> selectMesMissionInfoByMissionId(Long missionId) {
        MesMission mesMission = mesMissionMapper.selectMesMissionById(missionId);
        if (mesMission == null) {
            throw new RuntimeException("未找到对应生产任务");
        }
        MesMissionInfo mesMissionInfo = new MesMissionInfo();
        mesMissionInfo.setMissionId(String.valueOf(mesMission.getId()));
        List<MesMissionInfo> mesMissionInfoList = mesMissionInfoMapper.selectMesMissionInfoList(mesMissionInfo);
        if (mesMissionInfoList.size() > 0) {
            return mesMissionInfoList;
        }
        return Collections.emptyList();
    }

}
