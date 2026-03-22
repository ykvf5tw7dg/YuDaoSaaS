package com.jyc.module.labor.util;

import com.jyc.module.labor.dto.MailConfigDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

/**
 * 邮件发送工具类
 */
@Slf4j
public class EmailUtils {

    /**
     * 创建邮件发送器
     *
     * @param config 邮件配置
     * @return JavaMailSender
     */
    public static JavaMailSender createMailSender(MailConfigDTO config) {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(config.getServer());
        mailSender.setPort(config.getPort());
        mailSender.setUsername(config.getUsername());
        mailSender.setPassword(config.getPassword());
        mailSender.setDefaultEncoding("UTF-8");

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        
        // 根据端口决定SSL/TLS配置
        // 465端口使用SSL，587或其他端口使用TLS
        int port = config.getPort() != null ? config.getPort() : 587;
        if (port == 465) {
            // SSL连接
            props.put("mail.smtp.ssl.enable", "true");
            props.put("mail.smtp.starttls.enable", "false");
        } else {
            // TLS连接
            props.put("mail.smtp.ssl.enable", "false");
            props.put("mail.smtp.starttls.enable", "true");
        }
        
        // 增加超时时间到60秒
        props.put("mail.smtp.connectiontimeout", "60000");
        props.put("mail.smtp.timeout", "60000");
        props.put("mail.smtp.writetimeout", "60000");
        
        // 添加socket工厂配置，解决某些邮件服务器连接问题
        if (port == 465) {
            props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
            props.put("mail.smtp.socketFactory.port", String.valueOf(port));
            props.put("mail.smtp.socketFactory.fallback", "false");
        }

        return mailSender;
    }

    /**
     * 发送工资条邮件
     *
     * @param mailSender  邮件发送器
     * @param to          收件人邮箱
     * @param subject     邮件主题
     * @param content     邮件正文
     * @param attachment  附件（PDF工资条）
     * @param fileName    附件文件名
     * @return 是否发送成功
     */
    public static boolean sendPayslipEmail(
            JavaMailSender mailSender,
            String from,
            String to,
            String subject,
            String content,
            byte[] attachment,
            String fileName) {
        
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(content, true); // true表示HTML格式
            
            // 添加附件
            if (attachment != null && attachment.length > 0) {
                helper.addAttachment(fileName, () -> new java.io.ByteArrayInputStream(attachment), "application/pdf");
            }
            
            mailSender.send(message);
            log.info("邮件发送成功: {}", to);
            return true;
            
        } catch (MessagingException e) {
            log.error("邮件发送失败: {}, 错误: {}", to, e.getMessage(), e);
            return false;
        }
    }

    /**
     * 生成工资条邮件正文
     * 格式与原有实现完全一致
     *
     * @param employeeName 员工姓名
     * @param month        月份（格式：yyyy年MM月）
     * @return HTML格式的邮件正文
     */
    public static String generatePayslipEmailContent(String employeeName, String month) {
        // 获取当前日期，格式为 yyyy-MM-dd
        String currentDate = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        
        // 解析月份获取年月信息用于英文格式
        // month 格式为 "yyyy年MM月"，需要提取年份和月份
        String englishMonth = month;
        if (month != null && month.contains("年") && month.contains("月")) {
            try {
                String yearPart = month.split("年")[0];
                String monthPart = month.split("年")[1].replace("月", "");
                englishMonth = monthPart + ", " + yearPart;
            } catch (Exception e) {
                englishMonth = month;
            }
        }
        
        return "<html>\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <style>\n" +
                "        body { font-family: Arial, sans-serif; line-height: 1.8; color: #333; font-size: 14px; text-align: left; }\n" +
                "        .container { padding: 20px; }\n" +
                "        .content { padding: 0; }\n" +
                "        .notes { margin-top: 20px; }\n" +
                "        .notes-title { font-weight: bold; margin-bottom: 10px; }\n" +
                "        .note-item { margin-bottom: 8px; }\n" +
                "        .signature { margin-top: 30px; }\n" +
                "        p { margin: 0 0 10px 0; text-align: left; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <div class=\"content\">\n" +
                "            <p>尊敬的" + employeeName + "：</p>\n" +
                "            <p>Dear " + employeeName + ",</p>\n" +
                "            <p>您好！附件为您 " + month + " 的工资条，请查收。</p>\n" +
                "            <p>Please find your pay slip attached for " + englishMonth + ".</p>\n" +
                "            <div class=\"notes\">\n" +
                "                <p class=\"notes-title\">注意事项：</p>\n" +
                "                <p class=\"notes-title\">Notes:</p>\n" +
                "                <p class=\"note-item\">1. 工资条已加密，密码为您身份证号码后 6 位。</p>\n" +
                "                <p class=\"note-item\">The pay slip is encrypted. The password is the last six digits of your ID number.</p>\n" +
                "                <p class=\"note-item\">2. 如有任何疑问，请及时与人力资源部门联系。</p>\n" +
                "                <p class=\"note-item\">If you have any questions, please feel free to contact the Human Resources Department.</p>\n" +
                "                <p class=\"note-item\">3. 薪酬属于私人及保密信息，未免疑义，请勿泄露或与他人交流。</p>\n" +
                "                <p class=\"note-item\">Compensation is private and confidential information. To avoid any misunderstanding, please do not disclose or discuss it with others.</p>\n" +
                "            </div>\n" +
                "            <div class=\"signature\">\n" +
                "                <p>Best regards,</p>\n" +
                "                <br>\n" +
                "                <p>人力资源部</p>\n" +
                "                <p>Human Resources Department</p>\n" +
                "                <p>" + currentDate + "</p>\n" +
                "            </div>\n" +
                "        </div>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>";
    }

    /**
     * 生成工资条邮件主题
     *
     * @param month 月份
     * @return 邮件主题
     */
    public static String generatePayslipSubject(String month) {
        return month + "工资条";
    }
}