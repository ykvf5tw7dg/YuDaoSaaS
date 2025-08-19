package com.ruoyi.mes.common.rest;


import cn.hutool.core.date.DateUtil;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.ConfigService;
import com.ruoyi.mes.common.domain.Upload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.bind.annotation.*;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@EnableAsync
@Slf4j
@RequestMapping("/mes/recept/image")
public class ImageRest {


    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private ConfigService configService;


    @PostMapping("/upload")
    public Map<String, Object> upload(@RequestBody Upload upload) {
        String enabled = configService.getKey("system.caima.enabled");
        if (StringUtils.isEmpty(enabled) || "false".equals(enabled)) {
            Map<String, Object> map = new HashMap<>();
            map.put("msg", "接口未开启");
            addMsg("接口未开启", upload);
            return map;
        }
        try {
            Long imgId = upload.getImgID();
            String equCode = upload.getEquCode();
            String productNumber = upload.getProductNumber();
            String barCode = upload.getBarCode();
            String qrCode = upload.getQrCode();
            String valveCode = upload.getValveCode();
            String sendObject = upload.getSendObject();
            String emptyCode = upload.getEmptyCode();
            String imagePath = upload.getImagePath();
            String valveNumber = upload.getValveNumber();
            StringBuilder localPath = new StringBuilder();
            String imagePath1 = "";
            String imagePath2 = "";
            String imagePath3 = "";
            String imagePath4 = "";
            String imagePath5 = "";

            Map<String, Object> result = new HashMap<>();
            String time = DateUtils.getDate();//时间:2024-10-10
            String tableName = "mes_recept_image_" + time.substring(2, 4) + time.substring(5, 7);
            if (!existsTable(tableName)) {
                createTable(tableName);
            }

            //镂空编码,0否，1是
            String isRepeat = "0";//是否重复
            String isDeletion = "0";//是否缺失
            if (StringUtils.isNotEmpty(emptyCode)) {
                if (!isNumeric(emptyCode)) {
                    result.put("msg", "镂空编码存在非数字");
                    addMsg("镂空编码存在非数字", upload);
                    return result;
                }
                if (emptyCode.length() != 12) {
                    isDeletion = "1";
                }


                String start = "2409";
                String end = time.substring(2, 4) + time.substring(5, 7);
                // 解析起始和结束YearMonth（数值格式）
                int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
                int startMonth = Integer.parseInt(start.substring(2));
                YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

                int endYear = Integer.parseInt(end.substring(0, 2)) + 2000;
                int endMonth = Integer.parseInt(end.substring(2));
                YearMonth endYearMonth = YearMonth.of(endYear, endMonth);
//                 确保结束月份是包含的（因为isAfter不包括结束月份本身）
//                 如果需要不包含结束月份，可以将条件改为 !currentMonth.isEqual(endYearMonth)
                YearMonth currentMonth = startYearMonth;
                while (!currentMonth.isAfter(endYearMonth)) {
                    // 格式化输出为yyMM
                    String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
                    String queryTable = "mes_recept_image_" + formattedMonth;
                    if (existsTable(queryTable)) {
                        List<Map<String, Object>> mapList = jdbcTemplate
                                .queryForList("select id from " + queryTable + " where emptyCode = '" + emptyCode + "'");
                        if (mapList != null && mapList.size() > 0) {
                            isRepeat = "1";
                            break;
//                            mapList.forEach(map -> {
//                                int id = (int) map.get("id");
//                                jdbcTemplate.execute("update " + queryTable + " set isRepeat = '1' where id = '" + id + "'");
//                            });
                        }
                    }
                    currentMonth = currentMonth.plusMonths(1);
                }
            } else {
                result.put("msg", "镂空编码为空");
                addMsg("镂空编码为空", upload);
                return result;
            }


            File file1 = new File("D:\\");

            long freeSpace = file1.getFreeSpace();
            // 转换为MB
            double freeSpaceMB = freeSpace / (1024.0 * 1024.0);
            if (freeSpaceMB < 500) {
                result.put("msg", "磁盘剩余空间不足500MB");
                addMsg("磁盘剩余空间不足500MB", upload);
                return result;
            }

            if (!imagePath.isEmpty()) {
                String[] arg = imagePath.split(",", 5);
                imagePath1 = arg[0]; // 12位镂空码图片
                imagePath2 = arg[1]; // 阀门二维码图片
                imagePath3 = arg[2]; // 瓶身二维码图片
                imagePath4 = arg[3]; // 其他图片
                imagePath5 = arg[4]; // 其他图片
                for (String imageUrl : arg) {
                    if (!StringUtils.isEmpty(imageUrl)) {
                        int index = imageUrl.lastIndexOf("/");
                        String fileName = imageUrl.substring(index + 1);
                        String path = "D:\\recept\\image\\" + time.substring(0, 4) + "\\" + time.substring(5, 7) + "\\" + time.substring(8);
                        download(imageUrl, path, fileName);
                        localPath.append(path).append("\\").append(fileName).append(",");
                    }
                }
            } else {
                result.put("msg", "图片URL为空");
                addMsg("图片URL为空", upload);
                return result;
            }
//            String mes_id = "undefined";
//            if (StringUtils.isEmpty(qrCode)) {
//                result.put("msg", "二维码为空");
//                addMsg("二维码为空", upload);
//                return result;
//            }
            // 执行
            String sql = "insert into %s (imgId,equCode,productNumber,barCode,qrCode,valveCode,sendObject,emptyCode,isRepeat,isDeletion,imagePath,createTime,createBy,dataFrom,localPath,imagePath1,imagePath2,imagePath3,imagePath4,imagePath5, valveNumber) " +
                    " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            String createBy = "设备上传";
            String dataFrom = "设备上传";
            Object[] objects = {imgId, equCode, productNumber, barCode, qrCode, valveCode, sendObject, emptyCode, isRepeat, isDeletion, imagePath, DateUtils.getTime(), createBy, dataFrom, localPath, imagePath1, imagePath2, imagePath3, imagePath4, imagePath5, valveNumber};
            int row = jdbcTemplate.update(String.format(sql, tableName), objects);
            if (row > 0) {
                result.put("msg", "success");
//                String sql1 = "insert into mes_index (title,msg,create_time,code,status) values (?,?,?,?,?)";
//                jdbcTemplate.update(sql1, "金悦数据上传", "上传成功", DateUtil.now(), "1", "0");
            }
            return result;
        } catch (Exception e) {
            HashMap<String, Object> put = new HashMap<>();
            put.put("msg", e.getMessage());
            log.info("接口错误->{}", e.getMessage());
            log.info("接口错误类型->{}", e.getClass().getName());
            e.printStackTrace();
            String sql1 = "insert into mes_index (title,msg,create_time,code,status) values (?,?,?,?,?)";
            String msg = "上传失败：" + e.getClass().getName() + "->" + e.getMessage();
            String title = "数据上传失败" + "【" + upload.getEmptyCode() + "】";
            jdbcTemplate.update(sql1, title, msg, DateUtil.now(), "1", "1");
            return put;
        }
    }


