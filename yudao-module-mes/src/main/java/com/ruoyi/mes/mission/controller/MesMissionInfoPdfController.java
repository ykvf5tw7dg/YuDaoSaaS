package com.ruoyi.mes.mission.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.medium.domain.MesMedium;
import com.ruoyi.mes.medium.service.MesMediumService;
import com.ruoyi.mes.mission.domain.MissionPdf;
import com.ruoyi.mes.mission.service.MissionPdfService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;


@Controller
@RequestMapping("/mes/missionInfo/pdf/")
public class MesMissionInfoPdfController extends BaseController {

    private String prefix = "mes/mission/missionPdf";

    @Autowired
    private MissionPdfService pdfService;


    @GetMapping()
    public String mesMedium() {
        return prefix + "/view";
    }

    @PostMapping("list")
    @ResponseBody
    public TableDataInfo list(MissionPdf missionPdf) {
        startPage();
        List<MissionPdf> list = pdfService.listMissionPdf(missionPdf);
        return getDataTable(list);
    }


    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(pdfService.deleteMissionPdf(ids));
    }

    /**
     * 批量下载
     */
    @GetMapping("/download/{ids}")
    public void download(@PathVariable("ids") String ids, HttpServletResponse response) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String timestamp = sdf.format(new Date());
        String zipFileName = "PDF-" + timestamp + ".zip";
        // 设置响应头
        response.setContentType("application/zip");
        response.setHeader("Content-Disposition", "attachment; filename=" + zipFileName);
        try {

            // 创建压缩输出流
            ZipOutputStream zipOut = new ZipOutputStream(response.getOutputStream());

            for (String idStr : Convert.toStrArray(ids)) {
                Long id = Long.valueOf(idStr);
                // 根据 ID 获取 PDF 文件路径
                MissionPdf missionPdf = pdfService.getMissionPdfById(id);
                if (missionPdf != null) {
                    String filePath = missionPdf.getPath();
                    File file = new File(filePath);
                    if (file.exists()) {
                        // 创建压缩条目
                        ZipEntry zipEntry = new ZipEntry(file.getName());
                        zipOut.putNextEntry(zipEntry);

                        // 读取文件并写入压缩流
                        FileInputStream fis = new FileInputStream(file);
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = fis.read(buffer)) > 0) {
                            zipOut.write(buffer, 0, length);
                        }
                        fis.close();
                        zipOut.closeEntry();
                    }
                }
            }
            zipOut.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
