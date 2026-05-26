# 批量简历导入功能 - 部署文档

## 一、功能概述

实现简历批量导入功能：用户可一次选择多个简历文件（PDF/DOC/DOCX），系统并发解析（线程池大小=5），单文件失败不影响其他文件，解析结果依次填充表单供用户确认保存。

## 二、涉及文件清单

### 新增文件
| 文件路径 | 说明 |
|----------|------|
| `backend/jyc-module-recruit/jyc-module-recruit-biz/src/main/java/com/jyc/module/recruit/controller/admin/dto/response/ParseBatchResult.java` | 批量解析结果 DTO |

### 修改文件
| 文件路径 | 修改内容 |
|----------|----------|
| `backend/.../service/ResumeService.java` | 新增 `parseResumeFiles` 接口方法 |
| `backend/.../service/impl/ResumeServiceImpl.java` | 实现并发批量解析逻辑 |
| `backend/.../controller/admin/ResumeController.java` | 新增 `/parse-batch` 端点 |
| `frontend/src/api/recruit/resume.ts` | 新增 `parseResumeFilesBatch` API |
| `frontend/src/views/recruit/resume/ResumeImportForm.vue` | 支持多文件上传 |
| `frontend/src/views/recruit/resume/index.vue` | 处理批量解析结果，依次填充表单 |

## 三、后端部署步骤

### 3.1 调整文件上传大小限制（重要）

**文件**: `backend/yudao-server/src/main/resources/application.yaml`

当前配置：
```yaml
spring:
  servlet:
    multipart:
      max-file-size: 16MB    # 单个文件大小
      max-request-size: 32MB # 总请求大小
```

**建议调整为**（支持 5 个 10MB 文件同时上传）：
```yaml
spring:
  servlet:
    multipart:
      max-file-size: 16MB    # 单个文件大小（保持不变）
      max-request-size: 100MB # 总请求大小（增大以支持批量上传）
```

### 3.2 Nginx 反向代理配置（如有）

如果使用了 Nginx 反向代理，需要调整 `client_max_body_size`：

```nginx
client_max_body_size 100m;
```

### 3.3 编译与部署

```bash
# 编译
cd backend
mvn clean package -pl yudao-server -am -DskipTests

# 部署（替换 jar 包后重启服务）
```

### 3.4 权限配置

新接口使用的权限标识：`recruit:resume:parse`

与现有单文件解析接口 `/parse-resume-file` 使用相同权限，无需额外配置。

## 四、前端部署步骤

### 4.1 编译

```bash
cd frontend
pnpm install
pnpm build:prod
```

### 4.2 nginx 配置

```bash
# 复制 dist 目录到服务器
cp -r dist/* /path/to/nginx/html/
```

## 五、API 接口说明

### POST /admin-api/recruit/resume/parse-batch

**请求**：multipart/form-data，字段名 `files`（可多个）

**响应**：
```json
{
  "code": 0,
  "data": [
    {
      "fileName": "张三简历.pdf",
      "success": true,
      "data": { "name": "张三", "phone": "138xxxx", ... },
      "error": null,
      "size": 102400
    },
    {
      "fileName": "李四简历.docx",
      "success": false,
      "data": null,
      "error": "不支持的简历文件格式: docx",
      "size": 51200
    }
  ]
}
```

## 六、功能说明

### 6.1 并发策略
- 线程池大小：5 个固定线程
- 总超时时间：120 秒
- 单个文件解析失败不阻塞其他文件
- 解析流程：提取文本 → LLM 解析 → 验证修复

### 6.2 前端交互流程
1. 用户点击"导入"按钮，打开导入对话框
2. 用户选择多个文件（支持多选）
3. 点击"确定"，显示全屏加载提示
4. 后端并发解析，返回结果列表
5. 成功的文件：依次打开简历编辑表单，用户逐个确认保存
6. 失败的文件：显示错误提示（文件名 + 原因）
7. 用户可跳过某个文件（关闭对话框自动跳到下一个）

### 6.3 进度提示
- 导入对话框显示：`正在解析 N 份简历（X/N）...`
- 解析完成后提示：`N 份简历全部解析成功` 或 `X 份成功，Y 份失败`

## 七、注意事项

1. **JDK 版本**：确认使用 JDK 8，`CompletableFuture` 和 `ThreadPoolExecutor` 均为 JDK 8 标准库。
2. **内存占用**：批量解析时会同时处理多个文件，LLM 调用耗时长，建议服务器内存 ≥ 4GB。
3. **LLM 服务**：解析依赖 `LLMService.parseResume()`，请确保 LLM 服务可用且能承受并发请求。
4. **兼容性**：保留原有单文件解析逻辑 `parseResumeFile` 和 `parse-resume-file` 端点，不影响现有功能。
5. **TypeScript 类型检查**：部署前执行 `pnpm ts:check` 确保无类型错误。

## 八、回滚方案

如需回滚，恢复以下文件的修改前版本即可：
- `ResumeService.java`
- `ResumeServiceImpl.java`
- `ResumeController.java`
- `ResumeImportForm.vue`
- `index.vue`
- `resume.ts`

删除新增文件：
- `ParseBatchResult.java`

单文件解析功能不受影响。
