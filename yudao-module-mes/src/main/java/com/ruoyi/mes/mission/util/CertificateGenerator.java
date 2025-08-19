package com.ruoyi.mes.mission.util;


import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.mission.domain.MissionPdf;
import com.ruoyi.mes.mission.service.MissionPdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;

/**
 * 合格证模板合成
 */
@Component
public class CertificateGenerator {

    private final static String MODEL_ = "D:\\ruoyi\\uploadPath\\minsheng.pdf";// 模板文件路径

    private final static String BASE_PATH = "D:\\ruoyi\\uploadPath\\";

    private static CertificateGenerator instance;

    @Autowired
    private MissionPdfService pdfService;

    public CertificateGenerator(){
        instance = this;
    }


    public static void generateCertificate(String outputPath, String imgPath1, String imgPath2, String imgPath3, Map<String,String> map){
        PdfReader reader = null;
        FileOutputStream fos = null;
        PdfStamper stamper = null;
        imgPath1 = BASE_PATH + imgPath1;
        imgPath2 = BASE_PATH + imgPath2;
        imgPath3 = BASE_PATH + imgPath3;
        try {
            // 检查并创建目录
            File outputFile = new File(outputPath);
            File parentDir = outputFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                System.out.println("尝试创建目录: " + parentDir.getAbsolutePath());
                if (!parentDir.mkdirs()) {
                    throw new IOException("无法创建目录: " + parentDir.getAbsolutePath());
                }
                System.out.println("目录创建成功: " + parentDir.getAbsolutePath());
            }
            reader = new PdfReader(MODEL_);
            fos = new FileOutputStream(outputPath);
            stamper = new PdfStamper(reader, fos);

            // 设置支持中文的字体
            BaseFont baseFont = BaseFont.createFont("C:/Windows/Fonts/simhei.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            AcroFields form = stamper.getAcroFields();
            form.addSubstitutionFont(baseFont);

            // 设置文本域的值
            /* 产品名称 */
            setFieldWithFontAndSizeAndAlignment(form, "name", map.get("name"), baseFont, 19, Font.BOLD, Element.ALIGN_CENTER);
            /* 任务批次号 */
            setFieldWithFontAndSizeAndAlignment(form, "pch",  map.get("pch"), baseFont, 19, Font.BOLD, Element.ALIGN_CENTER);
            /* 生产日期 */
//            setFieldWithFontAndSizeAndAlignment(form, "licenseNumber",  map.get("licenseNumber"), baseFont, 14, Font.BOLD, Element.ALIGN_CENTER);
            setFieldWithFontAndSizeAndAlignment(form, "licenseNumber", map.get("licenseNumber"), baseFont, 14, Font.BOLD, Element.ALIGN_CENTER, BaseColor.RED);

            /* 钢瓶编号 */
            setFieldWithFontAndSizeAndAlignment(form, "number",  map.get("number"), baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            /* 重量 */
            setFieldWithFontAndSizeAndAlignment(form, "weight", map.get("weight"), baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            /* 实测水容积或公称容积 */
            setFieldWithFontAndSizeAndAlignment(form, "nominalVolume", map.get("nominalVolume"), baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            /* 盛装介质 */
            setFieldWithFontAndSizeAndAlignment(form, "medium", map.get("medium"), baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            /* 固定值 */
            setFieldWithFontAndSizeAndAlignment(form, "text1", "正火", baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            setFieldWithFontAndSizeAndAlignment(form, "text2", "见阀体商标", baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            setFieldWithFontAndSizeAndAlignment(form, "text3", "见阀体", baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            /* 制造日期 */
            setFieldWithFontAndSizeAndAlignment(form, "createTime1", map.get("createTime1"), baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            /* 水压试验压力 */
            setFieldWithFontAndSizeAndAlignment(form, "hydrostaticPressure", map.get("hydrostaticPressure"), baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            /* 气密性试验压力 */
            setFieldWithFontAndSizeAndAlignment(form, "gasTightnessPressure", map.get("gasTightnessPressure"), baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);
            /* 筒体设计壁厚 */
            setFieldWithFontAndSizeAndAlignment(form, "wallThickness", map.get("wallThickness"), baseFont, 16, Font.NORMAL, Element.ALIGN_CENTER);

            // 遍历每一页，只在第三页和第四页插入图片
            int totalPages = reader.getNumberOfPages();
            for (int pageNumber = 1; pageNumber <= totalPages; pageNumber++) {
                if (pageNumber == 3) {
                    // 插入图片
                    // 获取图片的原始宽度和高度
                    Image image1 = Image.getInstance(imgPath1);
                    float width1 = image1.getWidth();
                    float height1 = image1.getHeight();


                    // 获取图片的原始宽度和高度
                    Image image2 = Image.getInstance(imgPath2);
                    float width2 = image2.getWidth();
                    float height2 = image2.getHeight();

                    insertImage(stamper, imgPath1, pageNumber, 142, 210, width1/6, height1/6);
                    insertImage(stamper, imgPath2, pageNumber, 330, 195, width2/3, height2/3);
                }else if (pageNumber == 4) {
                    // 获取图片的原始宽度和高度
                    Image image3 = Image.getInstance(imgPath2);
                    float width3 = image3.getWidth();
                    float height3 = image3.getHeight();
                    insertImage(stamper, imgPath3, pageNumber, 251, 130, width3/6, height3/6);
                }
            }


            // 设置表单域为只读（可选）
            stamper.setFormFlattening(true);

            // 记录pdf路径，便于维护
            MissionPdf missionPdf = new MissionPdf();
            missionPdf.setInfoId(Long.valueOf(map.get("infoId")));
            missionPdf.setCreateTime(DateUtils.getTime());
            missionPdf.setPath(outputPath);
            missionPdf.setPrCode(map.get("prCode"));
//            missionPdf.setCreateBy(ShiroUtils.getLoginName());
            instance.pdfService.insertMissionPdf(missionPdf);


        } catch (IOException | DocumentException e) {
            e.printStackTrace();
        } finally {
            // 关闭 PdfStamper
            if (stamper != null) {
                try {
                    stamper.close();
                } catch (DocumentException | IOException e) {
                    e.printStackTrace();
                }
            }
            // 关闭 FileOutputStream
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            // 关闭 PdfReader
            if (reader != null) {
                reader.close();
            }
        }
    }

    /**
     * 设置字体样式
     * @param form
     * @param fieldName
     * @param value
     * @param font
     * @param size
     * @param style
     * @param alignment
     * @throws IOException
     * @throws DocumentException
     */
    private static void setFieldWithFontAndSizeAndAlignment(AcroFields form, String fieldName, String value, BaseFont font, float size, int style, int alignment) throws IOException, DocumentException {
        Font textFont = new Font(font, size, style);
        form.setFieldProperty(fieldName, "textfont", textFont.getBaseFont(), null);
        form.setFieldProperty(fieldName, "textsize", size, null);
        form.setFieldProperty(fieldName, "textalign", alignment, null);
        form.setField(fieldName, value);
    }

    private static void setFieldWithFontAndSizeAndAlignment(AcroFields form, String fieldName, String value, BaseFont baseFont, int fontSize, int fontStyle, int alignment, BaseColor color) {
        try {
            form.setFieldProperty(fieldName, "textfont", baseFont, null);
            form.setFieldProperty(fieldName, "textsize", fontSize, null);
            form.setFieldProperty(fieldName, "textalign", alignment, null);
            form.setFieldProperty(fieldName, "textcolor", color, null);
            form.setField(fieldName, value);
        } catch (DocumentException | IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 插入图片
     * @param stamper
     * @param imagePath
     * @param x
     * @param y
     * @param width
     * @param height
     * @throws IOException
     * @throws DocumentException
     */
    private static void insertImage(PdfStamper stamper, String imagePath, int pageNumber, float x, float y, float width, float height) throws IOException, DocumentException {
        // 读取图片
        Image image = Image.getInstance(imagePath);
        // 设置图片的位置和大小
        image.setAbsolutePosition(x, y);
        image.scaleToFit(width, height);

        // 获取指定页面的内容字节
        PdfContentByte contentByte = stamper.getOverContent(pageNumber);
        // 将图片添加到内容字节中
        contentByte.addImage(image);
    }
}