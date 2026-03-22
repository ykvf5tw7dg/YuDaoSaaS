package com.jyc.module.labor.service.impl;

import cn.iocoder.yudao.framework.websocket.core.sender.WebSocketMessageSender;
import com.jyc.module.labor.dal.dataobject.MailConfigDO;
import com.jyc.module.labor.dal.mysql.MailConfigMapper;
import com.jyc.module.labor.dto.EmployeeSalaryDTO;
import com.jyc.module.labor.dto.MailConfigDTO;
import com.jyc.module.labor.dto.ProcessMessageDTO;
import com.jyc.module.labor.dto.SalaryTableDTO;
import com.jyc.module.labor.service.SalarySlipService;
import com.jyc.module.labor.util.EmailUtils;
import com.jyc.module.labor.util.ExcelUtils;
import com.jyc.module.labor.util.PdfUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * 工资条发送服务实现
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class SalarySlipServiceImpl implements SalarySlipService {

    private final WebSocketMessageSender webSocketMessageSender;
    private final MailConfigMapper mailConfigMapper;

    @Override
    public ProcessResult processSalarySlips(
            byte[] salaryFileData,
            byte[] employeeFileData,
            MailConfigDTO mailConfig,
            String sessionId,
            Consumer<ProcessMessageDTO> progressCallback) {

        List<String> errors = new ArrayList<>();
        int successCount = 0;
        int failedCount = 0;

        try {
            // 1. 解析Excel文件（使用新方法读取合并单元格信息）
            if (progressCallback != null) {
                progressCallback.accept(ProcessMessageDTO.info("正在解析工资表文件..."));
            }

            SalaryTableDTO salaryTable = ExcelUtils.readSalaryFileWithMergeInfo(salaryFileData);

            if (progressCallback != null) {
                progressCallback.accept(ProcessMessageDTO.info("正在解析员工花名册文件..."));
            }

            List<Map<String, String>> employeeData = readEmployeeFileFromBytes(employeeFileData);

            // 2. 合并数据（使用新方法保留表格结构信息）
            if (progressCallback != null) {
                progressCallback.accept(ProcessMessageDTO.info("正在合并员工数据..."));
            }

            List<EmployeeSalaryDTO> employees = ExcelUtils.mergeDataWithTableInfo(employeeData, salaryTable);

            if (employees.isEmpty()) {
                if (progressCallback != null) {
                    progressCallback.accept(ProcessMessageDTO.error("没有找到有效的员工数据", "数据为空"));
                }
                return new ProcessResult(0, 0, 0, Collections.singletonList("没有找到有效的员工数据"));
            }

            int totalCount = employees.size();

            if (progressCallback != null) {
                progressCallback.accept(ProcessMessageDTO.info(
                        String.format("共找到 %d 条员工记录，开始处理...", totalCount)));
            }

            // 3. 创建邮件发送器
            javax.mail.Session mailSession = createMailSession(mailConfig);

            // 4. 处理每个员工
            String month = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy年MM月"));

            for (int i = 0; i < employees.size(); i++) {
                EmployeeSalaryDTO employee = employees.get(i);
                int processedCount = i + 1;

                try {
                    // 发送进度更新
                    if (progressCallback != null) {
                        int progress = (int) ((processedCount * 100.0) / totalCount);
                        progressCallback.accept(ProcessMessageDTO.progress(
                                String.format("正在处理: %s", employee.getName()),
                                progress,
                                processedCount,
                                totalCount,
                                successCount,
                                failedCount));
                    }

                    // 生成PDF（使用新方法保留合并单元格格式）
                    byte[] pdfBytes = PdfUtils.generatePayslipWithMergeInfo(employee);

                    // 加密PDF（使用身份证后6位作为密码）
                    String password = getIdCardLast6(employee.getIdCard());
                    byte[] encryptedPdf = PdfUtils.encryptPdf(pdfBytes, password);

                    // 发送邮件
                    String subject = EmailUtils.generatePayslipSubject(month);
                    String content = EmailUtils.generatePayslipEmailContent(employee.getName(), month);
                    String fileName = String.format("%s_工资条.pdf", employee.getName());
                    
                    // 如果 fromAddress 为空，使用 username 作为发件人
                    String fromAddress = mailConfig.getFromAddress();
                    if (fromAddress == null || fromAddress.isEmpty()) {
                        fromAddress = mailConfig.getUsername();
                    }

                    boolean sent = EmailUtils.sendPayslipEmail(
                            EmailUtils.createMailSender(mailConfig),
                            fromAddress,
                            employee.getEmail(),
                            subject,
                            content,
                            encryptedPdf,
                            fileName);

                    if (sent) {
                        successCount++;
                        log.info("工资条发送成功: {} ({})", employee.getName(), employee.getEmail());
                    } else {
                        failedCount++;
                        String errorMsg = String.format("发送失败: %s (邮箱: %s)", employee.getName(), employee.getEmail());
                        errors.add(errorMsg);
                        log.warn("工资条发送失败: {} ({})", employee.getName(), employee.getEmail());
                        // 实时推送错误消息到前端
                        if (progressCallback != null) {
                            progressCallback.accept(ProcessMessageDTO.error(errorMsg, "邮件发送失败"));
                        }
                    }

                } catch (Exception e) {
                    failedCount++;
                    String errorMsg = String.format("处理失败: %s - %s", employee.getName(), e.getMessage());
                    errors.add(errorMsg);
                    log.error("处理员工工资条失败: {}", employee.getName(), e);
                    // 实时推送错误消息到前端
                    if (progressCallback != null) {
                        progressCallback.accept(ProcessMessageDTO.error(errorMsg, e.getClass().getSimpleName()));
                    }
                    // 继续处理下一个员工，不中断整个流程
                }
            }

            // 5. 发送完成通知
            if (progressCallback != null) {
                progressCallback.accept(ProcessMessageDTO.completed(successCount, failedCount));
            }

            return new ProcessResult(totalCount, successCount, failedCount, errors);

        } catch (Exception e) {
            log.error("处理工资条文件失败", e);
            if (progressCallback != null) {
                progressCallback.accept(ProcessMessageDTO.error("处理失败", e.getMessage()));
            }
            errors.add("处理失败: " + e.getMessage());
            return new ProcessResult(0, 0, 0, errors);
        }
    }

    @Override
    @Async
    public void processSalarySlipsAsync(
            byte[] salaryFileData,
            byte[] employeeFileData,
            MailConfigDTO mailConfig,
            Integer userType,
            Long userId) {

        processSalarySlips(salaryFileData, employeeFileData, mailConfig, null, 
                message -> {
                    // 使用 yudao-framework 的 WebSocketMessageSender 发送消息
                    // 通过 userType 和 userId 发送给特定用户
                    webSocketMessageSender.sendObject(userType, userId, "process_update", message);
                });
    }

    @Override
    public MailConfigDTO loadMailConfig(Long tenantId) {
        // 先查询租户特定配置
        MailConfigDO configDO = mailConfigMapper.selectByTenantId(tenantId != null ? tenantId.intValue() : null);
        
        // 如果没有租户配置，查询默认配置
        if (configDO == null) {
            configDO = mailConfigMapper.selectDefault();
        }
        
        if (configDO == null) {
            return null;
        }
        
        return convertToDTO(configDO);
    }

    @Override
    public void saveMailConfig(MailConfigDTO mailConfig) {
        // 查询是否已存在配置
        MailConfigDO existingConfig = null;
        if (mailConfig.getTenantId() != null) {
            existingConfig = mailConfigMapper.selectByTenantId(mailConfig.getTenantId());
        }
        
        if (existingConfig != null) {
            // 更新现有配置
            MailConfigDO updateDO = convertToDO(mailConfig);
            updateDO.setId(existingConfig.getId());
            mailConfigMapper.updateById(updateDO);
        } else {
            // 创建新配置
            MailConfigDO newConfig = convertToDO(mailConfig);
            mailConfigMapper.insert(newConfig);
        }
    }

    /**
     * 从字节数组读取工资表
     */
    private List<Map<String, String>> readSalaryFileFromBytes(byte[] data) throws Exception {
        try (ByteArrayInputStream bis = new ByteArrayInputStream(data);
             Workbook workbook = new XSSFWorkbook(bis)) {

            org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(0);

            // 读取表头（可能有合并单元格，读取前两行）
            org.apache.poi.ss.usermodel.Row headerRow1 = sheet.getRow(0);
            org.apache.poi.ss.usermodel.Row headerRow2 = sheet.getRow(1);

            List<String> headers = new ArrayList<>();
            // 合并两行表头
            for (int i = 0; i < Math.max(
                    headerRow1 != null ? headerRow1.getLastCellNum() : 0,
                    headerRow2 != null ? headerRow2.getLastCellNum() : 0); i++) {

                String h1 = headerRow1 != null && headerRow1.getCell(i) != null
                        ? getCellValueAsString(headerRow1.getCell(i)) : "";
                String h2 = headerRow2 != null && headerRow2.getCell(i) != null
                        ? getCellValueAsString(headerRow2.getCell(i)) : "";

                if (!h1.isEmpty() && !h2.isEmpty()) {
                    headers.add(h1 + "_" + h2);
                } else if (!h1.isEmpty()) {
                    headers.add(h1);
                } else if (!h2.isEmpty()) {
                    headers.add(h2);
                } else {
                    headers.add("Column_" + i);
                }
            }

            List<Map<String, String>> salaries = new ArrayList<>();

            // 读取数据行（从第3行开始）
            for (int i = 2; i <= sheet.getLastRowNum(); i++) {
                org.apache.poi.ss.usermodel.Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, String> salary = new java.util.HashMap<>();
                for (int j = 0; j < headers.size(); j++) {
                    org.apache.poi.ss.usermodel.Cell cell = row.getCell(j);
                    String value = cell != null ? getCellValueAsString(cell) : "";
                    salary.put(headers.get(j), value);
                }

                // 跳过空行
                if (salary.values().stream().allMatch(String::isEmpty)) {
                    continue;
                }

                salaries.add(salary);
            }

            log.info("读取工资表完成，共 {} 条记录", salaries.size());
            return salaries;
        }
    }

    /**
     * 从字节数组读取员工花名册
     */
    private List<Map<String, String>> readEmployeeFileFromBytes(byte[] data) throws Exception {
        List<Map<String, String>> employees = new ArrayList<>();

        try (ByteArrayInputStream bis = new ByteArrayInputStream(data);
             Workbook workbook = new XSSFWorkbook(bis)) {

            org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(0);

            // 读取表头
            org.apache.poi.ss.usermodel.Row headerRow = sheet.getRow(0);
            List<String> headers = new ArrayList<>();
            for (org.apache.poi.ss.usermodel.Cell cell : headerRow) {
                headers.add(getCellValueAsString(cell));
            }

            // 读取数据行
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                org.apache.poi.ss.usermodel.Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, String> employee = new java.util.HashMap<>();
                for (int j = 0; j < headers.size(); j++) {
                    org.apache.poi.ss.usermodel.Cell cell = row.getCell(j);
                    String value = cell != null ? getCellValueAsString(cell) : "";
                    employee.put(headers.get(j), value);
                }

                // 跳过空行
                if (employee.values().stream().allMatch(String::isEmpty)) {
                    continue;
                }

                employees.add(employee);
            }
        }

        log.info("读取员工花名册完成，共 {} 条记录", employees.size());
        return employees;
    }

    /**
     * 获取单元格值（字符串）
     */
    private String getCellValueAsString(org.apache.poi.ss.usermodel.Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (org.apache.poi.ss.usermodel.DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    // 避免科学计数法
                    double value = cell.getNumericCellValue();
                    if (value == (long) value) {
                        return String.valueOf((long) value);
                    } else {
                        return String.valueOf(value);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    return getCellValueAsString(cell.getCachedFormulaResultType() == org.apache.poi.ss.usermodel.CellType.NUMERIC
                            ? cell.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator().evaluateInCell(cell)
                            : cell);
                } catch (Exception e) {
                    return "";
                }
            default:
                return "";
        }
    }

    /**
     * 获取身份证后6位
     */
    private String getIdCardLast6(String idCard) {
        if (idCard == null || idCard.length() < 6) {
            return "000000";
        }
        return idCard.substring(idCard.length() - 6);
    }

    /**
     * 创建邮件会话
     */
    private javax.mail.Session createMailSession(MailConfigDTO config) {
        java.util.Properties props = new java.util.Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.starttls.required", "true");
        props.put("mail.smtp.ssl.enable", String.valueOf(config.getSslEnabled() != null && config.getSslEnabled()));
        props.put("mail.smtp.connectiontimeout", "10000");
        props.put("mail.smtp.timeout", "10000");
        props.put("mail.smtp.writetimeout", "10000");

        return javax.mail.Session.getInstance(props, new javax.mail.Authenticator() {
            @Override
            protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
                return new javax.mail.PasswordAuthentication(config.getUsername(), config.getPassword());
            }
        });
    }

    /**
     * DO 转 DTO
     */
    private MailConfigDTO convertToDTO(MailConfigDO configDO) {
        MailConfigDTO dto = new MailConfigDTO();
        dto.setId(configDO.getId());
        dto.setServer(configDO.getServer());
        dto.setPort(configDO.getPort());
        dto.setUsername(configDO.getUsername());
        dto.setPassword(configDO.getPassword());
        dto.setFromAddress(configDO.getFromAddress());
        dto.setSslEnabled(configDO.getSslEnabled());
        dto.setIsDefault(configDO.getIsDefault());
        dto.setTenantId(configDO.getTenantId());
        return dto;
    }

    /**
     * DTO 转 DO
     */
    private MailConfigDO convertToDO(MailConfigDTO dto) {
        return MailConfigDO.builder()
                .id(dto.getId())
                .server(dto.getServer())
                .port(dto.getPort())
                .username(dto.getUsername())
                .password(dto.getPassword())
                .fromAddress(dto.getFromAddress())
                .sslEnabled(dto.getSslEnabled())
                .isDefault(dto.getIsDefault())
                .tenantId(dto.getTenantId())
                .build();
    }
}