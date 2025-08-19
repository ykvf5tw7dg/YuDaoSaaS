package com.ruoyi.mes.common.rest;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.github.pagehelper.PageInfo;
import com.itextpdf.text.DocumentException;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.mes.mission.domain.MesCylinderType;
import com.ruoyi.mes.mission.domain.MesMission;
import com.ruoyi.mes.mission.domain.MesMissionInfo;
import com.ruoyi.mes.mission.service.IMesCylinderTypeService;
import com.ruoyi.mes.mission.service.IMesMissionInfoService;
import com.ruoyi.mes.mission.service.IMesMissionService;
import com.ruoyi.mes.mission.util.CertificateGenerator;
import org.aspectj.weaver.loadtime.Aj;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.ruoyi.common.utils.PageUtils.startPage;

@RestController
@RequestMapping("/rest/app/mesMissionInfo")
public class MesMissionInfoRest {
    @Autowired
    private IMesMissionInfoService mesMissionInfoService;

    @Autowired
    private IMesMissionService missionService;

    @Autowired
    private IMesCylinderTypeService cylinderTypeService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final static String BASE_PATH = "D:\\ruoyi\\uploadPath\\pdf\\";



//    private final static String URL = "http://wfmes.jsmszg.cn:88/profile/";
    private final static String URL = "http://221.225.81.26:5623/profile/";

    /**
     * 查询任务详情
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesMissionInfo mesMissionInfo) {
        startPage();
        List<MesMissionInfo> list = mesMissionInfoService.selectMesMissionInfoList(mesMissionInfo);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    /**
     * 绑定更新数据
     */
    @PostMapping("/updateMesMissionInfo")
    @ResponseBody
    public TableDataInfo bindUpdateData(MesMissionInfo missionInfo) {
        int i = mesMissionInfoService.updateMesMissionInfo(missionInfo);
        TableDataInfo rspData = new TableDataInfo();
        if (i > 0) {
            rspData.setCode(0);
            rspData.setMsg("操作成功");
        } else {
            rspData.setCode(1);
            rspData.setMsg("操作失败");
        }
        return rspData;
    }

    /**
     * 序号调整
     */
    @PostMapping("/changeMissionInfoNum")
    @ResponseBody
    public TableDataInfo changeMissionInfoNum(MesMissionInfo missionInfo) {
        TableDataInfo rspData = new TableDataInfo();
        int i = mesMissionInfoService.changeMissionInfoNum(missionInfo);
        if (i > 0) {
            rspData.setCode(0);
            rspData.setMsg("操作成功");
        } else {
            rspData.setCode(1);
            rspData.setMsg("操作失败");
        }
        return rspData;
    }

    /**
     * 更换产线
     */
    @PostMapping("/changeMissionInfoLine")
    @ResponseBody
    public TableDataInfo changeMissionInfoLine(MesMissionInfo missionInfo) {
        TableDataInfo rspData = new TableDataInfo();
        int i = mesMissionInfoService.changeMissionInfoLine(missionInfo);
        if (i > 0) {
            rspData.setCode(0);
            rspData.setMsg("操作成功");
        } else {
            rspData.setCode(1);
            rspData.setMsg("操作失败");
        }
        return rspData;
    }

    @GetMapping("/last/{missionId}")
    @ResponseBody
    public TableDataInfo last(@PathVariable("missionId") Long missionId) {
        List<MesMissionInfo> list = mesMissionInfoService.getinfoLastList(missionId);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }

    @GetMapping("/editBoom/{id}")
    @ResponseBody
    public AjaxResult editBoom(@PathVariable("id") Long id) {
        MesMissionInfo info = new MesMissionInfo();
        info.setId(id);
        info.setCheckBoom("1");
        int i = mesMissionInfoService.updateMesMissionInfo(info);
        if (i > 0) {
            return AjaxResult.success("成功");
        } else {
            return AjaxResult.error("失败");
        }
    }

