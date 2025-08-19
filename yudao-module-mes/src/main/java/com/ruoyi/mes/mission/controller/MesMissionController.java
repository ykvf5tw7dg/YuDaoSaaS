package com.ruoyi.mes.mission.controller;

import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.mission.domain.MesMission;
import com.ruoyi.mes.mission.domain.MesMissionInfo;
import com.ruoyi.mes.mission.domain.MissionImg;
import com.ruoyi.mes.mission.service.IMesMissionInfoService;
import com.ruoyi.mes.mission.service.IMesMissionService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 生产任务Controller
 * 
 * @author machi
 * @date 2024-12-06
 */
@Controller
@RequestMapping("/mes/mission")
public class MesMissionController extends BaseController
{
    private String prefix = "mes/mission";

    @Autowired
    private IMesMissionService mesMissionService;

    @Autowired
    private IMesMissionInfoService mesMissionInfoService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final String UPLOAD_DIR = "D:\\ruoyi\\uploadPath\\";

    @RequiresPermissions("mes:mission:view")
    @GetMapping()
    public String mission()
    {
        return prefix + "/view";
    }

    /**
     * 查询生产任务列表
     */
    @RequiresPermissions("mes:mission:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesMission mesMission)
    {
        startPage();
        List<MesMission> list = mesMissionService.selectMesMissionList(mesMission);
        return getDataTable(list);
    }

    /**
     * 导出生产任务列表
     */
    @RequiresPermissions("mes:mission:export")
    @Log(title = "生产任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesMission mesMission)
    {
        List<MesMission> list = mesMissionService.selectMesMissionList(mesMission);
        ExcelUtil<MesMission> util = new ExcelUtil<MesMission>(MesMission.class);
        return util.exportExcel(list, "生产任务数据");
    }

    /**
     * 新增生产任务
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增生产任务
     */
    @RequiresPermissions("mes:mission:add")
    @GetMapping("/selectMaterial")
    public String selectMaterial()
    {
        return prefix + "/selectMaterial";
    }

    /**
     * 新增保存生产任务
     */
    @RequiresPermissions("mes:mission:add")
    @Log(title = "生产任务", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesMission mesMission)
    {
        mesMission.setCreateTime(DateUtils.getNowDate());
        return toAjax(mesMissionService.insertMesMission(mesMission));
    }

    /**
     * 修改生产任务
     */
    @RequiresPermissions("mes:mission:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesMission mesMission = mesMissionService.selectMesMissionById(id);
        mmap.put("mesMission", mesMission);
        return prefix + "/edit";
    }

    /**
     * 修改保存生产任务
     */
    @RequiresPermissions("mes:mission:edit")
    @Log(title = "生产任务", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesMission mesMission)
    {
        mesMission.setCreateTime(DateUtils.getNowDate());
        return toAjax(mesMissionService.updateMesMission(mesMission));
    }

    /**
     * 删除生产任务
     */
    @RequiresPermissions("mes:mission:remove")
    @Log(title = "生产任务", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesMissionService.deleteMesMissionByIds(ids));
    }

    /**
     * 查看任务详情
     * @param id
     * @param mmap
     * @return
     */
    @GetMapping("/detail/{id}/{number}")
    public String edit(@PathVariable("id") String id, @PathVariable("number") String number, ModelMap mmap) {
        mmap.put("missionId", id);
        MesMissionInfo mesMissionInfo = new MesMissionInfo();
        mesMissionInfo.setMissionId(id);
        List<MesMissionInfo> list = mesMissionInfoService.selectMesMissionInfoList(mesMissionInfo);
        MesMissionInfo mesMissionInfo1 = list.get(0);
        if (Objects.nonNull(mesMissionInfo1)) {
            mmap.put("number", mesMissionInfo1.getNumber());
        }else {
            mmap.put("number", "");
        }
        return prefix + "/info/view";
    }

    @GetMapping("/image/{id}")
    public String image(@PathVariable("id") String id, ModelMap mmap) {
        mmap.put("missionId", id);
        MesMission mesMission = mesMissionService.selectMesMissionById(Long.valueOf(id));
        String url = "http://wfmes.jsmszg.cn:88/profile/";
        if (ObjectUtil.isNotEmpty(mesMission.getImgPath1())) {
            mesMission.setImgPath1(url + mesMission.getImgPath1());
        }
        if (ObjectUtil.isNotEmpty(mesMission.getImgPath2())) {
            mesMission.setImgPath2(url + mesMission.getImgPath2());
        }
        if (ObjectUtil.isNotEmpty(mesMission.getImgPath3())) {
            mesMission.setImgPath3(url + mesMission.getImgPath3());
        }
        if (ObjectUtil.isNotEmpty(mesMission.getImgPath4())) {
            mesMission.setImgPath4(url + mesMission.getImgPath4());
        }
        if (ObjectUtil.isNotEmpty(mesMission.getImgPath5())) {
            mesMission.setImgPath5(url + mesMission.getImgPath5());
        }

        mmap.put("mission", mesMission);
        return prefix + "/image";
    }

    /**
     * 证书保存
     * @param imgPath1
     * @param imgPath2
     * @param id
     * @return
     * @throws IOException
     */
    @PostMapping("/imgSave")
    @ResponseBody
    public AjaxResult imgSave(MultipartFile imgPath1,
                              MultipartFile imgPath2,
                              MultipartFile imgPath3,
                              MultipartFile imgPath4,
                              MultipartFile imgPath5,
                              Long id) throws IOException {
        try {
            MesMission mesMission = mesMissionService.selectMesMissionById(id);
            String path = id + "\\";
            // 检查上传目录是否存在，如果不存在则创建
            File uploadDir = new File(UPLOAD_DIR + path);
            if (!uploadDir.exists()) {
                if (!uploadDir.mkdirs()) {
                    return AjaxResult.error("创建上传目录失败");
                }
            }
            // 处理第一张图片，监督证书
            if (ObjectUtil.isNotEmpty(imgPath1)) {
                String originalFilename = imgPath1.getOriginalFilename();
                String fileName = "A001" + originalFilename.substring(originalFilename.lastIndexOf("."));
                File file1 = new File(UPLOAD_DIR + path + fileName);
                imgPath1.transferTo(file1);
                mesMission.setImgPath1(path + fileName);
                mesMission.setExistStatus("1");
            }
            // 处理第二张图片，质量证书
            if (ObjectUtil.isNotEmpty(imgPath2)) {
                String originalFilename = imgPath2.getOriginalFilename();
                String fileName = "A002" + originalFilename.substring(originalFilename.lastIndexOf("."));
                File file2 = new File(UPLOAD_DIR + path + fileName);
                imgPath2.transferTo(file2);
                mesMission.setImgPath2(path + fileName);
                mesMission.setExistStatus("1");
            }
            // 处理第三张图片，检验责任工程师（章）
            if (ObjectUtil.isNotEmpty(imgPath3)) {
                String originalFilename = imgPath3.getOriginalFilename();
                String fileName = "C1" + originalFilename.substring(originalFilename.lastIndexOf("."));
                File file3 = new File(UPLOAD_DIR + path + fileName);
                imgPath3.transferTo(file3);
                mesMission.setImgPath3(path + fileName);
            }
            // 处理第四张图片，质量检验专用章
            if (ObjectUtil.isNotEmpty(imgPath4)) {
                String originalFilename = imgPath4.getOriginalFilename();
                String fileName = "C2" + originalFilename.substring(originalFilename.lastIndexOf("."));
                File file4 = new File(UPLOAD_DIR + path + fileName);
                imgPath4.transferTo(file4);
                mesMission.setImgPath4(path + fileName);
            }
            // 处理第五张图片，出厂检验标记
            if (ObjectUtil.isNotEmpty(imgPath5)) {
                String originalFilename = imgPath5.getOriginalFilename();
                String fileName = "C3" + originalFilename.substring(originalFilename.lastIndexOf("."));
                File file5 = new File(UPLOAD_DIR + path + fileName);
                imgPath5.transferTo(file5);
                mesMission.setImgPath5(path + fileName);
            }
            mesMissionService.updateMesMission(mesMission);
            return AjaxResult.success("上传成功");
        } catch (IOException e) {
            e.printStackTrace();
            return AjaxResult.error("上传失败: " + e.getMessage());
        }
    }

    /**
     * 证书查看
     * @param id
     * @return
     * @throws IOException
     */
    @GetMapping("/image/view/{id}")
    @ResponseBody
    public AjaxResult imageView(@PathVariable("id") Long id) throws IOException {
        String url = "http://wfmes.jsmszg.cn:88/profile/";
        MesMission mesMission = mesMissionService.selectMesMissionById(id);
        if (!ObjectUtil.isNull(mesMission)) {
            Map<String, Object> map = new HashMap<String, Object>();
            if (!ObjectUtil.isEmpty(mesMission.getImgPath1())) {
                String img1 = url + mesMission.getImgPath1().replace("\\","/");
                map.put("img1",img1);
            }
            if (!ObjectUtil.isEmpty(mesMission.getImgPath2())) {
                String img2 = url + mesMission.getImgPath2().replace("\\","/");
                map.put("img2",img2);
            }
            if (ObjectUtil.isEmpty(map)) {
                return AjaxResult.error("暂未发现证书");
            }
            return AjaxResult.success(map);
        }else {
            return AjaxResult.error("该气瓶未下线");
        }
    }


    /**
     * 发货管理--批次绑定
     * @return
     */
    @GetMapping("bindingAll/{id}")
    public String bindingAll(@PathVariable("id") Long id, ModelMap mmp) {
        mmp.put("missionId", id);
        return prefix + "/binding/customer";
    }

    @GetMapping("bindingAllCustomer/{customerId}/{missionId}")
    @ResponseBody
    public AjaxResult bindingAllCustomer(@PathVariable("customerId") Long customerId, @PathVariable("missionId") Long missionId){
        String sql = "update mes_mission_info set customer_id = ? where mission_id = ?";
        jdbcTemplate.update(sql,customerId,missionId);
        return AjaxResult.success();
    }

    /**
     * 发货管理--区间绑定
     * @return
     */
    @GetMapping("bindingPart/{id}")
    public String bindingPart(@PathVariable("id") Long id, ModelMap mmp) {
        mmp.put("missionId", id);
        return prefix + "/binding/info";
    }

    @GetMapping("bindingPartCustomer")
    public String bindingPartCustomer() {
        return prefix + "/binding/customerPart";
    }

    /**
     * 批量绑定
     */
    @PostMapping( "/bindingPart")
    @ResponseBody
    public AjaxResult bindingPart(String ids, Long customerId)
    {
        String[] strArray = Convert.toStrArray(ids);
        for (String s : strArray) {
            String sql = "update mes_mission_info set customer_id = ? where id = ?";
            jdbcTemplate.update(sql,customerId, Long.valueOf(s));
        }
        return AjaxResult.success();
    }

    @GetMapping("/check/{id}")
    @ResponseBody
    public AjaxResult check(@PathVariable("id") String id) {
        MesMission mesMission = mesMissionService.selectMesMissionById(Long.valueOf(id));
        String imgPath3 = mesMission.getImgPath3();
        String imgPath4 = mesMission.getImgPath4();
        String imgPath5 = mesMission.getImgPath5();
        if (ObjectUtil.isNotEmpty(imgPath3) && ObjectUtil.isNotEmpty(imgPath4) && ObjectUtil.isNotEmpty(imgPath5)) {
            return AjaxResult.error();
        }else {
            return AjaxResult.success();
        }
    }


}