    private void addMsg(String s, Upload upload) {
        String sql1 = "insert into mes_index (title,msg,create_time,code,status) values (?,?,?,?,?)";
        String msg = "上传失败：" + s;
        String title;
        if (upload.getEmptyCode() == null) {
            title = "数据上传失败: 二维码 ->" + "【" + upload.getQrCode() + "】";
        } else {
            title = "数据上传失败: 镂空编码" + "【" + upload.getEmptyCode() + "】";
        }
        jdbcTemplate.update(sql1, title, msg, DateUtil.now(), "1", "1");

    }

    private void download(String imageUrl, String savePath, String fileName) {
        try {
            URL url = new URL(imageUrl);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            int responseCode = httpURLConnection.getResponseCode();
            // 检查响应码是否为HTTP_OK
            if (responseCode == HttpURLConnection.HTTP_OK) {
                // 通过输入流获取图片数据
                InputStream inputStream = httpURLConnection.getInputStream();
                File file = new File(savePath);
                file.mkdirs();
                // 通过输出流将图片数据写入到本地文件
                FileOutputStream fileOutputStream = new FileOutputStream(savePath + "\\" + fileName);

                // 创建缓冲区
                byte[] buffer = new byte[4096];
                int bytesRead = -1;

                // 读取数据到缓冲区，然后写入文件
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    fileOutputStream.write(buffer, 0, bytesRead);
                }

                // 刷新输出流
                fileOutputStream.flush();

                // 关闭流
                fileOutputStream.close();
                inputStream.close();
                log.info("图片下载成功");
            } else {
                log.error("图片下载失败，响应码->{}", responseCode);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public boolean existsTable(String tableName) {
        boolean tableExists = Boolean.TRUE.equals(jdbcTemplate.execute((ConnectionCallback<Boolean>) connection -> {
            DatabaseMetaData metaData = connection.getMetaData();
            try (ResultSet resultSet = metaData.getTables(null, null, tableName, null)) {
                return resultSet.next();
            }
        }));
        return tableExists;
    }


    public boolean createTable(String tableName) {
        try {
            String pl = "CREATE TABLE `%s` (\n" +
                    "  `id` int(11) AUTO_INCREMENT NOT NULL,\n" +
                    "  `mes_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '数采Id' ,\n" +
                    "  `imgId` int DEFAULT NULL COMMENT '图片Id',\n" +
                    "  `equCode` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '设备编码',\n" +
                    "  `productNumber` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '产品编码',\n" +
                    "  `barCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '气瓶一维码',\n" +
                    "  `qrCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '气瓶二维码',\n" +
                    "  `valveCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '瓶阀二维码',\n" +
                    "  `sendObject` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '软件厂商',\n" +
                    "  `emptyCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '镂空编码',\n" +
                    "  `isRepeat` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '镂空码是否重复',\n" +
                    "  `isDeletion` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '镂空码是否缺失',\n" +
                    "  `imagePath1` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '镂空码图',\n" +
                    "  `imagePath2` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '瓶阀码图',\n" +
                    "  `imagePath3` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '瓶身二码图',\n" +
                    "  `imagePath4` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '其他一',\n" +
                    "  `imagePath5` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '其他二',\n" +
                    "  `imagePath` TEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '全部图片路径',\n" +
                    "  `createTime` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '同步时间',\n" +
                    "  `createBy` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '同步人',\n" +
                    "  `dataFrom` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '数据来源',\n" +
                    "  `localPath` TEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '本地路径',\n" +
                    "  `customerName` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '客户名称',\n" +
                    "  `propertySign` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '产权标识',\n" +
                    "  `valveNumber` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '气阀唯一编号',\n" +
                    "  PRIMARY KEY (`id`),\n" +
                    "  KEY `productNumber` (`productNumber`),\n" +
                    "  KEY `emptyCode` (`emptyCode`),\n" +
                    "  KEY `createTime` (`createTime`),\n" +
                    "  KEY `barCode` (`barCode`),\n" +
                    "  KEY `qrCode` (`qrCode`),\n" +
                    "  KEY `equCode` (`equCode`),\n" +
                    "  KEY `idx_isRepeat_createTime` (`isRepeat`, `createTime`)\n" +
                    ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;";

            pl = String.format(pl, tableName);
            jdbcTemplate.execute(pl);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean isNumeric(String str) {
        return str.matches("\\d+"); // 正则表达式 \d 是数字，+ 表示一个或多个
    }


}
