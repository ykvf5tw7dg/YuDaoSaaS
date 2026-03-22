# 工资条功能迁移计划

## 1. 项目概述

### 1.1 迁移目标

将 `joyang-hr-assistant` Python Flask 项目中的工资条发送功能迁移到 `joyang-oa` Java Spring Boot 项目的 `jyc-module-labor` 模块中。

### 1.2 当前状态

`jyc-module-labor` 模块已存在，当前通过 `LaborAssistantClient` 代理请求到 Flask 服务：

```
前端 → SalaryController → LaborAssistantClient → Flask服务
```

迁移后：

```
前端 → SalaryController → SalarySlipService（Java实现）
```

### 1.3 源项目核心文件

| 文件路径 | 功能描述 |
|---------|---------|
| `app/services/salary_service.py` | 核心工资条处理服务 |
| `app/models/mail_config.py` | 邮件配置数据模型 |
| `app/config/email_templates.py` | 邮件模板配置 |

## 2. 技术选型

### 2.1 依赖对照

| Python 库 | Java 对应库 | 用途 |
|----------|------------|------|
| openpyxl | Apache POI（已有） | Excel 文件处理 |
| reportlab | OpenPDF | PDF 生成 |
| PyPDF2 | Apache PDFBox（已有） | PDF 加密 |
| smtplib | Spring Mail | 邮件发送 |

### 2.2 需要添加的依赖

```xml
<!-- PDF 生成 - OpenPDF -->
<dependency>
    <groupId>com.github.librepdf</groupId>
    <artifactId>openpdf</artifactId>
    <version>1.3.30</version>
</dependency>

<!-- 邮件发送 -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-mail</artifactId>
</dependency>
```

## 3. 实现方案

### 3.1 新增文件

```
jyc-module-labor-biz/src/main/java/com/jyc/module/labor/
├── service/
│   ├── SalarySlipService.java              # 工资条发送服务接口
│   └── impl/
│       └── SalarySlipServiceImpl.java      # 工资条发送服务实现
├── util/
│   ├── ExcelUtils.java                     # Excel解析工具类
│   ├── PdfUtils.java                       # PDF生成工具类
│   └── EmailUtils.java                     # 邮件发送工具类
└── dto/
    ├── EmployeeSalaryDTO.java              # 员工工资数据DTO
    └── MailConfigDTO.java                  # 邮件配置DTO
```

### 3.2 修改文件

- `SalaryController.java` - 修改代理接口为直接调用
- `pom.xml` - 添加必要依赖

### 3.3 核心功能实现

#### 3.3.1 Excel 文件解析

```java
// ExcelUtils.java
public class ExcelUtils {
    // 校验Excel模板格式
    public static boolean validateExcelTemplate(MultipartFile file, String type);
    
    // 读取员工花名册
    public static List<EmployeeDTO> readEmployeeFile(MultipartFile file);
    
    // 读取工资表
    public static List<SalaryDTO> readSalaryFile(MultipartFile file);
    
    // 合并员工数据和工资数据
    public static List<EmployeeSalaryDTO> mergeData(
        List<EmployeeDTO> employees, 
        List<SalaryDTO> salaries
    );
}
```

#### 3.3.2 PDF 工资条生成

```java
// PdfUtils.java
public class PdfUtils {
    // 生成PDF工资条
    public static byte[] generatePayslip(EmployeeSalaryDTO employee, 
                                          MultipartFile salaryTemplate);
    
    // 加密PDF（使用身份证后6位）
    public static byte[] encryptPdf(byte[] pdfBytes, String password);
}
```

#### 3.3.3 邮件发送

```java
// EmailUtils.java
public class EmailUtils {
    // 发送工资条邮件
    public static boolean sendSalarySlipEmail(
        MailConfigDTO config,
        String toEmail,
        String subject,
        String body,
        byte[] attachment,
        String filename
    );
}
```

#### 3.3.4 工资条发送服务

```java
// SalarySlipService.java
public interface SalarySlipService {
    // 处理工资条发送
    void processSalarySlip(
        MultipartFile salaryFile,
        MultipartFile employeeFile,
        MailConfigDTO mailConfig
    );
    
    // 获取邮件配置
    MailConfigDTO getMailConfig();
    
    // 保存邮件配置
    void saveMailConfig(MailConfigDTO config);
}
```

## 4. API 接口变更

### 4.1 现有接口（代理到Flask）

| 方法 | 路径 | 说明 |
|-----|------|------|
| GET | `/labor/salary/load-config` | 代理到Flask加载配置 |
| POST | `/labor/salary/save-config` | 代理到Flask保存配置 |
| POST | `/labor/salary/process-salary-file` | 代理到Flask处理文件 |

### 4.2 迁移后接口（Java实现）

| 方法 | 路径 | 说明 |
|-----|------|------|
| GET | `/labor/salary/mail-config` | 获取邮件配置 |
| POST | `/labor/salary/mail-config` | 保存邮件配置 |
| POST | `/labor/salary/send` | 发送工资条 |
| POST | `/labor/salary/test-mail` | 测试邮件连接 |

## 5. 实施步骤

### 步骤1：添加依赖

修改 `jyc-module-labor-biz/pom.xml`，添加 OpenPDF 和 Spring Mail 依赖。

### 步骤2：创建DTO类

创建 `EmployeeSalaryDTO` 和 `MailConfigDTO`。

### 步骤3：创建工具类

- `ExcelUtils` - Excel解析
- `PdfUtils` - PDF生成和加密
- `EmailUtils` - 邮件发送

### 步骤4：创建服务

创建 `SalarySlipService` 接口和实现类。

### 步骤5：更新Controller

修改 `SalaryController`，将代理调用改为直接调用本地服务。

### 步骤6：测试验证

测试各功能模块是否正常工作。

## 6. 注意事项

### 6.1 中文字体处理

PDF生成需要处理中文字体，使用系统字体或内嵌字体：

```java
// 使用系统字体
String fontPath = "/usr/share/fonts/truetype/wqy/wqy-microhei.ttc";
// 或Windows字体
String fontPath = "C:/Windows/Fonts/simhei.ttf";
```

### 6.2 异步处理

工资条发送是耗时操作，建议使用异步处理：

```java
@Async
public void processSalarySlipAsync(...) {
    // 异步处理
}
```

### 6.3 邮件配置存储

邮件配置继续使用现有的存储方式（从Flask获取），后续可以考虑迁移到Java端。

## 7. 文件清单

### 新增文件

1. `SalarySlipService.java` - 服务接口
2. `SalarySlipServiceImpl.java` - 服务实现
3. `ExcelUtils.java` - Excel工具类
4. `PdfUtils.java` - PDF工具类
5. `EmailUtils.java` - 邮件工具类
6. `EmployeeSalaryDTO.java` - 员工工资DTO
7. `MailConfigDTO.java` - 邮件配置DTO

### 修改文件

1. `pom.xml` - 添加依赖
2. `SalaryController.java` - 更新接口实现