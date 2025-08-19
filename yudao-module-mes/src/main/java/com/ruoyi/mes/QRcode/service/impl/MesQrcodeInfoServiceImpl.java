package com.ruoyi.mes.QRcode.service.impl;


import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import com.ruoyi.mes.QRcode.mapper.MesQrcodeInfoMapper;
import com.ruoyi.mes.QRcode.service.IMesQrcodeInfoService;
import com.ruoyi.mes.mission.domain.MesMissionInfo;
import com.ruoyi.mes.mission.service.IMesMissionInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * 二维码Service业务层处理
 *
 * @author ruoyi
 * @date 2024-12-06
 */
@Service
public class MesQrcodeInfoServiceImpl implements IMesQrcodeInfoService {
    @Autowired
    private MesQrcodeInfoMapper mesQrcodeInfoMapper;

    @Autowired
    private IMesMissionInfoService mesMissionInfoService;

    @Autowired
    private IMesQrcodeInfoService mesQrcodeInfoService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 查询二维码
     *
     * @param id 二维码主键
     * @return 二维码
     */
    @Override
    public MesQrcodeInfo selectMesQrcodeInfoById(Long id) {
        return mesQrcodeInfoMapper.selectMesQrcodeInfoById(id);
    }

    /**
     * 查询二维码列表
     *
     * @param mesQrcodeInfo 二维码
     * @return 二维码
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<MesQrcodeInfo> selectMesQrcodeInfoList(MesQrcodeInfo mesQrcodeInfo) {
        List<MesQrcodeInfo> mesQrcodeInfoList = mesQrcodeInfoMapper.selectMesQrcodeInfoList(mesQrcodeInfo);
//        for (MesQrcodeInfo qrcodeInfo : mesQrcodeInfoList) {
//            String typeId = qrcodeInfo.getTypeId();
//            List<Map<String, Object>> maps = jdbcTemplate.queryForList("select type from mes_cylinder_type where id = ? ", typeId);
//            if (maps.size() > 0) {
//                qrcodeInfo.setTypeId(typeId);
//            }
//            MesMissionInfo mesMissionInfo = new MesMissionInfo();
//            mesMissionInfo.setPrCode(qrcodeInfo.getCode());
//            List<MesMissionInfo> mesMissionInfoList = mesMissionInfoService.selectMesMissionInfoList(mesMissionInfo);
//            if (mesMissionInfoList.size() ==  0) {
//                qrcodeInfo.setCraft("铆颈");
//                mesQrcodeInfoService.updateMesQrcodeInfo(qrcodeInfo);
//            }else {
//                mesMissionInfo = mesMissionInfoList.get(0);
//                if (mesMissionInfo.getWeight() != null && StringUtils.isNotEmpty(mesMissionInfo.getPrCode()) && StringUtils.isEmpty(mesMissionInfo.getValveCode())){
//                    qrcodeInfo.setCraft("上角阀");
//                    mesQrcodeInfoService.updateMesQrcodeInfo(qrcodeInfo);
//                }else {
//                    qrcodeInfo.setCraft("下线");
//                    mesQrcodeInfoService.updateMesQrcodeInfo(qrcodeInfo);
//                }
//            }
//        }
        return mesQrcodeInfoList;
    }

    /**
     * 新增二维码
     *
     * @param mesQrcodeInfo 二维码
     * @return 结果
     */
    @Override
    public int insertMesQrcodeInfo(MesQrcodeInfo mesQrcodeInfo) {
        mesQrcodeInfo.setCreateTime(DateUtils.getNowDate());
        return mesQrcodeInfoMapper.insertMesQrcodeInfo(mesQrcodeInfo);
    }

    /**
     * 修改二维码
     *
     * @param mesQrcodeInfo 二维码
     * @return 结果
     */
    @Override
    public int updateMesQrcodeInfo(MesQrcodeInfo mesQrcodeInfo) {
        mesQrcodeInfo.setUpdateTime(DateUtils.getNowDate());
        return mesQrcodeInfoMapper.updateMesQrcodeInfo(mesQrcodeInfo);
    }

    /**
     * 批量删除二维码
     *
     * @param ids 需要删除的二维码主键
     * @return 结果
     */
    @Override
    public int deleteMesQrcodeInfoByIds(String ids) {
        return mesQrcodeInfoMapper.deleteMesQrcodeInfoByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除二维码信息
     *
     * @param id 二维码主键
     * @return 结果
     */
    @Override
    public int deleteMesQrcodeInfoById(Long id) {
        return mesQrcodeInfoMapper.deleteMesQrcodeInfoById(id);
    }

    /**
     * 获取二维码详情
     *
     * @param code
     * @return
     */
    @Override
    public Map<String, Object> selectDetailsByCode(String code) {
        String sql = " SELECT \n" +
                " MQI.CODE as code, \n" +
                " MQI.QRCODE as qrCode, \n" +
                " MMI.LINE_NAME as lineName , \n" +
                " MQI.CREATE_TIME createTime,\n" +
                " MCT.id,\n" +
                " MCT.TYPE_NAME,\n" +
                " MCT.MANUFACTURING_PERMIT,\n" +
                " MCT.FILLING_MEDIUM,\n" +
                " MCT.SPECIFICATION_MODEL,\n" +
                " MCT.NOMINAL_VOLUME,\n" +
                " MCT.WALL_THICKNESS,\n" +
                " MCT.GAS_TIGHTNESS_PRESSURE,\n" +
                " MCT.HYDROSTATIC_PRESSURE,\n" +
                " MCT.UPDATE_TIME,\n" +
                " MCT.code_number as codeNumber,\n" +
                " MCT.img_path as imgPath,\n" +
                " MCT.max_number as maxNumber,\n" +
                " MCT.img_path2 as imgPath2,\n" +
                " MMI.number,\n" +
                " MMI.valve_code as valveCode,\n" +
                " mc.full_name as fullName,\n" +
                " mc.short_name as shortName,\n" +
                " mc.ownership_unit as ownershipUnit\n" +
                "        FROM MES_MISSION_INFO MMI\n" +
                "                 LEFT JOIN MES_QRCODE_INFO MQI ON MQI.code = MMI.pr_code\n" +
                "                 LEFT JOIN MES_CYLINDER_TYPE MCT on MQI.type_id = MCT.ID\n" +
                "                 LEFT JOIN mes_customer mc on mmi.customer_id = mc.id\n" +
                "        WHERE MQI.CODE = ?";
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql, code);
        if (ObjectUtil.isEmpty(maps)) return null;
        else return maps.get(0);
    }

    /**
     * 获取最大序列号
     *
     * @return
     */
    @Override
    public String getMaxNum(String codeHeader) {
//        List<Map<String, Object>> maps = jdbcTemplate.queryForList("SELECT LPAD(IFNULL(MAX(CODE) , 0) + 1, 12, '0') AS NUM FROM MES_QRCODE_INFO");
        if (ObjectUtil.isEmpty(codeHeader)) {
            return "";
        }
        List<Map<String, Object>> maps = jdbcTemplate.queryForList("SELECT MAX(CODE)  AS NUM FROM MES_QRCODE_INFO WHERE code like '" + codeHeader + "%'");
        if (maps.size() > 0 && ObjectUtil.isNotNull(maps.get(0).get("NUM"))) {
            String num = maps.get(0).get("NUM").toString();
            num = num.substring(num.length() - 7);
            return num;
        }
        return "";
    }
}
