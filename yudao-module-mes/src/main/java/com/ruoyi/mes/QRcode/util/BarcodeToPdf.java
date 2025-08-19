package com.ruoyi.mes.QRcode.util;

import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import com.itextpdf.barcodes.Barcode128;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.io.source.ByteArrayOutputStream;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.kernel.pdf.xobject.PdfFormXObject;
import com.itextpdf.layout.Document;
import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import org.springframework.stereotype.Component;


import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

@Component
public class BarcodeToPdf {
    final static String dest = "D:\\BaiduSyncdisk\\barcode3.pdf";

    final static String prefix = "http://wfmes.jsmszg.cn:89/#/h5/?id=";

    private static PdfFormXObject createBarcode(Barcode128 code128, String code, PdfDocument pdfDoc) {
//        BarCodeUtil
//        Barcode128 code128 = new Barcode128(pdfDoc);
//        code128.setSize(18);
        code128.setX(1);
        code128.setBarHeight(50);
        code128.setCode(code);
        code128.setBaseline(12);
        code128.setCodeType(Barcode128.CODE128);

        return code128.createFormXObject(ColorConstants.BLACK,
                ColorConstants.BLACK,
                pdfDoc);
    }


    private static ImageData createQR(QrConfig config, String qrCodeText) throws IOException {
        ByteArrayOutputStream qrCodeStream = new ByteArrayOutputStream();
//        QrConfig config = new QrConfig(200, 200);
//        config.setHeight(200);
//        config.setWidth(200);
        // 设置边距，即二维码和背景之间的边距
        config.setMargin(3);
        QrCodeUtil.generate(qrCodeText, config, "", qrCodeStream);

        // 将ByteArrayOutputStream转换为BufferedImage
        byte[] qrCodeBytes = qrCodeStream.toByteArray();
        ByteArrayInputStream bis = new ByteArrayInputStream(qrCodeBytes);
        BufferedImage qrCodeImage = ImageIO.read(bis);
        return ImageDataFactory.create(qrCodeImage, null);
    }


    public static int toPdf(List<MesQrcodeInfo> list) {
        try {
            PdfDocument pdfDoc = new PdfDocument(new PdfWriter(dest));
            QrConfig config = new QrConfig(200, 200);
            Barcode128 code128 = new Barcode128(pdfDoc);
            PageSize pageSize = new PageSize(PageSize.A4.getWidth(), PageSize.A4.getHeight());

            Document document = new Document(pdfDoc);
            for (MesQrcodeInfo info : list) {
                PdfPage pdfPage = pdfDoc.addNewPage(pageSize);
                PdfCanvas canvas = new PdfCanvas(pdfPage);
                float leftMargin = document.getLeftMargin();
                // 假设XObject的宽度（你需要根据实际情况获取这个值）
                float xObjectWidth = 200; // 例如，200点
                // 中间距离
                float distanceBetween = 80; // 例如，20点
                // XObject的y坐标
                float xObjectY = PageSize.A4.getHeight() - 150; // someValue应该是从页面顶部到XObject顶部的距离
                // 图像的x坐标
                float imageX = leftMargin + xObjectWidth + distanceBetween;
                // 图像的y坐标（保持与XObject相同的y坐标，或根据需要调整）
                float imageY = xObjectY - 50; // 或者你可以设置一个不同的值
                // 宋体
                PdfFont font = PdfFontFactory.createFont("STSong-Light", "UniGB-UCS2-H", pdfDoc);
                // 字体大小
                float fontSize = 24;

                // 条码
                PdfFormXObject pdfFormXObject = createBarcode(code128,info.getCode(), pdfDoc);

                canvas.addXObject(pdfFormXObject, leftMargin + 20, xObjectY, 2);

                canvas.beginText().
                        setFontAndSize(font, fontSize).
                        moveText(leftMargin + 70, xObjectY + 100).
                        showText("电子识读").endText();
                // 二维码
                String qrCode = prefix + info.getCode() + "&type=" + info.getTypeId();
                canvas.addImage(createQR(config,qrCode), imageX, imageY, true);
            }
            pdfDoc.close();
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

}