    @GetMapping("/editNewton/{id}")
    @ResponseBody
    public AjaxResult editNewton(@PathVariable("id") Long id) {
        MesMissionInfo info = new MesMissionInfo();
        info.setId(id);
        info.setCheckNewton("1");
        int i = mesMissionInfoService.updateMesMissionInfo(info);
        if (i > 0) {
            return AjaxResult.success("成功");
        } else {
            return AjaxResult.error("失败");
        }
    }


    /**
     * 拍照
     *
     * @param file
     * @param mesMissionInfo
     * @return
     */
    @PostMapping("/photo")
    @ResponseBody
    public AjaxResult photo(@RequestParam("file") MultipartFile file, MesMissionInfo mesMissionInfo, Long id) {
        String imgPath = "";
        String name = IdUtil.getSnowflakeNextIdStr();
        MesMissionInfo info = mesMissionInfoService.selectMesMissionInfoById(id);
        String originalFilename = file.getOriginalFilename();

        if (originalFilename != null && originalFilename.contains(".")) {
            name += originalFilename.substring(originalFilename.lastIndexOf("."));
        } else {
            return AjaxResult.error("文件格式不正确");
        }

        if (ObjectUtil.isNotEmpty(info.getImgPath())) {
            imgPath = info.getImgPath() + "," + name;
        } else {
            imgPath = name;
        }
        String basePath = "D:\\ruoyi\\uploadPath\\";
        String savePath = mesMissionInfo.getMissionId();
        String path = basePath + savePath;
        download(file, path, name);
        mesMissionInfo.setImgPath(imgPath);
        mesMissionInfoService.updateMesMissionInfo(mesMissionInfo);
        return AjaxResult.success();
    }

