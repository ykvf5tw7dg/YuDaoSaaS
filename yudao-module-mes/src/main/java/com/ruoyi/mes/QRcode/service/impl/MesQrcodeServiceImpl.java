package com.ruoyi.mes.QRcode.service.impl;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.extra.qrcode.QrCodeUtil;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.QRcode.domain.MesQrcode;
import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import com.ruoyi.mes.QRcode.mapper.MesQrcodeInfoMapper;
import com.ruoyi.mes.QRcode.mapper.MesQrcodeMapper;
import com.ruoyi.mes.QRcode.service.IMesQrcodeService;
import com.ruoyi.mes.QRcode.util.BarcodeToPdf;
import com.ruoyi.mes.report.domain.po.Collect;
import com.ruoyi.mes.util.BarCodeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

/**
 * 二维码Service业务层处理
 *
 * @author ruoyi
 * @date 2024-12-05
 */
@Service
public class MesQrcodeServiceImpl implements IMesQrcodeService {
    @Autowired
    private MesQrcodeMapper mesQrcodeMapper;

    @Autowired
    private MesQrcodeInfoMapper mesQrcodeInfoMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 查询二维码
     *
     * @param id 二维码主键
     * @return 二维码
     */
    @Override
    public MesQrcode selectMesQrcodeById(Long id) {
        return mesQrcodeMapper.selectMesQrcodeById(id);
    }


    @Override
    public List<MesQrcode> selectMesQrcodeByCode(String code) {
        return mesQrcodeMapper.selectMesQrcodeByCode(code);
    }


    /**
     * 查询二维码列表
     *
     * @param mesQrcode 二维码
     * @return 二维码
     */
    @Override
    public List<MesQrcode> selectMesQrcodeList(MesQrcode mesQrcode) {
        return mesQrcodeMapper.selectMesQrcodeList(mesQrcode);
    }

