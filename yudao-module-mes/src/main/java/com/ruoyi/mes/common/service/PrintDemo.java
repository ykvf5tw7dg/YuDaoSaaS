package com.ruoyi.mes.common.service;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.print.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;

import static java.awt.print.Printable.PAGE_EXISTS;

public class PrintDemo {

    public static void qrCodePrint(String path,String finalPath, int pageWidth, int pageHeight, int showWidth, int showHeight) {
        // 通俗理解就是书、文档
        Book book = new Book();
        // 设置成竖打
        PageFormat pf = new PageFormat();
        pf.setOrientation(PageFormat.PORTRAIT);
        // 通过Paper设置页面的空白边距和可打印区域。必须与实际打印纸张大小相符。
        Paper p = new Paper();
        //纸张大小
        p.setSize(pageWidth, pageHeight);
        p.setImageableArea(0, 0, pageWidth, pageHeight);
        pf.setPaper(p);
        // 把 PageFormat 和 Printable 添加到书中，组成一个页面
        book.append((graphics, pageFormat, pageIndex) -> {
            try {
                //URL url = new URL(finalPath);//也可以通过file构建一个本地图片File对象传递给ImageIO.read()方法
                File file = new File(path);
                Image image = ImageIO.read(file);
                //将图片绘制到graphics对象中（为什么把需要打印的内容drawImage就可以实现打印自己取看值传递一引用传递的区别）
                graphics.drawImage(image, 0, 0, showWidth, showHeight, null);
            } catch (IOException e) {
                e.printStackTrace();
            }
            return PAGE_EXISTS;//返回0（PAGE_EXISTS）则执行打印，返回1（NO_SUCH_PAGE）则不执行打印
        }, pf);
        // 获取打印服务对象
        PrinterJob job = PrinterJob.getPrinterJob();
        // 设置打印类
        job.setPageable(book);
        try {
            //可以用printDialog显示打印对话框，在用户确认后打印；也可以直接打印
            job.print();
        } catch (PrinterException e) {
            e.printStackTrace();
        }
    }

}
