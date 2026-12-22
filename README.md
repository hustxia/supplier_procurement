# 云链智采 · 供应商协同采购系统（CloudChain SRM）

面向制造与采购组织的供应商全生命周期协同管理平台，覆盖 **14 个业务域、200 张数据表**（185 张 `srm_` 业务表 + 15 张通用表），贯通「准入 → 绩效 → 需求 → 寻源 → 招标 → 订单 → 收货质检 → 质量协同 → 合同 → 结算 → 门户 → 合规 → 分析」完整采购闭环。

视觉主题：深海蓝 `#0F5BA8` × 协作青 `#0FB5A4`，品牌徽标见 `supplier_procurement-web/public/logo.svg`。

## 目录结构

| 目录 | 说明 |
|---|---|
| `supplier_procurement-server/` | Spring Boot 3 + MyBatis-Plus 后端，含 200 张表 DDL、菜单/字典/用户初始化 SQL、185 个业务 Controller |
| `supplier_procurement-web/` | Vue 3 + Element Plus 前端，185 个功能页面、14 业务域分组路由、登录与工作台 |

## 快速启动

### 1. 数据库
创建数据库 `supplier_procurement`，按顺序执行：
```bash
supplier_procurement-server/db/init_tables.sql
supplier_procurement-server/db/init_sys_user.sql
supplier_procurement-server/db/init_menu.sql
supplier_procurement-server/db/init_sys_flow.sql
supplier_procurement-server/db/dict.sql
supplier_procurement-server/db/init_seed.sql
```
数据库连接可在 `application-local.yml` 配置（不入库），或通过环境变量 `DB_URL` / `DB_USERNAME` / `DB_PASSWORD` 覆盖。

### 2. 后端
```bash
cd supplier_procurement-server
cp src/main/resources/application-local.yml.example src/main/resources/application-local.yml
mvn -DskipTests package
java -jar target/supplier_procurement-server.jar
```
默认端口 `8140`，接口文档 `http://127.0.0.1:8140/swagger-ui.html`。

### 3. 前端
```bash
cd supplier_procurement-web
npm install
npm run dev
```
默认端口 `9040`，`/dev-api` 代理至 `http://127.0.0.1:8140`。

默认管理员账号：`admin` / `admin123`（首次登录后可在右上角修改密码）。登录支持账号密码 + 算术验证码、失败锁定、登录限流、单用户互踢与会话续期。

---

> 本工程由 [Majiang CodeGen](https://github.com/hustxia/majiang-codegen) 生成并在其基础上完成品牌换肤、登录体系与真实业务演示数据完善。
