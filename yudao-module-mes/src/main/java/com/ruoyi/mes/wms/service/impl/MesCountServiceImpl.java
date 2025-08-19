package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.total.collect.domain.MesCollect;
import com.ruoyi.mes.total.collect.service.MesCollectService;
import com.ruoyi.mes.total.collectLine.domain.MesCollectLine;
import com.ruoyi.mes.total.equCollect.domain.EquCollect;
import com.ruoyi.mes.wms.service.IMesCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 入库Service业务层处理
 *
 * @author ruoyi
 * @date 2024-12-16
 */
@Service
public class MesCountServiceImpl implements IMesCountService {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private MesCollectService mesCollectService;

    @Override
    public Map<String, Object> countStockInProductScannedNum() {
        Map<String, Object> map = new HashMap<>();
        String sql = "select count(*) as scannedNum from mes_mission_info where scanned = '1' and date(create_time) = curdate()";
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql);
        map.put("scannedNum", maps.get(0).get("scannedNum") == null ? 0 : maps.get(0).get("scannedNum"));
        sql = "select count(*) stockInNum from mes_wms_stock where date(update_time) = curdate() ";
        maps = jdbcTemplate.queryForList(sql);
        map.put("stockInNum", maps.get(0).get("stockInNum") == null ? 0 : maps.get(0).get("stockInNum"));
        sql = "select count(*) as productNum from mes_mission where date(create_time) = curdate() ";
        maps = jdbcTemplate.queryForList(sql);
        map.put("productNum", maps.get(0).get("productNum") == null ? 0 : maps.get(0).get("productNum"));
        return map;
    }

    @Override
    public Map<String, Object> countEquipmentData() {
        String sql = "select " +
                "    sum(case when status = 0 then 1 else 0 end) as offlineCount, " +
                "    sum(case when status = 1 then 1 else 0 end) as runningCount, " +
                "    sum(case when status = 2 then 1 else 0 end) as standbyCount, " +
                "    sum(case when status = 3 then 1 else 0 end) as faultCount " +
                "from mes_equipment";
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql);
        Map<String, Object> map = new HashMap<>();
        map.put("offlineCount", maps.get(0).get("offlineCount") == null ? 0 : maps.get(0).get("offlineCount"));
        map.put("runningCount", maps.get(0).get("runningCount") == null ? 0 : maps.get(0).get("runningCount"));
        map.put("standbyCount", maps.get(0).get("standbyCount") == null ? 0 : maps.get(0).get("standbyCount"));
        map.put("faultCount", maps.get(0).get("faultCount") == null ? 0 : maps.get(0).get("faultCount"));
        return map;
    }

    @Override
    public Map<String, List<MesCollect>> countSeamData() {
        // 获取当前月份 202412
        String month = DateUtils.dateTimeNow("yyyyMM");//202412
        month = month.substring(2, 6);
        String sql = "SELECT mes_code mesCode, DATE(update_time) AS updateDate, COUNT(*) AS productCount\n" +
                "FROM (\n" +
                "         SELECT mes_code, update_time\n" +
                "         FROM mes_collect_base_" + month + "\n" +
                "         WHERE DATE(update_time) IN (CURDATE(), CURDATE() - INTERVAL 1 DAY)\n" +
                "         GROUP BY mes_code, update_time\n" +
                "     ) AS s\n" +
                "GROUP BY mes_code, DATE(update_time)\n" +
                "ORDER BY updateDate DESC, CAST(mes_code AS SIGNED) ASC ";
        List<Map<String, Object>> maps = null;
        List<MesCollect> mesCollectList = new ArrayList<>();
        try {
            maps = jdbcTemplate.queryForList(sql);
        } catch (DataAccessException e) {
            throw new RuntimeException("选择月份未创建数据！");
        }
        for (Map<String, Object> map : maps) {
            MesCollect mesCollect = new MesCollect();
            Date updateTime = (Date) map.get("updateDate");
            String mesCode = (String) map.get("mesCode");
            Long productCount = (Long) map.get("productCount");
            mesCollect.setMesCode(mesCode);
            mesCollect.setProductCount(productCount);
            mesCollect.setUpdateTime(updateTime);
            mesCollectList.add(mesCollect);
        }

        // 获取当前日期和昨天的日期
        Date today = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_YEAR, -1);
        Date yesterday = calendar.getTime();

        Map<String, List<MesCollect>> collect = mesCollectList.stream()
                .collect(Collectors.groupingBy(mesCollect -> {
                    Date updateTime = mesCollect.getUpdateTime();
                    if (DateUtils.isSameDay(updateTime, today)) {
                        return "today";
                    } else if (DateUtils.isSameDay(updateTime, yesterday)) {
                        return "yesterday";
                    } else {
                        return "";
                    }
                }));
        return collect;
    }

    @Override
    public Map<String, List<MesCollectLine>> countSeamLineData() {
        // 获取当前月份 202412
        String month = DateUtils.dateTimeNow("yyyyMM");//202412
        month = month.substring(2, 6);
        String sql = "SELECT DATE(UPDATETIME) AS UPDATETIME, " +
                "       MESCODEGROUP, " +
                "       COUNT(*) AS TOTALCOUNT " +
                "FROM ( " +
                "         SELECT UPDATE_TIME AS UPDATETIME, " +
                "                CASE" +
                "                    WHEN MES_CODE IN (1, 2, 3, 4) THEN 'FIRSTLINE'" +
                "                    WHEN MES_CODE IN (5, 6, 7, 8, 9, 10) THEN 'SECONDLINE' " +
                "                    WHEN MES_CODE IN (11, 12, 13, 14, 15, 16) THEN 'THIRDLINE' " +
                "                    ELSE MES_CODE " +
                "                    END AS MESCODEGROUP " +
                "         FROM MES_COLLECT_BASE_" + month +
                "         WHERE DATE(UPDATE_TIME) >= CURDATE() - INTERVAL 4 DAY " +
                "     ) AS SUBQUERY " +
                "GROUP BY MESCODEGROUP, DATE(UPDATETIME) " +
                "ORDER BY DATE(UPDATETIME) DESC, " +
                "         MESCODEGROUP ASC";
        List<MesCollectLine> mesCollectLineList = new ArrayList<>();
        List<Map<String, Object>> maps = null;
        try {
            maps = jdbcTemplate.queryForList(sql);
        } catch (DataAccessException e) {
            throw new RuntimeException("选择月份未创建数据！");
        }
        for (Map<String, Object> map : maps) {
            MesCollectLine mesCollectLine = new MesCollectLine();
            mesCollectLine.setUpdateTime((Date) map.get("updateTime"));
            mesCollectLine.setProductionLine((String) map.get("mesCodeGroup"));
            mesCollectLine.setProductionLineCount((Long) map.get("totalCount"));
            mesCollectLineList.add(mesCollectLine);
        }


        Map<String, List<MesCollectLine>> collect = mesCollectLineList.stream()
                .collect(Collectors.groupingBy(MesCollectLine::getProductionLine));
        return collect;
    }

    @Override
    public Map<String, List<EquCollect>> countEquData() {
        String month = DateUtils.dateTimeNow("yyyyMM");//202412
        month = month.substring(2, 6);
        String sql = "SELECT EQUCODE as equCode, DATE(CREATETIME) AS CREATETIME, COUNT(*) AS PRODUCTCOUNT " +
                "FROM MES_RECEPT_IMAGE_" + month +
                " WHERE DATE(CREATETIME) IN (CURDATE() - INTERVAL 1 DAY, CURDATE()) " +
                "GROUP BY EQUCODE, DATE(CREATETIME) " +
                "ORDER BY DATE(CREATETIME) DESC, EQUCODE ASC ";
        List<EquCollect> equCollectList = new ArrayList<>();
        List<Map<String, Object>> maps = null;
        try {
            maps = jdbcTemplate.queryForList(sql);
        } catch (DataAccessException e) {
            throw new RuntimeException("当前月份未创建数据！");
        }
        for (Map<String, Object> map : maps) {
            EquCollect collect = new EquCollect();
            String equCode = (String) map.get("equCode");
            Date createTime = (Date) map.get("createTime");
            Long productCount = (Long) map.get("productCount");
            collect.setEquCode(equCode);
            collect.setCreateTime(createTime);
            collect.setProductCount(productCount);
            equCollectList.add(collect);
        }
        // 获取当前日期和昨天的日期
        Date today = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_YEAR, -1);
        Date yesterday = calendar.getTime();

        Map<String, List<EquCollect>> collect = equCollectList.stream()
                .collect(Collectors.groupingBy(mesCollect -> {
                    Date createTime = mesCollect.getCreateTime();
                    if (DateUtils.isSameDay(createTime, today)) {
                        return "today";
                    } else if (DateUtils.isSameDay(createTime, yesterday)) {
                        return "yesterday";
                    } else {
                        return "";
                    }
                }));
        return collect;
    }
}
