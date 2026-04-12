package com.jyc.module.recruit.parser;

import com.jyc.module.recruit.parser.impl.DocxResumeParser;
import com.jyc.module.recruit.parser.impl.PdfResumeParser;
import com.jyc.module.recruit.parser.impl.TxtResumeParser;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 简历文件解析器工厂
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ResumeFileParserFactory {

    private final PdfResumeParser pdfResumeParser;
    private final DocxResumeParser docxResumeParser;
    private final TxtResumeParser txtResumeParser;

    /**
     * 所有解析器列表
     */
    private List<ResumeFileParser> getAllParsers() {
        return List.of(pdfResumeParser, docxResumeParser, txtResumeParser);
    }

    /**
     * 根据文件扩展名获取对应的解析器
     * @param extension 文件扩展名（如：pdf, docx, txt）
     * @return 对应的解析器
     * @throws RuntimeException 如果不支持的文件格式
     */
    public ResumeFileParser getParser(String extension) {
        if (extension == null || extension.isEmpty()) {
            throw new RuntimeException("文件扩展名不能为空");
        }

        // 移除可能的点号前缀
        String ext = extension.startsWith(".") ? extension.substring(1) : extension;
        ext = ext.toLowerCase();

        for (ResumeFileParser parser : getAllParsers()) {
            if (parser.supports(ext)) {
                log.debug("选择解析器: {} 用于扩展名: {}", parser.getClass().getSimpleName(), ext);
                return parser;
            }
        }

        throw new RuntimeException("不支持的简历文件格式: " + ext + "，仅支持 PDF、DOCX、TXT");
    }

    /**
     * 检查是否支持该文件格式
     * @param extension 文件扩展名
     * @return 是否支持
     */
    public boolean isSupported(String extension) {
        if (extension == null || extension.isEmpty()) {
            return false;
        }
        String ext = extension.startsWith(".") ? extension.substring(1) : extension;
        final String lowerExt = ext.toLowerCase();

        return getAllParsers().stream().anyMatch(p -> p.supports(lowerExt));
    }
}