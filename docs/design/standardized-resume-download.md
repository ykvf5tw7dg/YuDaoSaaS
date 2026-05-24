# 下载格式化简历功能设计文档

## 1. 功能概述

将原始简历文件（PDF/Word/图片等）通过 LLM 解析提取结构化信息，生成标准化的 PDF 格式简历供下载。

## 2. 整体流程

```
原始简历文件 → 文本提取 → LLM结构化解析 → PDF生成 → 下载
```

## 3. 详细实现

### 3.1 前端触发

| 层级 | 文件 | 关键代码 |
|------|------|----------|
| 组件 | `ResumeAttachmentPreview.vue` | 按钮"下载格式化简历" |
| API | `resume.ts` | `downloadStandardizedResume(id, name)` |
| URL | - | `/recruit-api/resume/download-standardized/{id}` |

**前端代码片段**：
```typescript
// ResumeAttachmentPreview.vue
const handleDownloadStandardized = async () => {
  if (!props.resumeId) {
    ElMessage.warning('简历ID不存在')
    return
  }
  standardizeLoading.value = true
  try {
    await downloadStandardizedResume(props.resumeId, props.name || '未知')
    ElMessage.success('格式化简历下载成功')
  } catch {
    ElMessage.error('格式化简历下载失败，请确保简历附件存在且可解析')
  } finally {
    standardizeLoading.value = false
  }
}
```

### 3.2 后端 Controller

**文件**：`ResumeController.java`

```java
@GetMapping("/download-standardized/{resumeId}")
@Operation(summary = "下载格式化简历")
public void downloadStandardizedResume(@PathVariable Integer resumeId, HttpServletResponse response) {
    resumeService.downloadStandardizedResume(resumeId, response);
}
```

### 3.3 Service 核心逻辑

**文件**：`ResumeServiceImpl.java`（line 504-594）

| 步骤 | 代码位置 | 说明 |
|------|----------|------|
| ① 获取简历实体 | line 505 | `getResumeById(resumeId)` - 检查简历是否存在 |
| ② 校验附件 | line 509-511 | 检查 `resumeAttachment` 字段是否为空 |
| ③ 获取原始文件 | line 516 | `resumeFileService.getFile(objectName)` - 从 OSS 获取字节 |
| ④ 解析文件内容 | line 521-554 | 根据扩展名选择解析器（PDF/Word），提取纯文本 |
| ⑤ 内容校验 | line 556-563 | 检查非空 + 长度限制（≤50万字符） |
| ⑥ LLM 结构化解析 | line 566 | `llmService.parseResume(fileContent)` - 返回 Map |
| ⑦ 生成格式化 PDF | line 573 | `generateFormattedPdf(parsedData)` - 使用 PDFBox |
| ⑧ 返回文件流 | line 577-586 | 设置 Content-Type + Content-Disposition |

**核心代码**：
```java
@Override
public void downloadStandardizedResume(Integer resumeId, HttpServletResponse response) {
    ResumeDO resume = getResumeById(resumeId);
    if (resume == null) {
        throw new ServiceException(RESUME_NOT_FOUND);
    }
    if (resume.getResumeAttachment() == null) {
        throw new ServiceException(400, "简历附件不存在");
    }

    String objectName = resume.getResumeAttachment();
    try {
        // 1. 获取原始文件
        byte[] fileBytes = resumeFileService.getFile(objectName);
        String extension = getFileExtension(objectName);

        // 2. 提取文本内容
        String fileContent;
        if (parserFactory.isSupported(extension)) {
            ResumeFileParser parser = parserFactory.getParser(extension);
            // 创建临时 MultipartFile 用于解析
            MultipartFile tempFile = createTempMultipartFile(fileBytes, objectName);
            fileContent = parser.parse(tempFile);
        } else if ("pdf".equalsIgnoreCase(extension)) {
            // PDFBox 直接提取
            PDDocument document = PDDocument.load(fileBytes);
            PDFTextStripper stripper = new PDFTextStripper();
            fileContent = stripper.getText(document);
            document.close();
        } else {
            throw new ServiceException(400, "不支持的简历文件格式: " + extension);
        }

        // 3. 内容校验
        if (fileContent == null || fileContent.trim().isEmpty()) {
            throw new ServiceException(400, "无法从简历文件中提取文本内容");
        }
        if (fileContent.length() > 500_000) {
            throw new ServiceException(400, "简历文件内容过大（超过50万字符），请尝试拆分后上传");
        }

        // 4. LLM 结构化解析
        Map<String, Object> parsedData = llmService.parseResume(fileContent);
        if (parsedData == null || parsedData.isEmpty()) {
            throw new ServiceException(500, "LLM解析简历失败，返回结果为空");
        }

        // 5. 生成格式化 PDF
        byte[] formattedPdf = generateFormattedPdf(parsedData);

        // 6. 返回 PDF
        String filename = URLEncoder.encode(
            resume.getName() + "_标准化简历.pdf", "UTF-8");
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + filename);
        response.setContentLength(formattedPdf.length);
        response.getOutputStream().write(formattedPdf);
        response.getOutputStream().flush();

    } catch (ServiceException e) {
        throw e;
    } catch (Exception e) {
        throw new ServiceException(500, "下载格式化简历失败: " + e.getMessage());
    }
}
```

