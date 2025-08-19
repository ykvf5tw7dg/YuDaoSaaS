package com.ruoyi.mes.report.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.mes.report.domain.dto.CollectDTO;
import com.ruoyi.mes.report.domain.dto.CollectOtherDTO;
import com.ruoyi.mes.report.domain.po.Collect;
import com.ruoyi.mes.report.domain.vo.CollectVO;
import com.ruoyi.mes.report.mapper.CollectMapper;
import com.ruoyi.mes.report.service.CollectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by FanXY on 2024/9/12
 */
@Service
@RequiredArgsConstructor
@Transactional
public class CollectServiceImpl implements CollectService {

    private final CollectMapper collectMapper;

    @Override
    public List<Collect> listCollect(Collect collect) {
        List<Collect> list = collectMapper.listCollect(collect);
        list.forEach(item-> {
            CollectDTO collectDTO = JSON.parseObject(item.getRemark(), CollectDTO.class);
            item.setCollectDTO(collectDTO);
        });
        return list;
    }

    @Override
    public Collect getCollect(Long id, String tableName) {
        return collectMapper.getCollect(id, tableName);
    }

    @Override
    public Collect getCollectByBarCode(String barCode, String tableName) {
        return null;
    }

    @Override
    public int insertCollect(Collect collect) {
        return 0;
    }

    @Override
    public int updateCollect(CollectVO collectVO,String tableName) {
        int i = 0;
        String remark = JSON.toJSONString(collectVO.getCollectDTO());
        Collect collect = new Collect();
        collect.setId(collectVO.getId());
        collect.setRemark(remark);
        collect.setTableName(tableName);
        collect.setUpdateTime(DateUtil.now());
        collect.setWorkStatus(collectVO.getCollectDTO().getWorkStatus());
        collect.setMesCode(collectVO.getCollectDTO().getMacNo());
        if (collectMapper.updateCollectBase(collect) > 0){
            i = collectMapper.updateCollectBaseEntry(collect);
        }
        List<Map<String, Object>> mapList = new ArrayList<>();
        Field[] fields = collectVO.getCollectDTO().getClass().getDeclaredFields();
        for (Field field : fields) {
            try{
                field.setAccessible(true);
                Object o = field.get(collectVO.getCollectDTO());
                if (o != null && !"updateTime".equals(field.getName())){
                    addMapList(collectVO.getId(),field.getName(),o,mapList);
                }
            }catch (IllegalAccessException e){
                e.printStackTrace();
                return 0;
            }
        }
        for (Map<String, Object> item : mapList) {
            CollectOtherDTO otherDTO = new CollectOtherDTO();
            otherDTO.setId(Long.valueOf(item.get("id").toString()));
            otherDTO.setFieldId(item.get("fieldId").toString());
            otherDTO.setFieldValue(item.get("fieldValue").toString());
            otherDTO.setUpdateTime(item.get("updateTime").toString());
            if (collectMapper.updateCollectOther(otherDTO) > 0){
                if (i > 0){
                    String today = DateUtil.today();
                    String otherName = "mes_collect_other_" + today.substring(2, 4)+today.substring(5, 7);
                    otherDTO.setTableName(otherName);
                    i = collectMapper.updateCollectOtherEntry(otherDTO);
                }
            }
        }
        return i;
    }

    @Override
    public int deleteCollect(String ids) {

        return 0;
    }

    @Override
    public List<CollectOtherDTO> listByA1(String tableName) {
        return collectMapper.listByA1(tableName);
    }

    @Override
    public List<CollectOtherDTO> listByA2(String tableName) {
        return collectMapper.listByA2(tableName);
    }

    private void addMapList(Long id,String fieldId,Object fieldValue,List<Map<String, Object>> mapList){
        Map<String, Object> map = new HashMap<>();
        map.put("id",id);
        map.put("fieldId",fieldId);
        map.put("fieldValue",fieldValue);
        map.put("updateTime",DateUtil.today());
        mapList.add(map);
    }

}
