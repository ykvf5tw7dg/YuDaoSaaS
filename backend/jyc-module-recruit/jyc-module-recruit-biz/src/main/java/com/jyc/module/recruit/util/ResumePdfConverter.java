package com.jyc.module.recruit.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.TimeUnit;

/**
 * PDF转换工具类
 * 使用LibreOffice命令行将DOCX转换为PDF，保持原始排版
 */
@Slf4j
@Component
public class ResumePdfConverter {

    // LibreOffice命令名称（不同系统可能不同）
    private static final String[] LIBREOFFICE_COMMANDS = {
            "libreoffice",     // Linux
            "soffice",         // macOS/Linux 通用
            "LibreOffice"      // macOS 应用名称
    };

    /**
     * 将DOCX转换为PDF
     * @param docxBytes DOCX文件字节
     * @return PDF文件字节
     */
    public byte[] convertDocxToPdf(byte[] docxBytes) throws IOException, InterruptedException {
        // 1. 保存DOCX到临时文件
        File tempDir = new File(System.getProperty("java.io.tmpdir"), "resume_convert");
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }

        String timestamp = String.valueOf(System.currentTimeMillis());
        File tempDocx = new File(tempDir, "resume_" + timestamp + ".docx");
        File pdfFile = new File(tempDir, "resume_" + timestamp + ".pdf");

        try {
            Files.copy(new ByteArrayInputStream(docxBytes), tempDocx.toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.info("开始转换DOCX到PDF: {}", tempDocx.getAbsolutePath());

            // 2. 获取可用的LibreOffice命令
            String libreOfficeCmd = findLibreOfficeCommand();
            if (libreOfficeCmd == null) {
                throw new IOException("未找到LibreOffice，请确保已安装并配置正确");
            }

            // 3. 调用LibreOffice转换
            ProcessBuilder pb = new ProcessBuilder(
                    libreOfficeCmd, "--headless", "--convert-to", "pdf",
                    tempDocx.getAbsolutePath(),
                    "--outdir", tempDir.getAbsolutePath()
            );
            pb.redirectErrorStream(true);

            Process process = pb.start();
            boolean finished = process.waitFor(60, TimeUnit.SECONDS);

            if (!finished) {
                process.destroyForcibly();
                throw new IOException("LibreOffice转换超时");
            }

            if (process.exitValue() != 0) {
                String output = new String(process.getInputStream().readAllBytes());
                throw new IOException("LibreOffice转换失败: " + output);
            }

            // 4. 读取生成的PDF
            if (!pdfFile.exists()) {
                throw new IOException("PDF文件未生成");
            }

            byte[] pdfBytes = Files.readAllBytes(pdfFile.toPath());

            log.info("DOCX转换PDF成功: {} bytes", pdfBytes.length);

            return pdfBytes;

        } finally {
            // 5. 清理临时文件（无论成功或失败）
            cleanupTempFile(tempDocx);
            cleanupTempFile(pdfFile);
        }
    }

    /**
     * 查找可用的LibreOffice命令
     */
    private String findLibreOfficeCommand() {
        for (String cmd : LIBREOFFICE_COMMANDS) {
            try {
                ProcessBuilder pb = new ProcessBuilder(cmd, "--version");
                Process process = pb.start();
                process.waitFor(5, TimeUnit.SECONDS);
                if (process.exitValue() == 0) {
                    log.info("找到LibreOffice命令: {}", cmd);
                    return cmd;
                }
            } catch (Exception e) {
                // 继续尝试下一个命令
            }
        }
        return null;
    }

    /**
     * 清理临时文件
     */
    private void cleanupTempFile(File file) {
        if (file != null && file.exists()) {
            try {
                file.delete();
            } catch (Exception e) {
                log.warn("清理临时文件失败: {}", file.getAbsolutePath());
            }
        }
    }

    /**
     * 检查LibreOffice是否可用
     */
    public boolean isLibreOfficeAvailable() {
        return findLibreOfficeCommand() != null;
    }
}