### 3.4 PDF 生成逻辑

**文件**：`ResumeServiceImpl.java`（line 599-704）

使用 **Apache PDFBox** 生成 A4 格式 PDF。

**关键步骤**：
1. 创建 `PDDocument` + A4 页面
2. 加载中文字体（NotoSansCJK/WQY/黑体）
3. 分区块写入内容
4. 处理分页逻辑（内容超出时换页）
5. 输出为字节数组

**PDF 结构**：
```
┌─────────────────────────────────────┐
│           个人简历                   │  (标题 18pt)
├─────────────────────────────────────┤
│ 基本信息                             │
│   姓名: xxx    性别: xxx             │
│   手机: xxx    邮箱: xxx             │
│   应聘职位: xxx                      │
├─────────────────────────────────────┤
│ 教育背景                             │
│   毕业院校: xxx    学历: xxx         │
│   专业: xxx                          │
│   教育经历列表...                    │
├─────────────────────────────────────┤
│ 工作经历                             │
│   公司A | 职位 | 时间                │
│   工作内容描述...                    │
├─────────────────────────────────────┤
│ 项目经历                             │
│   项目A | 角色 | 时间                │
│   项目描述...                        │
├─────────────────────────────────────┤
│ 专业技能                             │
│   Java, Spring, MySQL...            │
├─────────────────────────────────────┤
│ 荣誉与奖励                           │
│ 科研成果                             │
└─────────────────────────────────────┘
```

**代码片段**：
```java
private byte[] generateFormattedPdf(Map<String, Object> data) throws IOException {
    PDDocument document = new PDDocument();
    try {
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);

        // 加载中文字体
        PDType0Font font = loadChineseFont(document);

        PDPageContentStream cs = new PDPageContentStream(document, page);
        float margin = 50;
        float y = page.getMediaBox().getHeight() - 50;

        // 标题
        y = writeLine(cs, font, 18, margin, y, "个人简历", true);

        // 基本信息
        y = writeSectionTitle(cs, font, margin, y, "基本信息");
        y = writeField(cs, font, margin, y, "姓名", getStr(data, "name"));
        y = writeField(cs, font, margin, y, "性别", getStr(data, "gender"));
        y = writeField(cs, font, margin, y, "手机", getStr(data, "phone"));
        y = writeField(cs, font, margin, y, "邮箱", getStr(data, "email"));
        y = writeField(cs, font, margin, y, "应聘职位", getStr(data, "appliedPosition"));

        // 教育背景
        y = writeSectionTitle(cs, font, margin, y, "教育背景");
        y = writeField(cs, font, margin, y, "毕业院校", getStr(data, "graduateSchool"));
        y = writeField(cs, font, margin, y, "学历", getStr(data, "educationLevel"));
        y = writeField(cs, font, margin, y, "专业", getStr(data, "major"));
        // 教育经历详情
        if (data.get("education") instanceof List) {
            y = writeListSection(cs, font, margin, y, "教育经历", (List) data.get("education"), page);
        }

        // 工作经历
        if (data.get("workExperience") instanceof List) {
            y = writeSectionTitle(cs, font, margin, y, "工作经历");
            y = writeListSection(cs, font, margin, y, null, (List) data.get("workExperience"), page);
        }

        // 项目经历、技能、证书等...

        cs.close();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        document.save(baos);
        return baos.toByteArray();
    } finally {
        document.close();
    }
}
```

### 3.5 中文字体加载

**字体搜索路径**（优先级从高到低）：
```
/usr/local/share/fonts/NotoSansCJKsc-Regular.otf    (Linux/macOS 手动安装)
/usr/share/fonts/truetype/wqy/wqy-microhei.ttc      (Linux 系统字体)
/usr/share/fonts/truetype/noto/NotoSansCJK-Regular.ttc
/usr/share/fonts/chinese/simhei.ttf                 (Linux 中文字体)
/System/Library/Fonts/Supplemental/Arial Unicode.ttf (macOS 系统字体)
C:/Windows/Fonts/simhei.ttf                         (Windows 黑体)
```