    /**
     * 保存图片
     *
     * @param file
     * @param savePath
     * @param fileName
     */
    private void download(MultipartFile file, String savePath, String fileName) {
        try {
            // 检查响应码是否为HTTP_OK
            if (!file.isEmpty()) {
                // 通过输入流获取图片数据
                InputStream inputStream = file.getInputStream();
                File newfile = new File(savePath);
                newfile.mkdirs();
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
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 证书
     *
     * @param code
     * @return
     */
    @GetMapping("/image/{code}")
    @ResponseBody
    @CrossOrigin(origins = "*")
    public AjaxResult image(@PathVariable("code") String code) {
        MesMission mesMission = missionService.getImgByCode(code);
        if (!ObjectUtil.isNull(mesMission)) {
            String sql = "select mct.img_path2 as img3 from mes_cylinder_type mct left join mes_qrcode_info mqi on mct.id = mqi.type_id where mqi.code = ?";
            List<Map<String, Object>> list = jdbcTemplate.queryForList(sql, code);

            Map<String, Object> map = new HashMap<String, Object>();
            if (!ObjectUtil.isEmpty(mesMission.getImgPath1())) {
                String img1 = URL + mesMission.getImgPath1().replace("\\", "/");
                map.put("img1", img1);
            }
            if (!ObjectUtil.isEmpty(mesMission.getImgPath2())) {
                String img2 = URL + mesMission.getImgPath2().replace("\\", "/");
                map.put("img2", img2);
            }
            if (!ObjectUtil.isEmpty(list.get(0).get("img3"))) {
                String img3 = String.valueOf(list.get(0).get("img3"));
                map.put("img3", img3);
            }
            if (ObjectUtil.isEmpty(map)) {
                return AjaxResult.error("暂未发现证书");
            }
            return AjaxResult.success(map);
        } else {
            return AjaxResult.error("该气瓶未下线");
        }

    }

    /**
     * 拍照查看
     *
     * @param code
     * @return
     */
    @GetMapping("/getPhoto/{code}")
    @ResponseBody
    @CrossOrigin(origins = "*")
    public AjaxResult getPhoto(@PathVariable("code") String code) {
        String url = "http://wfmes.jsmszg.cn:88/profile/";
        String sql = "select img_path photo,mission_id missionId from mes_mission_info where pr_code = ?";
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql, code);
        if (ObjectUtil.isEmpty(maps)) return AjaxResult.error("此气瓶未下线");
        if (ObjectUtil.isNotNull(maps.get(0).get("photo"))) {
            String photo = maps.get(0).get("photo").toString();
            String path = maps.get(0).get("missionId").toString() + "/";
            String[] split = photo.split(",");
            String[] res = new String[split.length];
            for (int i = 0; i < split.length; i++) {
                res[i] = url + path + split[i].replace("\\", "/");
            }
            return AjaxResult.success(res);
        } else {
            return AjaxResult.error("暂未发现现场图片");
        }
    }

    /**
     * PDF 获取  h5页面
     * @param code
     * @return
     */
    @GetMapping("/getPdf/{code}")
    @ResponseBody
    @CrossOrigin(origins = "*")
    public AjaxResult getPdf(@PathVariable("code") String code) {
        // 查询missionInfo
        String sql = "SELECT " +
                "mmi.number, " +
                "mmi.id as infoId, " +
                "mmi.weight, " +
                "mmi.mission_id as missionId, " +
                "mm.product_name as name, " +
                "mm.batch_code as pch, " +
                "mmi.scanned_second_time as createTime1, " +
                "mm.img_path3 as imgPath3, " +
                "mm.img_path4 as imgPath4, " +
                "mm.img_path5 as imgPath5, " +
                "ct.MANUFACTURING_PERMIT as licenseNumber, " +
                "ct.NOMINAL_VOLUME as nominalVolume," +
                "ct.GAS_TIGHTNESS_PRESSURE as gasTightnessPressure, " +
                "ct.WALL_THICKNESS as wallThickness, " +
                "ct.HYDROSTATIC_PRESSURE as hydrostaticPressure, " +
                "mme.medium_name as medium " +
                "FROM mes_mission_info mmi " +
                "left join `mes_mission` mm on mmi.mission_id = mm.id " +
                "left join mes_cylinder_type ct on mm.type_id = ct.id " +
                "left join mes_medium mme on mm.medium_id = mme.id " +
                "where mmi.pr_code = ?";
        List<Map<String, Object>> entityList = jdbcTemplate.queryForList(sql, code);
        if (ObjectUtil.isEmpty(entityList.get(0))) {
            return AjaxResult.error("未查询到相关信息");
        }
        Map<String, String> convertMap = this.convertMap(entityList.get(0));
        // 获取路径
        String missionPath = convertMap.get("missionId") + "\\" + code + ".pdf";// 路径
        String path = BASE_PATH + missionPath;
        if (FileUtils.isFileExists(path)) {
            return AjaxResult.success("成功", URL + "pdf/" + missionPath.replace("\\", "/"));
        } else {
            String imgPath3 = convertMap.get("imgPath3");
            String imgPath4 = convertMap.get("imgPath4");
            String imgPath5 = convertMap.get("imgPath5");
            if (ObjectUtil.isEmpty(convertMap.get("createTime1"))) {
                return AjaxResult.error("产品未下线");
            }
            String time = convertMap.get("createTime1").substring(0,4) + "年" + convertMap.get("createTime1").substring(5,7) + "月";
            convertMap.put("createTime1", time);
            convertMap.put("prCode", code);
            // 创建pdf文件
            try {
                CertificateGenerator.generateCertificate(path, imgPath3, imgPath4, imgPath5, convertMap);
            } catch (Exception e) {
                e.printStackTrace();
                return AjaxResult.error("网络错误");
            }
        }


        return AjaxResult.success("成功", URL + "pdf/" + missionPath.replace("\\", "/"));
    }

    /**
     * Map映射转换
     * @param inputMap
     * @return
     */
    private Map<String, String> convertMap(Map<String, Object> inputMap) {
        Map<String, String> resultMap = new HashMap<>();
        for (Map.Entry<String, Object> entry : inputMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            resultMap.put(key, value != null ? value.toString() : null);
        }
        return resultMap;
    }

}