    /**
     * 新增二维码
     * 011 28 0000001 -----011 是企业代码  28 是气瓶类型  0000001 是序列号 百万位
     *
     * @param mesQrcode 二维码
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertMesQrcode(MesQrcode mesQrcode) {
        String createBy = ShiroUtils.getLoginName();
        //TODO  查询当前最高序列号
        int type = checkSort(mesQrcode.getProductId(), mesQrcode.getRemark());
        if (type != 0) return type;
        //主表创建
        mesQrcode.setCreateTime(DateUtils.getNowDate());
        String format = DateUtil.format(DateUtils.getNowDate(), "yyyyMMddHHmmss");
        mesQrcode.setCode(format);
        mesQrcodeMapper.insertMesQrcode(mesQrcode);

        //根据 数量创建Info表
        int sort = Integer.parseInt(mesQrcode.getRemark());
        String productId = mesQrcode.getProductCode();
        int num = mesQrcode.getNum().intValue();
        String brPath = "D:\\br\\";
        File directory1 = new File(brPath);
        if (!directory1.exists()) {
            directory1.mkdir();
        }
        String qrPath = "D:\\qr\\";
        File directory2 = new File(qrPath);
        if (!directory2.exists()) {
            directory2.mkdir();
        }
        List<MesQrcodeInfo> qrList = new ArrayList<>();
        List<BufferedImage> images = new ArrayList<>();
        List<String> paths = new ArrayList<>();
        String code1 = "011" + String.format("%02d", Integer.parseInt(productId));
        String code2 = "011" + String.format("%02d", Integer.parseInt(productId)) + String.format("%07d", sort);
        MesQrcodeInfo mesQrcodeInfoMax = mesQrcodeInfoMapper.getMesQrcodeInfoMax(code1);
        if (mesQrcodeInfoMax != null) {
            BigDecimal bigDecimal1 = new BigDecimal(mesQrcodeInfoMax.getCode());
            BigDecimal bigDecimal2 = new BigDecimal(code2);
            if (bigDecimal1.compareTo(bigDecimal2) >= 0) {
                throw new RuntimeException("序号重复，请重新生成");
            }
        }

        for (int j = 0; j < num; j++) {
            MesQrcodeInfo mesQrcodeInfo = new MesQrcodeInfo();
            mesQrcodeInfo.setLineId(mesQrcode.getLineId());
            mesQrcodeInfo.setLineName(mesQrcode.getLineName());
            mesQrcodeInfo.setTypeId(mesQrcode.getTypeId());
            String sortTemp = String.format("%07d", sort);
            String code = "011" + String.format("%02d", Integer.parseInt(productId)) + sortTemp;

            // 校验数据库中是否存在相同的code
//            List<MesQrcodeInfo> list = mesQrcodeInfoMapper.selectMesQrcodeInfoByQrcode(code);
//            if (list.size() > 0) {
//                throw new RuntimeException("序号" + list.get(0).getCode() + "重复，请重新生成");
//            }
            mesQrcodeInfo.setRemark(sortTemp);
            mesQrcodeInfo.setProductId(mesQrcode.getProductId());
            mesQrcodeInfo.setProductType(mesQrcode.getProductType());
            mesQrcodeInfo.setCode(code);
//            mesQrcodeInfo.setTypeId(mesQrcode.getTypeId());
            //TODO  生成图片
//            String br = brPath + code;
//            BufferedImage image = BarCodeUtil.getBarCodeWithWords(code,
//                    null);
            String path = brPath + code + ".png";
//            paths.add(path);
//            images.add(image);
//            try {
//                File outputFile = new File(path);
//                ImageIO.write(image, "png", outputFile);
            mesQrcodeInfo.setBarPath(path);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }

            // 生成指定url对应的二维码到文件，宽和高都是300像素
            String qr = qrPath + code + ".png";
            String url = "http://wfmes.jsmszg.cn:88/";
//            QrCodeUtil.generate(url + code, 300, 300, FileUtil.file(qr));
            mesQrcodeInfo.setQrPath(qr);
            mesQrcodeInfo.setQrId(mesQrcode.getId());
            mesQrcodeInfo.setQrCode(format);
            mesQrcodeInfo.setCreateBy(createBy);
            qrList.add(mesQrcodeInfo);
//            mesQrcodeInfoMapper.insertMesQrcodeInfo(mesQrcodeInfo);
            sort++;
        }

//        for (int i = 0; i < images.size(); i++) {
//            final BufferedImage image = images.get(i);
//            final String path = paths.get(i);
//            executorService.submit(new ImageWriteTask(image, path));
//        }
        mesQrcodeInfoMapper.batchMesQrCodeInfo(qrList);
//        return mesQrcodeMapper.insertMesQrcode(mesQrcode);
        return 1;
    }

    @Override
    public int exportPdf(Long id) {

        List<MesQrcodeInfo> list = mesQrcodeInfoMapper.listInfoByQrId(id);
//        List<String> listCode = list.stream().map(MesQrcodeInfo::getCode).collect(Collectors.toList());

        return BarcodeToPdf.toPdf(list);
    }

    //检验序列号是否正确
    public int checkSort(String productId, String remark) {
        MesQrcodeInfo mesQrcodeInfo = mesQrcodeInfoMapper.selectMesQrcodeInfoByProductId(productId);
        if (null == mesQrcodeInfo) return 0; // 可以
        int max = Integer.parseInt(mesQrcodeInfo.getRemark());
        int temp = Integer.parseInt(remark);
        if (max < temp) {
            return 0; //
        } else {
            return max; //
        }
    }

    public static String incrementString(String sort) {
        int intValue = Integer.parseInt(sort);
        intValue++;
        return String.format("%07d", intValue); // 格式化为7位数字，不足部分用0填充
    }

    /**
     * 修改二维码
     *
     * @param mesQrcode 二维码
     * @return 结果
     */

    @Override
    public int updateMesQrcode(MesQrcode mesQrcode) {
        mesQrcode.setUpdateTime(DateUtils.getNowDate());
        return mesQrcodeMapper.updateMesQrcode(mesQrcode);
    }

    /**
     * 批量删除二维码
     *
     * @param ids 需要删除的二维码主键
     * @return 结果
     */
    @Override
    public int deleteMesQrcodeByIds(String ids) {
        String[] strArray = Convert.toStrArray(ids);
        String id = strArray[0];
        jdbcTemplate.update("delete from mes_qrcode_info where qr_id = ? ", id);
        return mesQrcodeMapper.deleteMesQrcodeByIds(strArray);
    }

    /**
     * 删除二维码信息
     *
     * @param id 二维码主键
     * @return 结果
     */
    @Override
    public int deleteMesQrcodeById(Long id) {
        return mesQrcodeMapper.deleteMesQrcodeById(id);
    }

}
