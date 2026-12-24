# 云链智采 · 供应商协同采购系统（CloudChain SRM）

[![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen?logo=springboot)](https://spring.io/projects/spring-boot)
[![Vue](https://img.shields.io/badge/Vue-3-green?logo=vuedotjs)](https://vuejs.org/)
[![Element Plus](https://img.shields.io/badge/Element%20Plus-UI-blue)](https://element-plus.org/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?logo=mysql)](https://www.mysql.com/)
[![Tables](https://img.shields.io/badge/DB%20Tables-200-purple)](supplier_procurement-server/db/init_tables.sql)
[![Pages](https://img.shields.io/badge/UI%20Pages-185-0FB5A4)](#功能全景)

> **开源可运行的 SRM 供应商关系管理系统（Supplier Relationship Management）**：基于 Java 21 + Spring Boot 3 + MyBatis-Plus + Vue 3 + Element Plus 的前后端分离全栈项目，覆盖 **14 个业务域、200 张 MySQL 表、185 个功能页面**，贯通「供应商准入 → 绩效评估 → 需求计划 → 询价比价 → 招标 → 订单协同 → 收货质检 → 合同管理 → 财务结算 → 合规风控 → 采购分析」完整采购闭环，内置真实业务演示数据与多角色权限体系，适合学习企业级管理系统架构、SRM/ERP 业务建模与代码生成器落地实践。

---

## 界面预览

| 登录页 | 工作台（实时 KPI / 业务闭环 / 14 域导航） |
|---|---|
| ![登录页](docs/screenshots/login.png) | ![工作台](docs/screenshots/dashboard.png) |

| 供应商档案 | 采购订单 |
|---|---|
| ![供应商档案](docs/screenshots/supplier.jpg) | ![采购订单](docs/screenshots/purchase-order.jpg) |

| 采购合同 | 应付账款台账 |
|---|---|
| ![采购合同](docs/screenshots/contract.jpg) | ![应付账款台账](docs/screenshots/account-payable.jpg) |

---

## 项目亮点

- **业务规模真实可跑**：185 张 `srm_` 业务表 + 15 张通用表，共 200 张表、3615 个业务字段，185 个后端 Controller 与 185 个 Vue 页面一一对应，不是玩具 Demo。
- **全链路采购协同**：从供应商注册准入、资质审核、绩效评分，到需求申请、询价比价、招标定标、订单下发、发货收货、来料质检、质量整改、合同签订、发票验真与付款对账，业务单据环环相扣。
- **可视化与交互完整**：深海蓝 × 协作青统一品牌皮肤，166 组业务枚举中文显示、36 组跨表外键名称联动与远程搜索下拉，185 页逐页验收（空表 0 / 异常响应 0 / toast 0）。
- **企业级登录与安全**：BCrypt 口令加密、算术验证码、失败锁定、60 秒登录限流、单用户互踢（4011 自动跳登录）、会话滑动续期、菜单 / 接口级 RBAC 权限与 200 表操作审计。
- **工程化与质量护栏**：统一响应体、全局异常、MyBatis-Plus 分页、雪花 ID 转字符串防精度丢失、SPEC 逐列对账（3792 项、缺失 0 / 多余 0）、前端构建与后端打包均通过。
- **真实演示数据**：`db/demo_data.sql` 提供 200 张表联动业务数据（供应商、物料、询价、报价、订单、收货、质检、合同、发票、付款等），外键取自父表、金额税额按公式勾稽、状态覆盖完整流程，打开即能演示。

## 功能全景（14 个业务域）

| # | 业务域 | 表数 | 核心能力 |
|---|---|---:|---|
| 1 | 采购基础数据 | 14 | 物料/分类/规格/价格历史、采购组织、采购员、仓库、贸易条款、付款条件 |
| 2 | 供应商准入 | 16 | 供应商档案、分类、资质、考察、审核、银行账户、供货品类、产能与风险 |
| 3 | 供应商绩效评估 | 12 | 评估模板/指标/计划/任务/打分、等级规则、排名与奖惩改进 |
| 4 | 采购需求计划 | 14 | 需求计划、领用申请、寻源计划、库存预警、预算、预测与紧急采购 |
| 5 | 询价与比价 | 15 | 询价单、供应商报价、比价表、议价、定标、价格历史与成本拆解 |
| 6 | 招标管理 | 13 | 招标公告/文件、投标、评审、中标、保证金、答疑与专家抽取 |
| 7 | 采购订单协同 | 16 | 订单/明细、变更、交货排程、发货通知、物流跟踪、审批与接收确认 |
| 8 | 到货收货与质检 | 13 | 到货通知、收货单、质检单/质检项、不合格处理、退货、隔离与检具 |
| 9 | 供应商质量协同 | 12 | 质量问题、纠正措施、质量审核、索赔、质量会议、追溯与培训 |
| 10 | 采购合同管理 | 14 | 合同/明细、付款计划、变更、履约、框架协议、模板与归档提醒 |
| 11 | 财务结算对账 | 14 | 发票、付款、结算单、应付账款台账、扣款、预付款、对账差异与供应商余额 |
| 12 | 供应商门户协同 | 12 | 门户账号、协同消息、交期承诺、满意度问卷、公告与待办提醒 |
| 13 | 采购合规与风险 | 10 | 合规制度/检查/问题、风险登记/预警/事件、利益冲突、回避与投诉举报 |
| 14 | 采购分析与报表 | 10 | KPI 快照、支出/价格/节约/交付/质量/交期/库存分析与报表配置 |

## 技术栈

| 层次 | 技术选型 |
|---|---|
| 后端 | Java 21、Spring Boot 3.2.5、MyBatis-Plus、Springdoc OpenAPI、Maven |
| 前端 | Vue 3、Element Plus、Vite、Vue Router、Axios |
| 数据库 | MySQL 8.0（200 张表 DDL / 字典 / 菜单 / 用户 / 演示数据脚本齐全） |
| 安全 | BCrypt、算术验证码、会话续期、登录限流与互踢、RBAC 菜单与接口鉴权、操作审计 |
| 工程化 | 统一响应体、全局异常、分页插件、Long ID 序列化、元数据驱动 SPEC 对账、185 页自动化验收 |

## 业务闭环

```text
供应商准入/资质 ──► 绩效评估分级 ──► 需求计划/预算 ──► 询价比价 / 招标定标
       ▲                                                        │
       │                                                        ▼
  质量协同/整改 ◄── 到货收货/质检 ◄── 订单下发/发货物流 ◄── 合同签订
       │                                                        │
       └──────────── 供应商评级反馈 ◄── 发票/付款/对账结算 ◄──────┘
```

## 快速开始

### 1. 初始化数据库

新建数据库 `supplier_procurement`，依次执行 `supplier_procurement-server/db/` 下脚本：

```bash
init_tables.sql        # 200 张表 DDL
init_sys_user.sql      # 管理员与角色
init_menu.sql          # 14 业务域菜单与权限
init_sys_flow.sql      # 流程定义
dict.sql               # 数据字典
init_seed.sql          # 基础种子数据
demo_data.sql          # 可选：200 表真实业务演示数据（与界面截图一致）
```

数据库连接可在 `application-local.yml` 配置（不入库），或通过 `DB_URL` / `DB_USERNAME` / `DB_PASSWORD` 环境变量覆盖。

### 2. 启动后端

```bash
cd supplier_procurement-server
cp src/main/resources/application-local.yml.example src/main/resources/application-local.yml
# 按本机 MySQL 修改 application-local.yml，或用 DB_URL / DB_USERNAME / DB_PASSWORD 环境变量覆盖
mvn -DskipTests package
java -jar target/supplier_procurement-server.jar
```

后端默认端口 `8140`，接口文档：`http://127.0.0.1:8140/swagger-ui.html`

### 3. 启动前端

```bash
cd supplier_procurement-web
npm install
npm run dev
```

前端默认端口 `9040`，`/dev-api` 已代理到 `http://127.0.0.1:8140`。

**演示账号**：`admin` / `admin123`（登录后可在右上角修改密码）

## 目录结构

```text
.
├── supplier_procurement-server/       # Spring Boot 3 后端
│   ├── db/                            # 200 张表 DDL、初始化与演示数据 SQL
│   └── src/main/java/com/supplier_procurement/
│       ├── common/                    # 统一响应、鉴权过滤器、异常、分页、审计
│       ├── entity/ mapper/ service/   # 200 张表对应的持久层与业务层
│       └── controller/                # 185 个业务 Controller
├── supplier_procurement-web/          # Vue 3 + Element Plus 前端
│   ├── public/logo.svg                # 云链智采品牌徽标
│   └── src/
│       ├── assets/theme.css           # 深海蓝 × 协作青主题
│       ├── router/gen-routes.js       # 14 业务域分组路由
│       └── views/                     # 185 个功能页面 + 登录 + 工作台
└── docs/screenshots/                  # 系统界面截图
```

## 相关开源项目

- [Majiang CodeGen](https://github.com/hustxia/majiang-codegen) — 本系统所用的代码生成器平台，一句话需求生成全栈管理系统
- [property_management](https://github.com/hustxia/property_management) — 智慧物业管理系统（Java + Vue 全栈）

## 免责声明与协议

本项目为个人学习与开源实践作品，演示数据均为虚构，不涉及任何真实企业数据。欢迎 Star、Fork 与提交 Issue / PR 一起完善。

---

> 由 [Majiang CodeGen](https://github.com/hustxia/majiang-codegen) 生成，并完成品牌换肤、登录体系、枚举中文化与真实业务演示数据完善。

---

<!-- TRAFFIC-BOOST:START -->

## 相关项目与全仓导航

| 分组 | 仓库 |
|---|---|
| 代码生成器 | [majiang-codegen](https://github.com/hustxia/majiang-codegen) · [majiang-codegen-mcp](https://github.com/hustxia/majiang-codegen-mcp) · [codegen-from-scratch](https://github.com/hustxia/codegen-from-scratch) |
| 行业系统 | [erp_system](https://github.com/hustxia/erp_system) · [supplier_procurement](https://github.com/hustxia/supplier_procurement) · [hotel](https://github.com/hustxia/hotel) · [village_affairs](https://github.com/hustxia/village_affairs) · [property_management](https://github.com/hustxia/property_management) · [wms_warehouse-cloud](https://github.com/hustxia/wms_warehouse-cloud) |
| 开源中文书 | [Anti-fraud-Guide](https://github.com/hustxia/Anti-fraud-Guide) · [love-studies](https://github.com/hustxia/love-studies) · [life-stop-loss-handbook](https://github.com/hustxia/life-stop-loss-handbook) |

> 全部 16 个仓库导航见作者主页：<https://github.com/hustxia> · 参与贡献见 [CONTRIBUTING](.github/CONTRIBUTING.md)
<!-- TRAFFIC-BOOST:END -->
