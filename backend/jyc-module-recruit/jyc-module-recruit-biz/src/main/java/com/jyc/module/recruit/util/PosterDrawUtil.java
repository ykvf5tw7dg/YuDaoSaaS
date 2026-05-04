package com.jyc.module.recruit.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dal.dataobject.PosterTemplateDO;
import lombok.extern.slf4j.Slf4j;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 海报绘制工具类
 * 使用 Java2D Graphics2D 绘制海报
 */
@Slf4j
public class PosterDrawUtil {

    /**
     * 元素配置结构（对应前端 ElementConfig）
     */
    public static class ElementConfig {
        public String type;      // text, image, qrcode
        public String key;       // 元素标识
        public int x;            // X坐标
        public int y;            // Y坐标
        public int width;        // 宽度
        public int height;       // 高度
        public Integer fontSize; // 字体大小（文本元素）
        public String fontColor; // 字体颜色（文本元素）
        public String backgroundColor; // 背景颜色
        public String align;     // 对齐方式：left, center, right
        public Boolean bold;     // 是否粗体
        public Integer borderRadius; // 圆角半径
        public String placeholder; // 占位文本
        public String format;    // 日期格式（可选，如 yyyy-MM-dd）
    }

/**
     * 根据模板和职位数据绘制海报
     *
     * @param template        海报模板
     * @param job             职位数据
     * @param qrcodeContent   二维码内容（如小程序链接）
     * @param backgroundImage 背景图片（从OSS加载），可选
     * @return BufferedImage 海报图片
     */
    public static BufferedImage drawPoster(PosterTemplateDO template, JobRequirementDO job, String qrcodeContent, BufferedImage backgroundImage) {
        if (template == null || job == null) {
            log.error("模板或职位数据为空，无法绘制海报");
            return null;
        }

        int width = template.getWidth();
        int height = template.getHeight();
        String backgroundType = template.getBackgroundType();
        String backgroundValue = template.getBackgroundValue();

        log.info("开始绘制海报");

        // 1. 创建画布
        BufferedImage poster = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = poster.createGraphics();

        // 设置抗锯齿
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // 2. 绘制背景
        drawBackground(g2d, width, height, backgroundType, backgroundValue, backgroundImage);

        // 3. 解析并绘制元素
        try {
            List<ElementConfig> elements = parseElementsJson(template.getElementsJson());
            for (ElementConfig element : elements) {
                drawElement(g2d, element, job, qrcodeContent);
            }
        } catch (Exception e) {
            log.error("解析元素配置失败: {}", e.getMessage(), e);
        }

        g2d.dispose();
        log.info("海报绘制完成");

        return poster;
    }

    /**
     * 绘制背景
     */
    private static void drawBackground(Graphics2D g2d, int width, int height, String backgroundType, String backgroundValue, BufferedImage backgroundImage) {
        if ("color".equals(backgroundType)) {
            // 纯色背景
            Color bgColor = parseColor(backgroundValue);
            g2d.setColor(bgColor);
            g2d.fillRect(0, 0, width, height);
            log.debug("绘制纯色背景: {}", backgroundValue);

        } else if ("image".equals(backgroundType)) {
            // 图片背景
            if (backgroundImage != null) {
                g2d.drawImage(backgroundImage, 0, 0, width, height, null);
                log.debug("绘制图片背景成功");
            } else {
                // 图片加载失败，使用白色背景
                g2d.setColor(Color.WHITE);
                g2d.fillRect(0, 0, width, height);
                log.warn("背景图片为空，使用白色背景");
            }
        } else {
            // 默认白色背景
            g2d.setColor(Color.WHITE);
            g2d.fillRect(0, 0, width, height);
        }
    }

    /**
     * 绘制单个元素
     */
    private static void drawElement(Graphics2D g2d, ElementConfig element, JobRequirementDO job, String qrcodeContent) {
        if (element == null) {
            return;
        }

        String type = element.type;
        log.debug("绘制元素 - 类型: {}, key: {}, 位置: ({}, {})", type, element.key, element.x, element.y);

        switch (type) {
            case "text":
                drawTextElement(g2d, element, job);
                break;
            case "qrcode":
                drawQrcodeElement(g2d, element, qrcodeContent);
                break;
            case "image":
                drawImageElement(g2d, element, job);
                break;
            default:
                log.warn("未知的元素类型: {}", type);
        }
    }

    /**
     * 绘制文本元素
     */
    private static void drawTextElement(Graphics2D g2d, ElementConfig element, JobRequirementDO job) {
        String content = getTextContent(element.key, job, element.placeholder, element.format);

        if (content == null || content.isEmpty()) {
            content = element.placeholder != null ? element.placeholder : "";
        }

        // 设置字体
        int fontSize = element.fontSize != null ? element.fontSize : 16;
        int fontStyle = element.bold != null && element.bold ? Font.BOLD : Font.PLAIN;
        Font font = new Font("Arial", fontStyle, fontSize);
        g2d.setFont(font);

        // 设置颜色
        Color textColor = parseColor(element.fontColor);
        g2d.setColor(textColor);

        // 绘制背景（如果有）
        if (element.backgroundColor != null) {
            Color bgColor = parseColor(element.backgroundColor);
            g2d.setColor(bgColor);
            
            // 圆角矩形背景
            if (element.borderRadius != null && element.borderRadius > 0) {
                g2d.fillRoundRect(element.x, element.y, element.width, element.height, element.borderRadius, element.borderRadius);
            } else {
                g2d.fillRect(element.x, element.y, element.width, element.height);
            }
            
            // 恢复文本颜色
            g2d.setColor(textColor);
        }

        // 设置对齐方式
        int textX = element.x;
        if ("center".equals(element.align)) {
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(content);
            textX = element.x + (element.width - textWidth) / 2;
        } else if ("right".equals(element.align)) {
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(content);
            textX = element.x + element.width - textWidth;
        }

        // 绘制文本（垂直居中）
        FontMetrics fm = g2d.getFontMetrics();
        int textY = element.y + (element.height - fm.getHeight()) / 2 + fm.getAscent();

        // 文本截断（超长文本）
        if (content.length() > 50) {
            content = content.substring(0, 47) + "...";
        }

        g2d.drawString(content, textX, textY);
    }

