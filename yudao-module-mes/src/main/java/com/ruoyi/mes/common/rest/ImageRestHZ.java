package com.ruoyi.mes.common.rest;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.ConfigService;
import com.ruoyi.mes.common.domain.Upload;
import com.ruoyi.mes.common.domain.UploadHZ;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 护罩接口
 */
@RestController
@EnableAsync
@Slf4j
@RequestMapping("/mes/recept/imageHZ")
public class ImageRestHZ {


    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private ConfigService configService;


    @PostMapping("/upload")
    public Map<String, Object> upload(@RequestBody UploadHZ upload) {
        String enabled = configService.getKey("system.huzhao.enabled");
        if (StringUtils.isEmpty(enabled) || "false".equals(enabled)) {
            Map<String, Object> map = new HashMap<>();
            map.put("msg", "接口未开启");
            addMsg("接口未开启", upload);
            return map;
        }
        try {
            String equCode = upload.getEquCode();
            String barCode = upload.getBarCode();
            String emptyCode = upload.getEmptyCode();
            String imagePath = upload.getImagePath();
            StringBuilder localPath = new StringBuilder();
            String imagePath1 = "";
            String imagePath2 = "";
            String imagePath3 = "";
            String imagePath4 = "";
            String imagePath5 = "";

            Map<String, Object> result = new HashMap<>();
            String time = DateUtils.getDate();//时间:2024-10-10
            String tableName = "mes_recept_image_hz_" + time.substring(2, 4) + time.substring(5, 7);
            if (!existsTable(tableName)) {
                createTable(tableName);
            }

            //镂空编码,0否，1是
            String isRepeat = "0";//是否重复
            String isDeletion = "0";//是否缺失
            if (StringUtils.isNotEmpty(emptyCode)) {
                if (!isNumeric(emptyCode)) {
                    result.put("code", 500);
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
                    String queryTable = "mes_recept_image_hz_" + formattedMonth;
                    if (existsTable(queryTable)) {
                        List<Map<String, Object>> mapList = jdbcTemplate
                                .queryForList("select id from " + queryTable + " where emptyCode = '" + emptyCode + "'");
                        if (mapList != null && mapList.size() > 0) {
                            isRepeat = "1";
                            break;
                        }
                    }
                    currentMonth = currentMonth.plusMonths(1);
                }
            } else {
                result.put("code", 500);
                result.put("msg", "镂空编码为空");
                addMsg("镂空编码为空", upload);
                return result;
            }


            File file1 = new File("D:\\");

            long freeSpace = file1.getFreeSpace();
            // 转换为MB
            double freeSpaceMB = freeSpace / (1024.0 * 1024.0);
            if (freeSpaceMB < 500) {
                result.put("code", 500);
                result.put("msg", "磁盘剩余空间不足500MB");
                addMsg("磁盘剩余空间不足500MB", upload);
                return result;
            }

            if (!imagePath.isEmpty()) {
                try {
                    String[] arg = imagePath.split(",", 5);
                    imagePath1 = arg[0]; // 12位镂空码图片
                    imagePath2 = arg[1]; // 阀门二维码图片
                    for (String imageUrl : arg) {
                        if (!StringUtils.isEmpty(imageUrl)) {
                            int index = imageUrl.lastIndexOf("/");
                            String fileName = imageUrl.substring(index + 1);
                            String path = "D:\\recept\\imageHZ\\" + time.substring(0, 4) + "\\" + time.substring(5, 7) + "\\" + time.substring(8);
                            download(imageUrl, path, fileName);
                            localPath.append(path).append("\\").append(fileName).append(",");
                        }
                    }
                } catch (Exception e) {
                    result.put("code", 500);
                    result.put("msg", "图片URL数量不足");
                    addMsg("图片URL数量不足", upload);
                    return result;
                }
            } else {
                result.put("code", 500);
                result.put("msg", "图片URL为空");
                addMsg("图片URL为空", upload);
                return result;
            }
            // 执行
            String sql = "insert into %s (equCode,barCode,emptyCode,isRepeat,isDeletion,imagePath,createTime,createBy,dataFrom,localPath,imagePath1,imagePath2) " +
                    " values (?,?,?,?,?,?,?,?,?,?,?,?)";
            String createBy = "设备上传";
            String dataFrom = "设备上传";
            Object[] objects = {equCode, barCode, emptyCode, isRepeat, isDeletion, imagePath, DateUtils.getTime(), createBy, dataFrom, localPath, imagePath1, imagePath2};
            int row = jdbcTemplate.update(String.format(sql, tableName), objects);
            if (row > 0) {
                result.put("code", 200);
                result.put("msg", "success");
            }
            return result;
        } catch (Exception e) {
            HashMap<String, Object> put = new HashMap<>();
            put.put("code", 500);
            put.put("msg", "上传失败，系统错误，请反馈管理员");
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


    private void addMsg(String s, UploadHZ upload) {
        String sql1 = "insert into mes_index (title,msg,create_time,code,status) values (?,?,?,?,?)";
        String msg = "上传失败：" + s;
        String title;
        if (ObjectUtil.isEmpty(upload.getEmptyCode())) {
            title = "数据上传失败: 镂空编码" + "【 空 】";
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
                    "  `equCode` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '设备编码',\n" +
                    "  `barCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '气瓶一维码',\n" +
                    "  `emptyCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '镂空编码',\n" +
                    "  `isRepeat` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '镂空码是否重复',\n" +
                    "  `isDeletion` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '镂空码是否缺失',\n" +
                    "  `imagePath1` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '镂空码图',\n" +
                    "  `imagePath2` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '瓶阀码图',\n" +
                    "  `imagePath` TEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '全部图片路径',\n" +
                    "  `createTime` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '同步时间',\n" +
                    "  `createBy` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '同步人',\n" +
                    "  `dataFrom` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '数据来源',\n" +
                    "  `localPath` TEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '本地路径',\n" +
                    "  PRIMARY KEY (`id`),\n" +
                    "  KEY `emptyCode` (`emptyCode`),\n" +
                    "  KEY `createTime` (`createTime`),\n" +
                    "  KEY `barCode` (`barCode`),\n" +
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
