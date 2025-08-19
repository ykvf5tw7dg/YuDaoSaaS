package com.ruoyi.mes.common.service;


import com.ruoyi.mes.common.domain.BarCodeDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.UUID;

@Service
public class BarCodeService {
    @Value("${barcode.location}")
    private String picturePath;

    @Value("${barcode.port}")
    private String port;

    public void prodCode(BarCodeDto barCodeDto) {
        File folder = new File(picturePath);
        if (!folder.exists()) {
            folder.mkdir();
        }
        String codeName = UUID.randomUUID().toString().replaceAll("-", "") + ".png";
        String path = picturePath + codeName;
        // 生成条形码图片
        BarCodeUtil.generateFile(barCodeDto.getId() + "", path);

        InetAddress localHost = null;
        try {
            localHost = Inet4Address.getLocalHost();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        String ip = localHost.getHostAddress();
        // 上传图片
        String finalPath =  "http://" + ip + ":" + port + "/file/" + codeName;

        // 打印图片
        // 打印
        PrintDemo.qrCodePrint(path,finalPath, barCodeDto.getPageWidth(), barCodeDto.getPageHeight(), barCodeDto.getShowWidth(), barCodeDto.getShowHeight());
    }

}
