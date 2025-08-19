package com.ruoyi.mes.common.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.common.domain.BarCodeDto;
import com.ruoyi.mes.common.service.BarCodeService;
import com.ruoyi.mes.common.service.GoogleBarCodeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;

@RestController
@RequestMapping("/barCode")
public class BarCodeController extends BaseController {

    @Autowired
    private BarCodeService barCodeService;


    @RequestMapping("/generateAndPrint")
    public void generateAndPrint(){
        StringBuilder sb = new StringBuilder();
        sb.append("1234567890 ").append("供货商：世纪云 ").append(DateUtils.getTime());
        BarCodeDto barCodeDto = new BarCodeDto();
        barCodeDto.setId("1234567890 "+"供货商：世纪云 ");
        barCodeDto.setPageHeight(800);
        barCodeDto.setPageWidth(800);
        barCodeDto.setShowHeight(200);
        barCodeDto.setShowWidth(500);
        barCodeService.prodCode(barCodeDto);
    }


    @RequestMapping("/getBarCode")
    public void getBarCode(@RequestParam("equipNo") Long equipNo, HttpServletResponse response) throws IOException {
        // 设置响应流信息
        response.setContentType("image/jpg");
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);
        OutputStream stream = response.getOutputStream();
        BufferedImage image = GoogleBarCodeUtils.insertWords(GoogleBarCodeUtils.getBarCode(String.valueOf(equipNo)),equipNo+"");
        ImageIO.write(image, "jpg", stream);
    }



}
