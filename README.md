README.md 文件内容如下：

# RuoYi-Vue-Pro

[![Build Status](https://travis-ci.org/yunaiV/ruoyi-vue-pro.svg?branch=master)](https://travis-ci.org/yunaiV/ruoyi-vue-pro)
[![Gitee stars](https://img.shields.io/gitee/star/yunaiV_ruoyi-vue-pro)](https://gitee.com/yunaiV/ruoyi-vue-pro)
[![GitHub stars](https://img.shields.io/github/stars/YunaiV/ruoyi-vue-pro)](https://github.com/YunaiV/ruoyi-vue-pro)
[![Gitee forks](https://img.shields.io/gitee/fork/yunaiV_ruoyi-vue-pro)](https://gitee.com/yunaiV/ruoyi-vue-pro)
[![License](https://img.shields.io/github/license/YunaiV/ruoyi-vue-pro)](https://github.com/YunaiV/ruoyi-vue-pro/blob/master/LICENSE)

> 该项目是 [RuoYi-Vue](https://gitee.com/yunaiV/ruoyi-vue-pro) 的优化版本，重构优化后端代码，美化前端界面。

## 项目说明

- **后端**：基于 Spring Boot 2.7.18 框架，提供强大的快速开发能力。
- **前端**：采用 Vue3 和 element-plus，同时支持 vben(ant-design-vue) 和 Vue2 的版本。
- **移动端**：使用 uni-app 方案，实现多终端适配，支持 APP、小程序、H5。
- **架构**：采用 Spring Boot 多模块架构，支持多种数据库（MySQL、Oracle、PostgreSQL、SQL Server、MariaDB、国产达梦 DM、TiDB 等）。
- **权限认证**：使用 Spring Security & Token & Redis，支持多终端、多用户认证，支持 SSO 单点登录。
- **多租户**：支持 SaaS 架构，提供透明化的多租户底层封装。
- **工作流**：基于 Flowable，支持动态表单、在线设计流程、会签 / 或签等复杂流程。
- **代码生成器**：一键生成前后端代码、SQL 脚本、接口文档，支持单表、树表、主子表。
- **实时通信**：基于 Spring WebSocket 实现，内置 Token 身份校验，支持 WebSocket 集群。

## 功能模块

- **系统功能**：用户管理、角色管理、菜单管理、部门管理、岗位管理、租户管理、字典管理、敏感词管理、操作日志、登录日志、错误码管理、通知公告等。
- **工作流**：支持 BPMN 标准和仿钉钉/飞书设计器，满足中国特色流程操作。
- **支付系统**：支持支付宝、微信等多个支付渠道，提供支付订单、退款订单、回调通知等功能。
- **基础设施**：代码生成、系统接口、数据库文档、表单构建、配置管理、定时任务、文件服务、WebSocket、API 日志、消息队列、Java 监控、链路追踪、日志中心、服务保障等。
- **数据报表**：支持报表设计器、大屏设计器，提供丰富的图表组件。
- **微信公众号**：支持账号管理、粉丝管理、消息管理、自动回复、标签管理、菜单管理、素材管理等。
- **商城系统**：提供完整的商城功能，支持移动端和后台管理。
- **会员中心**：支持会员管理、标签、等级、分组、积分签到等。
- **ERP 系统**：提供企业资源计划管理功能。
- **CRM 系统**：支持客户关系管理。
- **AI 大模型**：集成 AI 聊天、绘画、知识库等功能。

## 技术栈

### 后端技术栈

- **Spring Boot**：2.7.18
- **数据库**：MySQL、Oracle、PostgreSQL、SQL Server、MariaDB、国产达梦 DM、TiDB 等
- **MyBatis Plus**：3.5.7
- **Redis**：5.0 / 6.0 / 7.0
- **Redisson**：3.32.0
- **Spring Security**：5.7.11
- **Hibernate Validator**：6.2.5
- **Flowable**：6.8.0
- **Quartz**：2.3.2
- **Springdoc**：1.7.0
- **SkyWalking**：8.12.0
- **Spring Boot Admin**：2.7.10
- **Lombok**：1.18.34
- **MapStruct**：1.6.3
- **Jackson**：2.13.5
- **JUnit**：5.8.2
- **Mockito**：4.8.0

### 前端技术栈

- **Vue3 + element-plus**
- **Vue3 + vben(ant-design-vue)**
- **Vue2 + element-ui**
- **uni-app**：用于移动端管理后台

## 演示地址

- **Vue3 + element-plus**：[http://dashboard-vue3.yudao.iocoder.cn](http://dashboard-vue3.yudao.iocoder.cn)
- **Vue3 + vben(ant-design-vue)**：[http://dashboard-vben.yudao.iocoder.cn](http://dashboard-vben.yudao.iocoder.cn)
- **Vue2 + element-ui**：[http://dashboard.yudao.iocoder.cn](http://dashboard.yudao.iocoder.cn)

## 开源协议

本项目采用 MIT License 开源协议，个人与企业可 100% 免费使用。

## 项目关系

### 后端项目

| 项目 | Star | 简介 |
|------|------|------|
| [ruoyi-vue-pro](https://gitee.com/zhijiantianya/ruoyi-vue-pro) | [![Gitee star](https://gitee.com/zhijiantianya/ruoyi-vue-pro/badge/star.svg?theme=white)](https://gitee.com/zhijiantianya/ruoyi-vue-pro) [![GitHub stars](https://img.shields.io/github/stars/YunaiV/ruoyi-vue-pro.svg?style=social&label=Stars)](https://github.com/YunaiV/ruoyi-vue-pro) | 基于 Spring Boot 多模块架构 |
| [yudao-cloud](https://gitee.com/zhijiantianya/yudao-cloud) | [![Gitee star](https://gitee.com/zhijiantianya/yudao-cloud/badge/star.svg?theme=white)](https://gitee.com/zhijiantianya/yudao-cloud) [![GitHub stars](https://img.shields.io/github/stars/YunaiV/yudao-cloud.svg?style=social&label=Stars)](https://github.com/YunaiV/yudao-cloud) | 基于 Spring Cloud 微服务架构 |
| [Spring-Boot-Labs](https://gitee.com/yudaocode/SpringBoot-Labs) | [![Gitee star](https://gitee.com/yudaocode/SpringBoot-Labs/badge/star.svg?theme=white)](https://gitee.com/yudaocode/SpringBoot-Labs) [![GitHub stars](https://img.shields.io/github/stars/yudaocode/SpringBoot-Labs.svg?style=social&label=Stars)](https://github.com/yudaocode/SpringBoot-Labs) | 系统学习 Spring Boot & Cloud 专栏 |

### 前端项目

| 项目 | Star | 简介 |
|------|------|------|
| [yudao-ui-admin-vue3](https://gitee.com/yudaocode/yudao-ui-admin-vue3) | [![Gitee star](https://gitee.com/yudaocode/yudao-ui-admin-vue3/badge/star.svg?theme=white)](https://gitee.com/yudaocode/yudao-ui-admin-vue3) [![GitHub stars](https://img.shields.io/github/stars/yudaocode/yudao-ui-admin-vue3.svg?style=social&label=Stars)](https://github.com/yudaocode/yudao-ui-admin-vue3) | 基于 Vue3 + element-plus 实现的管理后台 |
| [yudao-ui-admin-vben](https://gitee.com/yudaocode/yudao-ui-admin-vben) | [![Gitee star](https://gitee.com/yudaocode/yudao-ui-admin-vben/badge/star.svg?theme=white)](https://gitee.com/yudaocode/yudao-ui-admin-vben) [![GitHub stars](https://img.shields.io/github/stars/yudaocode/yudao-ui-admin-vben.svg?style=social&label=Stars)](https://github.com/yudaocode/yudao-ui-admin-vben) | 基于 Vue3 + vben(ant-design-vue) 实现的管理后台 |
| [yudao-mall-uniapp](https://gitee.com/yudaocode/yudao-mall-uniapp) | [![Gitee star](https://gitee.com/yudaocode/yudao-mall-uniapp/badge/star.svg?theme=white)](https://gitee.com/yudaocode/yudao-mall-uniapp) [![GitHub stars](https://img.shields.io/github/stars/yudaocode/yudao-mall-uniapp.svg?style=social&label=Stars)](https://github.com/yudaocode/yudao-mall-uniapp) | 基于 uni-app 实现的商城小程序 |
| [yudao-ui-admin-vue2](https://gitee.com/yudaocode/yudao-ui-admin-vue2) | [![Gitee star](https://gitee.com/yudaocode/yudao-ui-admin-vue2/badge/star.svg?theme=white)](https://gitee.com/yudaocode/yudao-ui-admin-vue2) [![GitHub stars](https://img.shields.io/github/stars/yudaocode/yudao-ui-admin-vue2.svg?style=social&label=Stars)](https://github.com/yudaocode/yudao-ui-admin-vue2) | 基于 Vue2 + element-ui 实现的管理后台 |
| [yudao-ui-admin-uniapp](https://gitee.com/yudaocode/yudao-ui-admin-uniapp) | [![Gitee star](https://gitee.com/yudaocode/yudao-ui-admin-uniapp/badge/star.svg?theme=white)](https://gitee.com/yudaocode/yudao-ui-admin-uniapp) [![GitHub stars](https://img.shields.io/github/stars/yudaocode/yudao-ui-admin-uniapp.svg?style=social&label=Stars)](https://github.com/yudaocode/yudao-ui-admin-uniapp) | 基于 Vue2 + element-ui 实现的管理后台 |
| [yudao-ui-go-view](https://gitee.com/yudaocode/yudao-ui-go-view) | [![Gitee star](https://gitee.com/yudaocode/yudao-ui-go-view/badge/star.svg?theme=white)](https://gitee.com/yudaocode/yudao-ui-go-view) [![GitHub stars](https://img.shields.io/github/stars/yudaocode/yudao-ui-go-view.svg?style=social&label=Stars)](https://github.com/yudaocode/yudao-ui-go-view) | 基于 Vue3 + naive-ui 实现的大屏报表 |

## 演示图

### 系统功能

| 模块 | 图片 |
|------|------|
| 登录 & 首页 | ![登录](/.image/登录.jpg) ![首页](/.image/首页.jpg) ![个人中心](/.image/个人中心.jpg) |
| 用户 & 应用 | ![用户管理](/.image/用户管理.jpg) ![令牌管理](/.image/令牌管理.jpg) ![应用管理](/.image/应用管理.jpg) |
| 租户 & 套餐 | ![租户管理](/.image/租户管理.jpg) ![租户套餐](/.image/租户套餐.png) |
| 部门 & 岗位 | ![部门管理](/.image/部门管理.jpg) ![岗位管理](/.image/岗位管理.jpg) |
| 菜单 & 角色 | ![菜单管理](/.image/菜单管理.jpg) ![角色管理](/.image/角色管理.jpg) |
| 审计日志 | ![操作日志](/.image/操作日志.jpg) ![登录日志](/.image/登录日志.jpg) |
| 短信 | ![短信渠道](/.image/短信渠道.jpg) ![短信模板](/.image/短信模板.jpg) ![短信日志](/.image/短信日志.jpg) |
| 字典 & 敏感词 | ![字典类型](/.image/字典类型.jpg) ![字典数据](/.image/字典数据.jpg) ![敏感词](/.image/敏感词.jpg) |
| 错误码 & 通知 | ![错误码管理](/.image/错误码管理.jpg) ![通知公告](/.image/通知公告.jpg) |

### 工作流

| 模块 | 图片 |
|------|------|
| 流程模型 | ![流程模型-列表](/.image/流程模型-列表.jpg) ![流程模型-设计](/.image/流程模型-设计.jpg) ![流程模型-定义](/.image/流程模型-定义.jpg) |
| 表单 & 分组 | ![流程表单](/.image/流程表单.jpg) ![用户分组](/.image/用户分组.jpg) |
| 我的流程 | ![我的流程-列表](/.image/我的流程-列表.jpg) ![我的流程-发起](/.image/我的流程-发起.jpg) ![我的流程-详情](/.image/我的流程-详情.jpg) |
| 待办 & 已办 | ![任务列表-审批](/.image/任务列表-审批.jpg) ![任务列表-待办](/.image/任务列表-待办.jpg) ![任务列表-已办](/.image/任务列表-已办.jpg) |
| OA 请假 | ![OA请假-列表](/.image/OA请假-列表.jpg) ![OA请假-发起](/.image/OA请假-发起.jpg) ![OA请假-详情](/.image/OA请假-详情.jpg) |

### 基础设施

| 模块 | 图片 |
|------|------|
| 代码生成 | ![代码生成](/.image/代码生成.jpg) ![生成效果](/.image/生成效果.jpg) |
| 文档 | ![系统接口](/.image/系统接口.jpg) ![数据库文档](/.image/数据库文档.jpg) |
| 文件 & 配置 | ![文件配置](/.image/文件配置.jpg) ![文件管理](/.image/文件管理2.jpg) ![配置管理](/.image/配置管理.jpg) |
| 定时任务 | ![定时任务](/.image/定时任务.jpg) ![任务日志](/.image/任务日志.jpg) |
| API 日志 | ![访问日志](/.image/访问日志.jpg) ![错误日志](/.image/错误日志.jpg) |
| MySQL & Redis | ![MySQL](/.image/MySQL.jpg) ![Redis](/.image/Redis.jpg) |
| 监控平台 | ![Java监控](/.image/Java监控.jpg) ![链路追踪](/.image/链路追踪.jpg) ![日志中心](/.image/日志中心.jpg) |

### 支付系统

| 模块 | 图片 |
|------|------|
| 商家 & 应用 | ![商户信息](/.image/商户信息.jpg) ![应用信息-列表](/.image/应用信息-列表.jpg) ![应用信息-编辑](/.image/应用信息-编辑.jpg) |
| 支付 & 退款 | ![支付订单](/.image/支付订单.jpg) ![退款订单](/.image/退款订单.jpg) |

### 数据报表

| 模块 | 图片 |
|------|------|
| 报表设计器 | ![数据报表](/.image/报表设计器-数据报表.jpg) ![图形报表](/.image/报表设计器-图形报表.jpg) ![打印设计](/.image/报表设计器-打印设计.jpg) |
| 大屏设计器 | ![大屏列表](/.image/大屏设计器-列表.jpg) ![大屏预览](/.image/大屏设计器-预览.jpg) ![大屏编辑](/.image/大屏设计器-编辑.jpg) |

### 移动端（管理后台）

| 图片 |
|------|
| ![](/.image/admin-uniapp/01.png) |
| ![](/.image/admin-uniapp/02.png) |
| ![](/.image/admin-uniapp/03.png) |
| ![](/.image/admin-uniapp/04.png) |
| ![](/.image/admin-uniapp/05.png) |
| ![](/.image/admin-uniapp/06.png) |
| ![](/.image/admin-uniapp/07.png) |
| ![](/.image/admin-uniapp/08.png) |
| ![](/.image/admin-uniapp/09.png) |

## 联系我们

- **微信**：Aix9975

## 版权与协议

- **MIT License**：详情请查看 [LICENSE](https://gitee.com/zhijiantianya/ruoyi-vue-pro/blob/master/LICENSE)

## 贡献者

感谢所有贡献者，您的支持是我们前进的动力！

## 项目文档

- **启动文档**：[快速开始](https://doc.iocoder.cn/quick-start/)
- **视频教程**：[视频教程](https://doc.iocoder.cn/video/)

## 项目演示

- **商城系统演示**：[商城预览](https://doc.iocoder.cn/mall-preview/)
- **ERP 系统演示**：[ERP 预览](https://doc.iocoder.cn/erp-preview/)
- **CRM 系统演示**：[CRM 预览](https://doc.iocoder.cn/crm-preview/)
- **AI 大模型演示**：[AI 预览](https://doc.iocoder.cn/ai-preview/)

## 项目外包

我们提供全流程外包服务，包括项目经理、架构师、前端工程师、后端工程师、测试工程师、运维工程师。

## 感谢

感谢 Gitee 提供代码托管平台，感谢所有支持本项目的朋友！

## 严肃声明

**现在、未来都不会有商业版本，所有代码全部开源！**

**“我喜欢写代码，乐此不疲”**

**“我喜欢做开源，以此为乐”**

如果这个项目让你有所收获，记得 Star 关注哦，这对我是非常不错的鼓励与支持！