**代码**：
```java
private PDType0Font loadChineseFont(PDDocument document) throws IOException {
    String[] paths = {
        "/usr/local/share/fonts/NotoSansCJKsc-Regular.otf",
        "/usr/share/fonts/truetype/wqy/wqy-microhei.ttc",
        "/System/Library/Fonts/Supplemental/Arial Unicode.ttf",
        "C:/Windows/Fonts/simhei.ttf"
    };
    for (String path : paths) {
        File f = new File(path);
        if (f.exists() && f.canRead()) {
            return PDType0Font.load(document, f);
        }
    }
    throw new IOException("未找到可用的中文字体");
}
```

## 4. LLM 解析返回结构

`llmService.parseResume(fileContent)` 返回的 Map 结构：

```json
{
  "name": "张三",
  "gender": "男",
  "birthDate": "1990-01-01",
  "phone": "13800138000",
  "email": "test@example.com",
  "appliedPosition": "Java开发工程师",
  "graduateSchool": "清华大学",
  "educationLevel": "本科",
  "major": "计算机科学",
  "graduationDate": "2012-06",
  "education": [
    {
      "school": "清华大学",
      "degree": "本科",
      "major": "计算机科学",
      "startDate": "2008-09",
      "endDate": "2012-06"
    }
  ],
  "workExperience": [
    {
      "company": "阿里巴巴",
      "position": "高级Java工程师",
      "startDate": "2012-07",
      "endDate": "2018-03",
      "description": "负责核心交易系统开发..."
    }
  ],
  "projectExperience": [
    {
      "name": "分布式交易系统",
      "role": "技术负责人",
      "description": "设计并实现高并发交易系统..."
    }
  ],
  "skills": ["Java", "Spring Boot", "MySQL", "Redis", "Kafka"],
  "certifications": ["阿里云认证架构师", "PMP项目管理认证"],
  "researchAchievements": ["发表SCI论文2篇"]
}
```

## 5. 关键依赖

| 组件 | 作用 | 备注 |
|------|------|------|
| `ResumeFileParserFactory` | 文件解析器工厂 | 支持 PDF/Word/图片等 |
| `ResumeFileParser` | 具体解析器 | PDFBox, Apache POI, OCR |
| `LlmService` | LLM 结构化提取 | parseResume() 方法 |
| `Apache PDFBox` | PDF 文档生成 | PDDocument, PDPageContentStream |
| `中文字体` | PDF 中文显示 | NotoSansCJK/WQY/黑体 |
| `OSS/文件存储` | 原始文件存储 | resumeFileService.getFile() |

## 6. 错误处理

| 错误场景 | 处理方式 |
|----------|----------|
| 简历不存在 | `RESUME_NOT_FOUND` 异常 |
| 附件为空 | 400: "简历附件不存在" |
| 不支持的文件格式 | 400: "不支持的简历文件格式: {ext}" |
| 文件内容为空 | 400: "无法从简历文件中提取文本内容" |
| 内容过大（>50万字符） | 400: "简历文件内容过大..." |
| LLM 解析失败 | 500: "LLM解析简历失败，返回结果为空" |
| 字体加载失败 | 500: "未找到可用的中文字体" |
| PDF 生成异常 | 500: "下载格式化简历失败" |

## 7. 限制与注意事项

1. **文件格式**：支持 PDF、Word（doc/docx），其他格式需扩展解析器
2. **文件大小**：文本内容限制 50万字符（避免 OOM / LLM token 超限）
3. **中文字体**：服务器需预装字体文件，否则 PDF 无法显示中文
4. **LLM 依赖**：依赖外部 LLM 服务，需确保服务可用
5. **性能考虑**：LLM 解析耗时较长（数秒），建议异步处理或缓存结果

## 8. 后续优化建议

1. **缓存机制**：对同一简历的解析结果缓存，避免重复调用 LLM
2. **异步处理**：先触发解析，后台生成 PDF，用户稍后下载
3. **模板定制**：支持不同 PDF 模板样式（企业定制）
4. **批量导出**：支持批量导出格式化简历

## 9. 修订记录

| 日期 | 版本 | 修订内容 |
|------|------|----------|
| 2026-05-24 | 1.0 | 初始版本，完整记录实现逻辑 |