    /**
     * 绘制二维码元素
     */
    private static void drawQrcodeElement(Graphics2D g2d, ElementConfig element, String qrcodeContent) {
        if (qrcodeContent == null || qrcodeContent.isEmpty()) {
            log.warn("二维码内容为空，跳过绘制");
            return;
        }

        // 生成二维码图片
        BufferedImage qrcodeImage = QrcodeUtil.generateQrcode(qrcodeContent, element.width, element.height);
        if (qrcodeImage == null) {
            log.error("二维码生成失败");
            return;
        }

        // 绘制二维码
        g2d.drawImage(qrcodeImage, element.x, element.y, element.width, element.height, null);
        log.debug("二维码绘制完成 - 尺寸: {}x{}", element.width, element.height);
    }

    /**
     * 绘制图片元素
     */
    private static void drawImageElement(Graphics2D g2d, ElementConfig element, JobRequirementDO job) {
        // 图片元素暂不实现，可以扩展用于绘制公司Logo等
        log.debug("图片元素暂未实现 - key: {}", element.key);
    }

    /**
     * 从职位数据获取文本内容（根据元素key映射）
     */
    private static String getTextContent(String key, JobRequirementDO job, String placeholder, String format) {
        if (key == null) {
            return placeholder;
        }

        // 元素key与职位字段映射表（使用HashMap兼容Java 8）
        Map<String, String> mapping = new HashMap<>();
        
        // 日期相关key处理
        String lowerKey = key.toLowerCase().replace("-", "_").replace(" ", "_");
        if ("date".equals(lowerKey) || "current_date".equals(lowerKey) || "currentdate".equals(lowerKey)) {
            LocalDate now = LocalDate.now();
            if (format != null && !format.isEmpty()) {
                try {
                    return now.format(DateTimeFormatter.ofPattern(format));
                } catch (IllegalArgumentException e) {
                    log.warn("无效的日期格式: {}, 使用默认格式 yyyy-MM-dd", format);
                    return now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                }
            }
            return now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        
        // 职位数据映射
        if (job != null) {
            mapping.put("positionname", job.getPositionName() != null ? job.getPositionName() : "");
            mapping.put("position_name", job.getPositionName() != null ? job.getPositionName() : "");
            mapping.put("title", job.getPositionName() != null ? job.getPositionName() : "");
            mapping.put("salaryrange", job.getSalaryRange() != null ? job.getSalaryRange() : "");
            mapping.put("salary_range", job.getSalaryRange() != null ? job.getSalaryRange() : "");
            mapping.put("salary", job.getSalaryRange() != null ? job.getSalaryRange() : "");
            mapping.put("location", job.getWorkLocation() != null ? job.getWorkLocation() : "");
            mapping.put("work_location", job.getWorkLocation() != null ? job.getWorkLocation() : "");
            mapping.put("headcount", job.getHeadcount() != null ? job.getHeadcount() : "");
            mapping.put("description", job.getJobDescription() != null ? job.getJobDescription() : "");
            mapping.put("highlights", job.getJobHighlights() != null ? job.getJobHighlights() : "");
            
            // 发布日期映射
            if (job.getPublishDate() != null) {
                LocalDateTime publishDate = job.getPublishDate();
                String formattedDate = publishDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                mapping.put("publishdate", formattedDate);
                mapping.put("publish_date", formattedDate);
                mapping.put("发布日期", formattedDate);
            }
        }

        String value = mapping.get(lowerKey);

        return value != null ? value : placeholder;
    }

    /**
     * 解析颜色字符串（支持 #RRGGBB 格式）
     */
    private static Color parseColor(String colorStr) {
        if (colorStr == null || colorStr.isEmpty()) {
            return Color.BLACK;
        }

        try {
            if (colorStr.startsWith("#")) {
                return Color.decode(colorStr);
            }
            return Color.decode("#" + colorStr);
        } catch (NumberFormatException e) {
            log.warn("颜色解析失败: {}, 使用默认黑色", colorStr);
            return Color.BLACK;
        }
    }

    /**
     * 解析元素配置JSON
     */
    private static List<ElementConfig> parseElementsJson(String elementsJson) {
        if (elementsJson == null || elementsJson.isEmpty()) {
            return List.of();
        }

        try {
            return JSON.parseArray(elementsJson, ElementConfig.class);
        } catch (Exception e) {
            log.error("解析元素JSON失败: {}", e.getMessage());
            return List.of();
        }
    }

    /**
     * 将海报图片转换为字节数组（PNG格式）
     */
    public static byte[] posterToBytes(BufferedImage poster) {
        if (poster == null) {
            return null;
        }

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            javax.imageio.ImageIO.write(poster, "PNG", baos);
            return baos.toByteArray();
        } catch (IOException e) {
            log.error("海报转换为字节失败: {}", e.getMessage());
            return null;
        }
    }
}