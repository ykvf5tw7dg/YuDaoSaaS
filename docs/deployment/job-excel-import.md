# 岗位 Excel 批量导入 - 投产手册

## 改动范围

| 层级 | 文件 | 改动类型 |
|------|------|---------|
| 后端 DTO | `ImportJobResult.java` | 新增 |
| 后端 Controller | `JobRequirementController.java` | 新增接口 |
| 后端 Service | `JobRequirementServiceImpl.java` | 新增方法（~380行） |
| 前端 API | `src/api/recruit/job_requirement/index.ts` | 新增函数 |
| 前端组件 | `JobImportForm.vue` | 新增 |
| 前端页面 | `src/views/recruit/jd/index.vue` | 修改导入按钮 |

## 功能说明

岗位管理列表页「导入」按钮替换为 Excel 批量导入功能：
- 用户选择雇主（公司）、上传 .xlsx/.xls 文件
- 后端并发解析 Excel 行，按列名自动映射字段，批量创建岗位
- 无 LLM 调用，纯字段映射

## 部署步骤

### 1. 后端部署

无新增依赖（Apache POI 已存在）。直接编译部署：

```bash
cd backend
mvn clean package -pl jyc-module-recruit/jyc-module-recruit-biz -am -DskipTests
```

### 2. 前端部署

```bash
cd frontend
pnpm build:prod
```

### 3. 验证清单

- [ ] 岗位管理页「导入」按钮点击弹出导入对话框
- [ ] 公司搜索框可远程搜索并选择雇主
- [ ] 选择 .xlsx 文件后可点击确定
- [ ] 进度条显示导入进度
- [ ] 导入完成后岗位列表刷新，新岗位出现
- [ ] 岗位各字段正确填充（名称、地点、薪酬、JD、人数、优先级）
- [ ] JD 末尾附有备注信息（部门、Q1-Q4）

## Excel 格式要求

| 列名 | 必填 | 映射字段 | 说明 |
|------|------|---------|------|
| 岗位名称 | ✅ | positionName | |
| 工作地点 | | workLocation | |
| 薪酬范围 | | salaryRange + salaryMin/Max | 如 "15-25K" |
| 工作描述 JD | | jobDescription | 直接拷贝原文 |
| 人数 | | headcount | |
| 优先级 | | priority | |
| 部门 | | jobDescription 末尾 | 备注拼接 |
| Q1招聘计划 | | jobDescription 末尾 | 备注拼接 |
| Q2招聘计划 | | jobDescription 末尾 | 备注拼接 |
| Q3招聘计划 | | jobDescription 末尾 | 备注拼接 |
| Q4招聘计划 | | jobDescription 末尾 | 备注拼接 |

> 列顺序不限，表头名称必须完全匹配。

## 回滚方案

回滚到上一个 commit：

```bash
git checkout feature/bulk-resume-import
git reset --hard HEAD~2  # 回退后端+前端两个 commit
# 重新部署前后端
```

## 性能参数

- 线程池：5 线程
- 总超时：120 秒
- 单行失败不阻塞同文件其他行
