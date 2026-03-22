# PDF字段取值问题诊断报告

## 问题描述
在PDF生成时，"部门"、"职位"、"入职日期"三个字段没有取到值。

## 问题根源分析

### 数据流程
1. `SalarySlipServiceImpl.java` 调用 `readEmployeeFileFromBytes()` 读取员工花名册Excel
2. 调用 `ExcelUtils.mergeDataWithTableInfo()` 合并员工数据和工资数据
3. 在 `mergeDataWithTableInfo()` 中，通过 `findValue()` 方法从员工数据中查找字段

### 关键代码位置
[`ExcelUtils.java:297-299`](backend/jyc-module-labor/jyc-module-labor-biz/src/main/java/com/jyc/module/labor/util/ExcelUtils.java:297)
```java
dto.setDepartment(findValue(employee, "部门", "department"));
dto.setPosition(findValue(employee, "职位", "岗位", "position"));
dto.setEntryDate(findValue(employee, "入职日期", "入职时间", "entryDate"));
```

### `findValue()` 方法实现
[`ExcelUtils.java:533-542`](backend/jyc-module-labor/jyc-module-labor-biz/src/main/java/com/jyc/module/labor/util/ExcelUtils.java:533)
```java
private static String findValue(Map<String, String> data, String... possibleKeys) {
    for (String key : possibleKeys) {
        for (Map.Entry<String, String> entry : data.entrySet()) {
            if (entry.getKey().contains(key) || entry.getKey().equalsIgnoreCase(key)) {
                return entry.getValue();
            }
        }
    }
    return "";
}
```

## 可能的原因

1. **Excel列名不匹配**：员工花名册Excel中的列名与代码中指定的键名不完全匹配
   - 例如：Excel中是"所属部门"而不是"部门"
   - 例如：Excel中是"职务"而不是"职位"
   - 例如：Excel中是"入职日期"而不是"入职日期"（可能有空格或其他字符）

2. **Excel列名包含特殊字符**：如空格、全角字符等

3. **数据为空**：员工花名册中这些列确实没有数据

## 解决方案

### 方案1：扩展键名匹配范围（推荐）
在 `findValue()` 调用时添加更多可能的列名变体：

```java
// 部门
dto.setDepartment(findValue(employee, "部门", "department", "所属部门", "部門", "dept", "组织"));

// 职位
dto.setPosition(findValue(employee, "职位", "岗位", "position", "职务", "職位", "job", "职务名称"));

// 入职日期
dto.setEntryDate(findValue(employee, "入职日期", "入职时间", "entryDate", "入职", "到职日期", "入职日期"));
```

### 方案2：增强 `findValue()` 方法
添加模糊匹配逻辑，处理空格和特殊字符：

```java
private static String findValue(Map<String, String> data, String... possibleKeys) {
    for (String key : possibleKeys) {
        String normalizedKey = key.replaceAll("\\s+", "").toLowerCase();
        for (Map.Entry<String, String> entry : data.entrySet()) {
            String entryKey = entry.getKey().replaceAll("\\s+", "").toLowerCase();
            if (entryKey.contains(normalizedKey) || entryKey.equalsIgnoreCase(normalizedKey)) {
                return entry.getValue();
            }
        }
    }
    return "";
}
```

### 方案3：添加日志调试
在 `mergeDataWithTableInfo()` 方法中添加日志，输出员工数据的所有键名，便于排查：

```java
if (employee != null) {
    log.debug("员工 {} 的数据键名: {}", salaryId, employee.keySet());
    // ... 后续代码
}
```

## 建议的修复步骤

1. 首先添加日志，确认员工花名册中的实际列名
2. 根据实际列名扩展 `findValue()` 的键名参数
3. 同时增强 `findValue()` 方法，处理空格等特殊字符

## 需要用户确认

请用户提供员工花名册Excel的表头列名，以便确认：
1. "部门"字段的实际列名是什么？
2. "职位"字段的实际列名是什么？
3. "入职日期"字段的实际列名是什么？