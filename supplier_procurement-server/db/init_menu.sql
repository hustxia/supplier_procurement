-- ============================================================
-- 代码生成器产出的菜单注册 SQL（三级结构：系统 → 业务域 → 页面）
-- 目标工程需存在 sys_menu / sys_role_menu（字段：parent_id,name,path,component,perms,type,sort,status,deleted）
-- 生成时间：2026-12-22 10:09:54
-- 父菜单 ID：0    授权角色 ID：1
-- ============================================================

START TRANSACTION;

-- 【一级】供应商协同采购系统
SET @dir_sys_supplier_procurement = (SELECT id FROM sys_menu WHERE parent_id = 0 AND name = '供应商协同采购系统' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT 0, '供应商协同采购系统', '/supplier_procurement', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_sys_supplier_procurement IS NULL;
SET @dir_sys_supplier_procurement = COALESCE(@dir_sys_supplier_procurement, LAST_INSERT_ID());

-- 【二级】产品管理
SET @dir_grp_product = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '产品管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '产品管理', '/supplier_procurement/product', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_product IS NULL;
SET @dir_grp_product = COALESCE(@dir_grp_product, LAST_INSERT_ID());

-- 【二级】基础资料
SET @dir_grp_base = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '基础资料' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '基础资料', '/supplier_procurement/base', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_base IS NULL;
SET @dir_grp_base = COALESCE(@dir_grp_base, LAST_INSERT_ID());

-- 【二级】其他
SET @dir_grp_other = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '其他' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '其他', '/supplier_procurement/other', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_other IS NULL;
SET @dir_grp_other = COALESCE(@dir_grp_other, LAST_INSERT_ID());

-- 【二级】计费管理
SET @dir_grp_charge = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '计费管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '计费管理', '/supplier_procurement/charge', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_charge IS NULL;
SET @dir_grp_charge = COALESCE(@dir_grp_charge, LAST_INSERT_ID());

-- 【二级】客户管理
SET @dir_grp_customer = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '客户管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '客户管理', '/supplier_procurement/customer', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_customer IS NULL;
SET @dir_grp_customer = COALESCE(@dir_grp_customer, LAST_INSERT_ID());

-- 【二级】调度作业
SET @dir_grp_dispatch = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '调度作业' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '调度作业', '/supplier_procurement/dispatch', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_dispatch IS NULL;
SET @dir_grp_dispatch = COALESCE(@dir_grp_dispatch, LAST_INSERT_ID());

-- 【二级】库存管理
SET @dir_grp_stock = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '库存管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '库存管理', '/supplier_procurement/stock', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_stock IS NULL;
SET @dir_grp_stock = COALESCE(@dir_grp_stock, LAST_INSERT_ID());

-- 【二级】流程管理
SET @dir_grp_flow = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '流程管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '流程管理', '/supplier_procurement/flow', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_flow IS NULL;
SET @dir_grp_flow = COALESCE(@dir_grp_flow, LAST_INSERT_ID());

-- 【二级】出库管理
SET @dir_grp_outbound = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '出库管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '出库管理', '/supplier_procurement/outbound', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_outbound IS NULL;
SET @dir_grp_outbound = COALESCE(@dir_grp_outbound, LAST_INSERT_ID());

-- 【二级】订单管理
SET @dir_grp_order = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '订单管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '订单管理', '/supplier_procurement/order', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_order IS NULL;
SET @dir_grp_order = COALESCE(@dir_grp_order, LAST_INSERT_ID());

-- 【二级】系统管理
SET @dir_grp_system = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '系统管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '系统管理', '/supplier_procurement/system', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_system IS NULL;
SET @dir_grp_system = COALESCE(@dir_grp_system, LAST_INSERT_ID());

-- 【二级】入库管理
SET @dir_grp_inbound = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_supplier_procurement AND name = '入库管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_supplier_procurement, '入库管理', '/supplier_procurement/inbound', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_inbound IS NULL;
SET @dir_grp_inbound = COALESCE(@dir_grp_inbound, LAST_INSERT_ID());

-- ===== 三级：页面 =====
-- 供应商协同采购系统 / 产品管理 / 物料分类（srm_material_category）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '物料分类', '/supplier_procurement/product/srm_material_category/list', 'srm_material_category/index', 'supplier_procurement_srm_material_category:list', 2, 1, 1, 0);
SET @menu_srm_material_category = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_category, '新增', NULL, NULL, 'supplier_procurement_srm_material_category:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_category, '修改', NULL, NULL, 'supplier_procurement_srm_material_category:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_category, '删除', NULL, NULL, 'supplier_procurement_srm_material_category:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_material_category, 0);

-- 供应商协同采购系统 / 产品管理 / 物料档案（srm_material）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '物料档案', '/supplier_procurement/product/srm_material/list', 'srm_material/index', 'supplier_procurement_srm_material:list', 2, 1, 1, 0);
SET @menu_srm_material = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material, '新增', NULL, NULL, 'supplier_procurement_srm_material:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material, '修改', NULL, NULL, 'supplier_procurement_srm_material:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material, '删除', NULL, NULL, 'supplier_procurement_srm_material:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_material, 0);

-- 供应商协同采购系统 / 基础资料 / 计量单位（srm_measure_unit）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_base, '计量单位', '/supplier_procurement/base/srm_measure_unit/list', 'srm_measure_unit/index', 'supplier_procurement_srm_measure_unit:list', 2, 1, 1, 0);
SET @menu_srm_measure_unit = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_measure_unit, '新增', NULL, NULL, 'supplier_procurement_srm_measure_unit:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_measure_unit, '修改', NULL, NULL, 'supplier_procurement_srm_measure_unit:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_measure_unit, '删除', NULL, NULL, 'supplier_procurement_srm_measure_unit:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_measure_unit, 0);

-- 供应商协同采购系统 / 其他 / 采购组织（srm_purchase_org）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购组织', '/supplier_procurement/other/srm_purchase_org/list', 'srm_purchase_org/index', 'supplier_procurement_srm_purchase_org:list', 2, 1, 1, 0);
SET @menu_srm_purchase_org = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_purchase_org, '新增', NULL, NULL, 'supplier_procurement_srm_purchase_org:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_purchase_org, '修改', NULL, NULL, 'supplier_procurement_srm_purchase_org:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_purchase_org, '删除', NULL, NULL, 'supplier_procurement_srm_purchase_org:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_purchase_org, 0);

-- 供应商协同采购系统 / 其他 / 采购员档案（srm_buyer）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购员档案', '/supplier_procurement/other/srm_buyer/list', 'srm_buyer/index', 'supplier_procurement_srm_buyer:list', 2, 1, 1, 0);
SET @menu_srm_buyer = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_buyer, '新增', NULL, NULL, 'supplier_procurement_srm_buyer:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_buyer, '修改', NULL, NULL, 'supplier_procurement_srm_buyer:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_buyer, '删除', NULL, NULL, 'supplier_procurement_srm_buyer:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_buyer, 0);

-- 供应商协同采购系统 / 计费管理 / 付款条件（srm_payment_term）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '付款条件', '/supplier_procurement/charge/srm_payment_term/list', 'srm_payment_term/index', 'supplier_procurement_srm_payment_term:list', 2, 1, 1, 0);
SET @menu_srm_payment_term = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment_term, '新增', NULL, NULL, 'supplier_procurement_srm_payment_term:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment_term, '修改', NULL, NULL, 'supplier_procurement_srm_payment_term:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment_term, '删除', NULL, NULL, 'supplier_procurement_srm_payment_term:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_payment_term, 0);

-- 供应商协同采购系统 / 产品管理 / 物料技术规格（srm_material_spec）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '物料技术规格', '/supplier_procurement/product/srm_material_spec/list', 'srm_material_spec/index', 'supplier_procurement_srm_material_spec:list', 2, 1, 1, 0);
SET @menu_srm_material_spec = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_spec, '新增', NULL, NULL, 'supplier_procurement_srm_material_spec:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_spec, '修改', NULL, NULL, 'supplier_procurement_srm_material_spec:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_spec, '删除', NULL, NULL, 'supplier_procurement_srm_material_spec:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_material_spec, 0);

-- 供应商协同采购系统 / 产品管理 / 物料价格历史（srm_material_price_history）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '物料价格历史', '/supplier_procurement/product/srm_material_price_history/list', 'srm_material_price_history/index', 'supplier_procurement_srm_material_price_history:list', 2, 1, 1, 0);
SET @menu_srm_material_price_history = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_price_history, '新增', NULL, NULL, 'supplier_procurement_srm_material_price_history:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_price_history, '修改', NULL, NULL, 'supplier_procurement_srm_material_price_history:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_price_history, '删除', NULL, NULL, 'supplier_procurement_srm_material_price_history:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_material_price_history, 0);

-- 供应商协同采购系统 / 产品管理 / 替代物料（srm_material_substitute）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '替代物料', '/supplier_procurement/product/srm_material_substitute/list', 'srm_material_substitute/index', 'supplier_procurement_srm_material_substitute:list', 2, 1, 1, 0);
SET @menu_srm_material_substitute = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_substitute, '新增', NULL, NULL, 'supplier_procurement_srm_material_substitute:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_substitute, '修改', NULL, NULL, 'supplier_procurement_srm_material_substitute:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_substitute, '删除', NULL, NULL, 'supplier_procurement_srm_material_substitute:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_material_substitute, 0);

-- 供应商协同采购系统 / 基础资料 / 仓库档案（srm_warehouse）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_base, '仓库档案', '/supplier_procurement/base/srm_warehouse/list', 'srm_warehouse/index', 'supplier_procurement_srm_warehouse:list', 2, 1, 1, 0);
SET @menu_srm_warehouse = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_warehouse, '新增', NULL, NULL, 'supplier_procurement_srm_warehouse:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_warehouse, '修改', NULL, NULL, 'supplier_procurement_srm_warehouse:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_warehouse, '删除', NULL, NULL, 'supplier_procurement_srm_warehouse:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_warehouse, 0);

-- 供应商协同采购系统 / 其他 / 采购渠道（srm_purchase_channel）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购渠道', '/supplier_procurement/other/srm_purchase_channel/list', 'srm_purchase_channel/index', 'supplier_procurement_srm_purchase_channel:list', 2, 1, 1, 0);
SET @menu_srm_purchase_channel = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_purchase_channel, '新增', NULL, NULL, 'supplier_procurement_srm_purchase_channel:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_purchase_channel, '修改', NULL, NULL, 'supplier_procurement_srm_purchase_channel:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_purchase_channel, '删除', NULL, NULL, 'supplier_procurement_srm_purchase_channel:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_purchase_channel, 0);

-- 供应商协同采购系统 / 其他 / 采购员负责品类（srm_buyer_category）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购员负责品类', '/supplier_procurement/other/srm_buyer_category/list', 'srm_buyer_category/index', 'supplier_procurement_srm_buyer_category:list', 2, 1, 1, 0);
SET @menu_srm_buyer_category = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_buyer_category, '新增', NULL, NULL, 'supplier_procurement_srm_buyer_category:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_buyer_category, '修改', NULL, NULL, 'supplier_procurement_srm_buyer_category:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_buyer_category, '删除', NULL, NULL, 'supplier_procurement_srm_buyer_category:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_buyer_category, 0);

-- 供应商协同采购系统 / 其他 / 贸易条款（srm_incoterm）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '贸易条款', '/supplier_procurement/other/srm_incoterm/list', 'srm_incoterm/index', 'supplier_procurement_srm_incoterm:list', 2, 1, 1, 0);
SET @menu_srm_incoterm = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_incoterm, '新增', NULL, NULL, 'supplier_procurement_srm_incoterm:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_incoterm, '修改', NULL, NULL, 'supplier_procurement_srm_incoterm:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_incoterm, '删除', NULL, NULL, 'supplier_procurement_srm_incoterm:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_incoterm, 0);

-- 供应商协同采购系统 / 计费管理 / 成本中心（srm_cost_center）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '成本中心', '/supplier_procurement/charge/srm_cost_center/list', 'srm_cost_center/index', 'supplier_procurement_srm_cost_center:list', 2, 1, 1, 0);
SET @menu_srm_cost_center = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_cost_center, '新增', NULL, NULL, 'supplier_procurement_srm_cost_center:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_cost_center, '修改', NULL, NULL, 'supplier_procurement_srm_cost_center:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_cost_center, '删除', NULL, NULL, 'supplier_procurement_srm_cost_center:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_cost_center, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商档案（srm_supplier）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商档案', '/supplier_procurement/customer/srm_supplier/list', 'srm_supplier/index', 'supplier_procurement_srm_supplier:list', 2, 1, 1, 0);
SET @menu_srm_supplier = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier, '新增', NULL, NULL, 'supplier_procurement_srm_supplier:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier, '修改', NULL, NULL, 'supplier_procurement_srm_supplier:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier, '删除', NULL, NULL, 'supplier_procurement_srm_supplier:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商分类（srm_supplier_category）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商分类', '/supplier_procurement/customer/srm_supplier_category/list', 'srm_supplier_category/index', 'supplier_procurement_srm_supplier_category:list', 2, 1, 1, 0);
SET @menu_srm_supplier_category = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_category, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_category:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_category, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_category:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_category, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_category:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_category, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商资质（srm_supplier_qualification）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商资质', '/supplier_procurement/customer/srm_supplier_qualification/list', 'srm_supplier_qualification/index', 'supplier_procurement_srm_supplier_qualification:list', 2, 1, 1, 0);
SET @menu_srm_supplier_qualification = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_qualification, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_qualification:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_qualification, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_qualification:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_qualification, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_qualification:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_qualification, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商准入审核（srm_supplier_audit）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商准入审核', '/supplier_procurement/customer/srm_supplier_audit/list', 'srm_supplier_audit/index', 'supplier_procurement_srm_supplier_audit:list', 2, 1, 1, 0);
SET @menu_srm_supplier_audit = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_audit, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_audit:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_audit, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_audit:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_audit, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_audit:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_audit, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商现场考察（srm_supplier_survey）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商现场考察', '/supplier_procurement/customer/srm_supplier_survey/list', 'srm_supplier_survey/index', 'supplier_procurement_srm_supplier_survey:list', 2, 1, 1, 0);
SET @menu_srm_supplier_survey = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_survey, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_survey:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_survey, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_survey:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_survey, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_survey:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_survey, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商联系人（srm_supplier_contact）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商联系人', '/supplier_procurement/customer/srm_supplier_contact/list', 'srm_supplier_contact/index', 'supplier_procurement_srm_supplier_contact:list', 2, 1, 1, 0);
SET @menu_srm_supplier_contact = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_contact, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_contact:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_contact, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_contact:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_contact, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_contact:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_contact, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商银行账户（srm_supplier_bank）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商银行账户', '/supplier_procurement/customer/srm_supplier_bank/list', 'srm_supplier_bank/index', 'supplier_procurement_srm_supplier_bank:list', 2, 1, 1, 0);
SET @menu_srm_supplier_bank = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_bank, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_bank:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_bank, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_bank:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_bank, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_bank:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_bank, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商供货目录（srm_supplier_product）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商供货目录', '/supplier_procurement/customer/srm_supplier_product/list', 'srm_supplier_product/index', 'supplier_procurement_srm_supplier_product:list', 2, 1, 1, 0);
SET @menu_srm_supplier_product = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_product, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_product:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_product, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_product:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_product, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_product:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_product, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商产能申报（srm_supplier_capacity）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商产能申报', '/supplier_procurement/customer/srm_supplier_capacity/list', 'srm_supplier_capacity/index', 'supplier_procurement_srm_supplier_capacity:list', 2, 1, 1, 0);
SET @menu_srm_supplier_capacity = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_capacity, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_capacity:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_capacity, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_capacity:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_capacity, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_capacity:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_capacity, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商体系证书（srm_supplier_cert）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商体系证书', '/supplier_procurement/customer/srm_supplier_cert/list', 'srm_supplier_cert/index', 'supplier_procurement_srm_supplier_cert:list', 2, 1, 1, 0);
SET @menu_srm_supplier_cert = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_cert, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_cert:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_cert, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_cert:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_cert, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_cert:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_cert, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商注册申请（srm_supplier_register）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商注册申请', '/supplier_procurement/customer/srm_supplier_register/list', 'srm_supplier_register/index', 'supplier_procurement_srm_supplier_register:list', 2, 1, 1, 0);
SET @menu_srm_supplier_register = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_register, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_register:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_register, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_register:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_register, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_register:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_register, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商样品试用（srm_supplier_sample）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商样品试用', '/supplier_procurement/customer/srm_supplier_sample/list', 'srm_supplier_sample/index', 'supplier_procurement_srm_supplier_sample:list', 2, 1, 1, 0);
SET @menu_srm_supplier_sample = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_sample, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_sample:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_sample, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_sample:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_sample, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_sample:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_sample, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商来访登记（srm_supplier_visit）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商来访登记', '/supplier_procurement/customer/srm_supplier_visit/list', 'srm_supplier_visit/index', 'supplier_procurement_srm_supplier_visit:list', 2, 1, 1, 0);
SET @menu_srm_supplier_visit = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_visit, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_visit:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_visit, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_visit:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_visit, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_visit:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_visit, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商战略分级（srm_supplier_strategy）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商战略分级', '/supplier_procurement/customer/srm_supplier_strategy/list', 'srm_supplier_strategy/index', 'supplier_procurement_srm_supplier_strategy:list', 2, 1, 1, 0);
SET @menu_srm_supplier_strategy = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_strategy, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_strategy:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_strategy, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_strategy:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_strategy, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_strategy:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_strategy, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商风险（srm_supplier_risk）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商风险', '/supplier_procurement/customer/srm_supplier_risk/list', 'srm_supplier_risk/index', 'supplier_procurement_srm_supplier_risk:list', 2, 1, 1, 0);
SET @menu_srm_supplier_risk = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_risk, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_risk:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_risk, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_risk:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_risk, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_risk:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_risk, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商信息变更（srm_supplier_change）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商信息变更', '/supplier_procurement/customer/srm_supplier_change/list', 'srm_supplier_change/index', 'supplier_procurement_srm_supplier_change:list', 2, 1, 1, 0);
SET @menu_srm_supplier_change = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_change, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_change:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_change, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_change:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_change, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_change:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_change, 0);

-- 供应商协同采购系统 / 其他 / 评估模板（srm_eval_template）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评估模板', '/supplier_procurement/other/srm_eval_template/list', 'srm_eval_template/index', 'supplier_procurement_srm_eval_template:list', 2, 1, 1, 0);
SET @menu_srm_eval_template = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_template, '新增', NULL, NULL, 'supplier_procurement_srm_eval_template:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_template, '修改', NULL, NULL, 'supplier_procurement_srm_eval_template:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_template, '删除', NULL, NULL, 'supplier_procurement_srm_eval_template:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_template, 0);

-- 供应商协同采购系统 / 其他 / 评估指标（srm_eval_indicator）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评估指标', '/supplier_procurement/other/srm_eval_indicator/list', 'srm_eval_indicator/index', 'supplier_procurement_srm_eval_indicator:list', 2, 1, 1, 0);
SET @menu_srm_eval_indicator = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_indicator, '新增', NULL, NULL, 'supplier_procurement_srm_eval_indicator:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_indicator, '修改', NULL, NULL, 'supplier_procurement_srm_eval_indicator:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_indicator, '删除', NULL, NULL, 'supplier_procurement_srm_eval_indicator:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_indicator, 0);

-- 供应商协同采购系统 / 其他 / 评估计划（srm_eval_plan）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评估计划', '/supplier_procurement/other/srm_eval_plan/list', 'srm_eval_plan/index', 'supplier_procurement_srm_eval_plan:list', 2, 1, 1, 0);
SET @menu_srm_eval_plan = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_plan, '新增', NULL, NULL, 'supplier_procurement_srm_eval_plan:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_plan, '修改', NULL, NULL, 'supplier_procurement_srm_eval_plan:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_plan, '删除', NULL, NULL, 'supplier_procurement_srm_eval_plan:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_plan, 0);

-- 供应商协同采购系统 / 调度作业 / 评估任务（srm_eval_task）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '评估任务', '/supplier_procurement/dispatch/srm_eval_task/list', 'srm_eval_task/index', 'supplier_procurement_srm_eval_task:list', 2, 1, 1, 0);
SET @menu_srm_eval_task = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_task, '新增', NULL, NULL, 'supplier_procurement_srm_eval_task:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_task, '修改', NULL, NULL, 'supplier_procurement_srm_eval_task:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_task, '删除', NULL, NULL, 'supplier_procurement_srm_eval_task:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_task, 0);

-- 供应商协同采购系统 / 其他 / 评估打分明细（srm_eval_score）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评估打分明细', '/supplier_procurement/other/srm_eval_score/list', 'srm_eval_score/index', 'supplier_procurement_srm_eval_score:list', 2, 1, 1, 0);
SET @menu_srm_eval_score = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_score, '新增', NULL, NULL, 'supplier_procurement_srm_eval_score:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_score, '修改', NULL, NULL, 'supplier_procurement_srm_eval_score:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_score, '删除', NULL, NULL, 'supplier_procurement_srm_eval_score:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_score, 0);

-- 供应商协同采购系统 / 其他 / 评估结果汇总（srm_eval_result）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评估结果汇总', '/supplier_procurement/other/srm_eval_result/list', 'srm_eval_result/index', 'supplier_procurement_srm_eval_result:list', 2, 1, 1, 0);
SET @menu_srm_eval_result = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_result, '新增', NULL, NULL, 'supplier_procurement_srm_eval_result:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_result, '修改', NULL, NULL, 'supplier_procurement_srm_eval_result:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_result, '删除', NULL, NULL, 'supplier_procurement_srm_eval_result:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_result, 0);

-- 供应商协同采购系统 / 其他 / 绩效改进计划（srm_eval_improvement）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '绩效改进计划', '/supplier_procurement/other/srm_eval_improvement/list', 'srm_eval_improvement/index', 'supplier_procurement_srm_eval_improvement:list', 2, 1, 1, 0);
SET @menu_srm_eval_improvement = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_improvement, '新增', NULL, NULL, 'supplier_procurement_srm_eval_improvement:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_improvement, '修改', NULL, NULL, 'supplier_procurement_srm_eval_improvement:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_improvement, '删除', NULL, NULL, 'supplier_procurement_srm_eval_improvement:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_improvement, 0);

-- 供应商协同采购系统 / 其他 / 评估申诉（srm_eval_appeal）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评估申诉', '/supplier_procurement/other/srm_eval_appeal/list', 'srm_eval_appeal/index', 'supplier_procurement_srm_eval_appeal:list', 2, 1, 1, 0);
SET @menu_srm_eval_appeal = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_appeal, '新增', NULL, NULL, 'supplier_procurement_srm_eval_appeal:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_appeal, '修改', NULL, NULL, 'supplier_procurement_srm_eval_appeal:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_appeal, '删除', NULL, NULL, 'supplier_procurement_srm_eval_appeal:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_appeal, 0);

-- 供应商协同采购系统 / 其他 / 评估等级规则（srm_eval_grade_rule）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评估等级规则', '/supplier_procurement/other/srm_eval_grade_rule/list', 'srm_eval_grade_rule/index', 'supplier_procurement_srm_eval_grade_rule:list', 2, 1, 1, 0);
SET @menu_srm_eval_grade_rule = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_grade_rule, '新增', NULL, NULL, 'supplier_procurement_srm_eval_grade_rule:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_grade_rule, '修改', NULL, NULL, 'supplier_procurement_srm_eval_grade_rule:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_grade_rule, '删除', NULL, NULL, 'supplier_procurement_srm_eval_grade_rule:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_grade_rule, 0);

-- 供应商协同采购系统 / 其他 / 评估分数调整（srm_eval_score_adjust）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评估分数调整', '/supplier_procurement/other/srm_eval_score_adjust/list', 'srm_eval_score_adjust/index', 'supplier_procurement_srm_eval_score_adjust:list', 2, 1, 1, 0);
SET @menu_srm_eval_score_adjust = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_score_adjust, '新增', NULL, NULL, 'supplier_procurement_srm_eval_score_adjust:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_score_adjust, '修改', NULL, NULL, 'supplier_procurement_srm_eval_score_adjust:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_score_adjust, '删除', NULL, NULL, 'supplier_procurement_srm_eval_score_adjust:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_score_adjust, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商排名（srm_supplier_ranking）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商排名', '/supplier_procurement/customer/srm_supplier_ranking/list', 'srm_supplier_ranking/index', 'supplier_procurement_srm_supplier_ranking:list', 2, 1, 1, 0);
SET @menu_srm_supplier_ranking = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_ranking, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_ranking:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_ranking, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_ranking:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_ranking, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_ranking:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_ranking, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商奖惩记录（srm_eval_reward）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商奖惩记录', '/supplier_procurement/customer/srm_eval_reward/list', 'srm_eval_reward/index', 'supplier_procurement_srm_eval_reward:list', 2, 1, 1, 0);
SET @menu_srm_eval_reward = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_reward, '新增', NULL, NULL, 'supplier_procurement_srm_eval_reward:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_reward, '修改', NULL, NULL, 'supplier_procurement_srm_eval_reward:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_eval_reward, '删除', NULL, NULL, 'supplier_procurement_srm_eval_reward:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_eval_reward, 0);

-- 供应商协同采购系统 / 其他 / 需求计划（srm_demand_plan）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '需求计划', '/supplier_procurement/other/srm_demand_plan/list', 'srm_demand_plan/index', 'supplier_procurement_srm_demand_plan:list', 2, 1, 1, 0);
SET @menu_srm_demand_plan = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_demand_plan, '新增', NULL, NULL, 'supplier_procurement_srm_demand_plan:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_demand_plan, '修改', NULL, NULL, 'supplier_procurement_srm_demand_plan:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_demand_plan, '删除', NULL, NULL, 'supplier_procurement_srm_demand_plan:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_demand_plan, 0);

-- 供应商协同采购系统 / 其他 / 需求计划明细（srm_demand_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '需求计划明细', '/supplier_procurement/other/srm_demand_item/list', 'srm_demand_item/index', 'supplier_procurement_srm_demand_item:list', 2, 1, 1, 0);
SET @menu_srm_demand_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_demand_item, '新增', NULL, NULL, 'supplier_procurement_srm_demand_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_demand_item, '修改', NULL, NULL, 'supplier_procurement_srm_demand_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_demand_item, '删除', NULL, NULL, 'supplier_procurement_srm_demand_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_demand_item, 0);

-- 供应商协同采购系统 / 其他 / 请购单（srm_requisition）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '请购单', '/supplier_procurement/other/srm_requisition/list', 'srm_requisition/index', 'supplier_procurement_srm_requisition:list', 2, 1, 1, 0);
SET @menu_srm_requisition = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_requisition, '新增', NULL, NULL, 'supplier_procurement_srm_requisition:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_requisition, '修改', NULL, NULL, 'supplier_procurement_srm_requisition:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_requisition, '删除', NULL, NULL, 'supplier_procurement_srm_requisition:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_requisition, 0);

-- 供应商协同采购系统 / 其他 / 请购明细（srm_requisition_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '请购明细', '/supplier_procurement/other/srm_requisition_item/list', 'srm_requisition_item/index', 'supplier_procurement_srm_requisition_item:list', 2, 1, 1, 0);
SET @menu_srm_requisition_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_requisition_item, '新增', NULL, NULL, 'supplier_procurement_srm_requisition_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_requisition_item, '修改', NULL, NULL, 'supplier_procurement_srm_requisition_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_requisition_item, '删除', NULL, NULL, 'supplier_procurement_srm_requisition_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_requisition_item, 0);

-- 供应商协同采购系统 / 其他 / 寻源计划（srm_sourcing_plan）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '寻源计划', '/supplier_procurement/other/srm_sourcing_plan/list', 'srm_sourcing_plan/index', 'supplier_procurement_srm_sourcing_plan:list', 2, 1, 1, 0);
SET @menu_srm_sourcing_plan = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_sourcing_plan, '新增', NULL, NULL, 'supplier_procurement_srm_sourcing_plan:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_sourcing_plan, '修改', NULL, NULL, 'supplier_procurement_srm_sourcing_plan:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_sourcing_plan, '删除', NULL, NULL, 'supplier_procurement_srm_sourcing_plan:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_sourcing_plan, 0);

-- 供应商协同采购系统 / 库存管理 / 安全库存预警（srm_stock_alert）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_stock, '安全库存预警', '/supplier_procurement/stock/srm_stock_alert/list', 'srm_stock_alert/index', 'supplier_procurement_srm_stock_alert:list', 2, 1, 1, 0);
SET @menu_srm_stock_alert = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_stock_alert, '新增', NULL, NULL, 'supplier_procurement_srm_stock_alert:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_stock_alert, '修改', NULL, NULL, 'supplier_procurement_srm_stock_alert:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_stock_alert, '删除', NULL, NULL, 'supplier_procurement_srm_stock_alert:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_stock_alert, 0);

-- 供应商协同采购系统 / 产品管理 / 物料需求明细（srm_material_requirement）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '物料需求明细', '/supplier_procurement/product/srm_material_requirement/list', 'srm_material_requirement/index', 'supplier_procurement_srm_material_requirement:list', 2, 1, 1, 0);
SET @menu_srm_material_requirement = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_requirement, '新增', NULL, NULL, 'supplier_procurement_srm_material_requirement:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_requirement, '修改', NULL, NULL, 'supplier_procurement_srm_material_requirement:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_material_requirement, '删除', NULL, NULL, 'supplier_procurement_srm_material_requirement:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_material_requirement, 0);

-- 供应商协同采购系统 / 其他 / 采购预算（srm_budget_plan）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购预算', '/supplier_procurement/other/srm_budget_plan/list', 'srm_budget_plan/index', 'supplier_procurement_srm_budget_plan:list', 2, 1, 1, 0);
SET @menu_srm_budget_plan = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_budget_plan, '新增', NULL, NULL, 'supplier_procurement_srm_budget_plan:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_budget_plan, '修改', NULL, NULL, 'supplier_procurement_srm_budget_plan:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_budget_plan, '删除', NULL, NULL, 'supplier_procurement_srm_budget_plan:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_budget_plan, 0);

-- 供应商协同采购系统 / 流程管理 / 请购审批记录（srm_requisition_approval）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '请购审批记录', '/supplier_procurement/flow/srm_requisition_approval/list', 'srm_requisition_approval/index', 'supplier_procurement_srm_requisition_approval:list', 2, 1, 1, 0);
SET @menu_srm_requisition_approval = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_requisition_approval, '新增', NULL, NULL, 'supplier_procurement_srm_requisition_approval:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_requisition_approval, '修改', NULL, NULL, 'supplier_procurement_srm_requisition_approval:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_requisition_approval, '删除', NULL, NULL, 'supplier_procurement_srm_requisition_approval:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_requisition_approval, 0);

-- 供应商协同采购系统 / 其他 / 需求计划变更（srm_plan_change）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '需求计划变更', '/supplier_procurement/other/srm_plan_change/list', 'srm_plan_change/index', 'supplier_procurement_srm_plan_change:list', 2, 1, 1, 0);
SET @menu_srm_plan_change = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_plan_change, '新增', NULL, NULL, 'supplier_procurement_srm_plan_change:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_plan_change, '修改', NULL, NULL, 'supplier_procurement_srm_plan_change:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_plan_change, '删除', NULL, NULL, 'supplier_procurement_srm_plan_change:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_plan_change, 0);

-- 供应商协同采购系统 / 其他 / 采购预测（srm_forecast）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购预测', '/supplier_procurement/other/srm_forecast/list', 'srm_forecast/index', 'supplier_procurement_srm_forecast:list', 2, 1, 1, 0);
SET @menu_srm_forecast = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_forecast, '新增', NULL, NULL, 'supplier_procurement_srm_forecast:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_forecast, '修改', NULL, NULL, 'supplier_procurement_srm_forecast:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_forecast, '删除', NULL, NULL, 'supplier_procurement_srm_forecast:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_forecast, 0);

-- 供应商协同采购系统 / 其他 / 委外加工计划（srm_subcontract_plan）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '委外加工计划', '/supplier_procurement/other/srm_subcontract_plan/list', 'srm_subcontract_plan/index', 'supplier_procurement_srm_subcontract_plan:list', 2, 1, 1, 0);
SET @menu_srm_subcontract_plan = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_subcontract_plan, '新增', NULL, NULL, 'supplier_procurement_srm_subcontract_plan:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_subcontract_plan, '修改', NULL, NULL, 'supplier_procurement_srm_subcontract_plan:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_subcontract_plan, '删除', NULL, NULL, 'supplier_procurement_srm_subcontract_plan:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_subcontract_plan, 0);

-- 供应商协同采购系统 / 其他 / 紧急采购单（srm_urgent_purchase）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '紧急采购单', '/supplier_procurement/other/srm_urgent_purchase/list', 'srm_urgent_purchase/index', 'supplier_procurement_srm_urgent_purchase:list', 2, 1, 1, 0);
SET @menu_srm_urgent_purchase = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_urgent_purchase, '新增', NULL, NULL, 'supplier_procurement_srm_urgent_purchase:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_urgent_purchase, '修改', NULL, NULL, 'supplier_procurement_srm_urgent_purchase:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_urgent_purchase, '删除', NULL, NULL, 'supplier_procurement_srm_urgent_purchase:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_urgent_purchase, 0);

-- 供应商协同采购系统 / 其他 / 需求池（srm_demand_pool）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '需求池', '/supplier_procurement/other/srm_demand_pool/list', 'srm_demand_pool/index', 'supplier_procurement_srm_demand_pool:list', 2, 1, 1, 0);
SET @menu_srm_demand_pool = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_demand_pool, '新增', NULL, NULL, 'supplier_procurement_srm_demand_pool:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_demand_pool, '修改', NULL, NULL, 'supplier_procurement_srm_demand_pool:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_demand_pool, '删除', NULL, NULL, 'supplier_procurement_srm_demand_pool:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_demand_pool, 0);

-- 供应商协同采购系统 / 其他 / 询价单（srm_rfq）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '询价单', '/supplier_procurement/other/srm_rfq/list', 'srm_rfq/index', 'supplier_procurement_srm_rfq:list', 2, 1, 1, 0);
SET @menu_srm_rfq = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq, '新增', NULL, NULL, 'supplier_procurement_srm_rfq:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq, '修改', NULL, NULL, 'supplier_procurement_srm_rfq:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq, '删除', NULL, NULL, 'supplier_procurement_srm_rfq:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_rfq, 0);

-- 供应商协同采购系统 / 其他 / 询价明细（srm_rfq_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '询价明细', '/supplier_procurement/other/srm_rfq_item/list', 'srm_rfq_item/index', 'supplier_procurement_srm_rfq_item:list', 2, 1, 1, 0);
SET @menu_srm_rfq_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq_item, '新增', NULL, NULL, 'supplier_procurement_srm_rfq_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq_item, '修改', NULL, NULL, 'supplier_procurement_srm_rfq_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq_item, '删除', NULL, NULL, 'supplier_procurement_srm_rfq_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_rfq_item, 0);

-- 供应商协同采购系统 / 客户管理 / 询价邀请（srm_rfq_supplier）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '询价邀请', '/supplier_procurement/customer/srm_rfq_supplier/list', 'srm_rfq_supplier/index', 'supplier_procurement_srm_rfq_supplier:list', 2, 1, 1, 0);
SET @menu_srm_rfq_supplier = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq_supplier, '新增', NULL, NULL, 'supplier_procurement_srm_rfq_supplier:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq_supplier, '修改', NULL, NULL, 'supplier_procurement_srm_rfq_supplier:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq_supplier, '删除', NULL, NULL, 'supplier_procurement_srm_rfq_supplier:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_rfq_supplier, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商报价（srm_quotation）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商报价', '/supplier_procurement/customer/srm_quotation/list', 'srm_quotation/index', 'supplier_procurement_srm_quotation:list', 2, 1, 1, 0);
SET @menu_srm_quotation = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quotation, '新增', NULL, NULL, 'supplier_procurement_srm_quotation:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quotation, '修改', NULL, NULL, 'supplier_procurement_srm_quotation:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quotation, '删除', NULL, NULL, 'supplier_procurement_srm_quotation:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quotation, 0);

-- 供应商协同采购系统 / 计费管理 / 报价明细（srm_quotation_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '报价明细', '/supplier_procurement/charge/srm_quotation_item/list', 'srm_quotation_item/index', 'supplier_procurement_srm_quotation_item:list', 2, 1, 1, 0);
SET @menu_srm_quotation_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quotation_item, '新增', NULL, NULL, 'supplier_procurement_srm_quotation_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quotation_item, '修改', NULL, NULL, 'supplier_procurement_srm_quotation_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quotation_item, '删除', NULL, NULL, 'supplier_procurement_srm_quotation_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quotation_item, 0);

-- 供应商协同采购系统 / 计费管理 / 比价分析（srm_price_comparison）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '比价分析', '/supplier_procurement/charge/srm_price_comparison/list', 'srm_price_comparison/index', 'supplier_procurement_srm_price_comparison:list', 2, 1, 1, 0);
SET @menu_srm_price_comparison = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_comparison, '新增', NULL, NULL, 'supplier_procurement_srm_price_comparison:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_comparison, '修改', NULL, NULL, 'supplier_procurement_srm_price_comparison:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_comparison, '删除', NULL, NULL, 'supplier_procurement_srm_price_comparison:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_price_comparison, 0);

-- 供应商协同采购系统 / 其他 / 定标结果（srm_award）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '定标结果', '/supplier_procurement/other/srm_award/list', 'srm_award/index', 'supplier_procurement_srm_award:list', 2, 1, 1, 0);
SET @menu_srm_award = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_award, '新增', NULL, NULL, 'supplier_procurement_srm_award:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_award, '修改', NULL, NULL, 'supplier_procurement_srm_award:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_award, '删除', NULL, NULL, 'supplier_procurement_srm_award:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_award, 0);

-- 供应商协同采购系统 / 其他 / 询价澄清（srm_rfq_clarify）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '询价澄清', '/supplier_procurement/other/srm_rfq_clarify/list', 'srm_rfq_clarify/index', 'supplier_procurement_srm_rfq_clarify:list', 2, 1, 1, 0);
SET @menu_srm_rfq_clarify = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq_clarify, '新增', NULL, NULL, 'supplier_procurement_srm_rfq_clarify:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq_clarify, '修改', NULL, NULL, 'supplier_procurement_srm_rfq_clarify:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_rfq_clarify, '删除', NULL, NULL, 'supplier_procurement_srm_rfq_clarify:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_rfq_clarify, 0);

-- 供应商协同采购系统 / 其他 / 议价谈判记录（srm_bargain）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '议价谈判记录', '/supplier_procurement/other/srm_bargain/list', 'srm_bargain/index', 'supplier_procurement_srm_bargain:list', 2, 1, 1, 0);
SET @menu_srm_bargain = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_bargain, '新增', NULL, NULL, 'supplier_procurement_srm_bargain:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_bargain, '修改', NULL, NULL, 'supplier_procurement_srm_bargain:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_bargain, '删除', NULL, NULL, 'supplier_procurement_srm_bargain:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_bargain, 0);

-- 供应商协同采购系统 / 流程管理 / 定标审批（srm_award_approval）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '定标审批', '/supplier_procurement/flow/srm_award_approval/list', 'srm_award_approval/index', 'supplier_procurement_srm_award_approval:list', 2, 1, 1, 0);
SET @menu_srm_award_approval = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_award_approval, '新增', NULL, NULL, 'supplier_procurement_srm_award_approval:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_award_approval, '修改', NULL, NULL, 'supplier_procurement_srm_award_approval:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_award_approval, '删除', NULL, NULL, 'supplier_procurement_srm_award_approval:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_award_approval, 0);

-- 供应商协同采购系统 / 计费管理 / 历史价格库（srm_price_history）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '历史价格库', '/supplier_procurement/charge/srm_price_history/list', 'srm_price_history/index', 'supplier_procurement_srm_price_history:list', 2, 1, 1, 0);
SET @menu_srm_price_history = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_history, '新增', NULL, NULL, 'supplier_procurement_srm_price_history:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_history, '修改', NULL, NULL, 'supplier_procurement_srm_price_history:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_history, '删除', NULL, NULL, 'supplier_procurement_srm_price_history:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_price_history, 0);

-- 供应商协同采购系统 / 其他 / 寻源事件（srm_sourcing_event）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '寻源事件', '/supplier_procurement/other/srm_sourcing_event/list', 'srm_sourcing_event/index', 'supplier_procurement_srm_sourcing_event:list', 2, 1, 1, 0);
SET @menu_srm_sourcing_event = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_sourcing_event, '新增', NULL, NULL, 'supplier_procurement_srm_sourcing_event:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_sourcing_event, '修改', NULL, NULL, 'supplier_procurement_srm_sourcing_event:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_sourcing_event, '删除', NULL, NULL, 'supplier_procurement_srm_sourcing_event:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_sourcing_event, 0);

-- 供应商协同采购系统 / 计费管理 / 多轮报价（srm_quote_round）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '多轮报价', '/supplier_procurement/charge/srm_quote_round/list', 'srm_quote_round/index', 'supplier_procurement_srm_quote_round:list', 2, 1, 1, 0);
SET @menu_srm_quote_round = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quote_round, '新增', NULL, NULL, 'supplier_procurement_srm_quote_round:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quote_round, '修改', NULL, NULL, 'supplier_procurement_srm_quote_round:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quote_round, '删除', NULL, NULL, 'supplier_procurement_srm_quote_round:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quote_round, 0);

-- 供应商协同采购系统 / 计费管理 / 报价成本构成（srm_cost_breakdown）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '报价成本构成', '/supplier_procurement/charge/srm_cost_breakdown/list', 'srm_cost_breakdown/index', 'supplier_procurement_srm_cost_breakdown:list', 2, 1, 1, 0);
SET @menu_srm_cost_breakdown = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_cost_breakdown, '新增', NULL, NULL, 'supplier_procurement_srm_cost_breakdown:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_cost_breakdown, '修改', NULL, NULL, 'supplier_procurement_srm_cost_breakdown:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_cost_breakdown, '删除', NULL, NULL, 'supplier_procurement_srm_cost_breakdown:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_cost_breakdown, 0);

-- 供应商协同采购系统 / 产品管理 / 物料价格指数（srm_price_index）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '物料价格指数', '/supplier_procurement/product/srm_price_index/list', 'srm_price_index/index', 'supplier_procurement_srm_price_index:list', 2, 1, 1, 0);
SET @menu_srm_price_index = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_index, '新增', NULL, NULL, 'supplier_procurement_srm_price_index:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_index, '修改', NULL, NULL, 'supplier_procurement_srm_price_index:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_index, '删除', NULL, NULL, 'supplier_procurement_srm_price_index:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_price_index, 0);

-- 供应商协同采购系统 / 其他 / 招标项目（srm_tender）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '招标项目', '/supplier_procurement/other/srm_tender/list', 'srm_tender/index', 'supplier_procurement_srm_tender:list', 2, 1, 1, 0);
SET @menu_srm_tender = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender, '新增', NULL, NULL, 'supplier_procurement_srm_tender:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender, '修改', NULL, NULL, 'supplier_procurement_srm_tender:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender, '删除', NULL, NULL, 'supplier_procurement_srm_tender:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender, 0);

-- 供应商协同采购系统 / 客户管理 / 投标报名（srm_tender_supplier）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '投标报名', '/supplier_procurement/customer/srm_tender_supplier/list', 'srm_tender_supplier/index', 'supplier_procurement_srm_tender_supplier:list', 2, 1, 1, 0);
SET @menu_srm_tender_supplier = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_supplier, '新增', NULL, NULL, 'supplier_procurement_srm_tender_supplier:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_supplier, '修改', NULL, NULL, 'supplier_procurement_srm_tender_supplier:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_supplier, '删除', NULL, NULL, 'supplier_procurement_srm_tender_supplier:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_supplier, 0);

-- 供应商协同采购系统 / 其他 / 投标开标记录（srm_tender_bid）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '投标开标记录', '/supplier_procurement/other/srm_tender_bid/list', 'srm_tender_bid/index', 'supplier_procurement_srm_tender_bid:list', 2, 1, 1, 0);
SET @menu_srm_tender_bid = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_bid, '新增', NULL, NULL, 'supplier_procurement_srm_tender_bid:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_bid, '修改', NULL, NULL, 'supplier_procurement_srm_tender_bid:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_bid, '删除', NULL, NULL, 'supplier_procurement_srm_tender_bid:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_bid, 0);

-- 供应商协同采购系统 / 其他 / 评标记录（srm_tender_evaluation）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评标记录', '/supplier_procurement/other/srm_tender_evaluation/list', 'srm_tender_evaluation/index', 'supplier_procurement_srm_tender_evaluation:list', 2, 1, 1, 0);
SET @menu_srm_tender_evaluation = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_evaluation, '新增', NULL, NULL, 'supplier_procurement_srm_tender_evaluation:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_evaluation, '修改', NULL, NULL, 'supplier_procurement_srm_tender_evaluation:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_evaluation, '删除', NULL, NULL, 'supplier_procurement_srm_tender_evaluation:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_evaluation, 0);

-- 供应商协同采购系统 / 其他 / 中标通知（srm_tender_award）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '中标通知', '/supplier_procurement/other/srm_tender_award/list', 'srm_tender_award/index', 'supplier_procurement_srm_tender_award:list', 2, 1, 1, 0);
SET @menu_srm_tender_award = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_award, '新增', NULL, NULL, 'supplier_procurement_srm_tender_award:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_award, '修改', NULL, NULL, 'supplier_procurement_srm_tender_award:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_award, '删除', NULL, NULL, 'supplier_procurement_srm_tender_award:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_award, 0);

-- 供应商协同采购系统 / 其他 / 招标公告（srm_tender_notice）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '招标公告', '/supplier_procurement/other/srm_tender_notice/list', 'srm_tender_notice/index', 'supplier_procurement_srm_tender_notice:list', 2, 1, 1, 0);
SET @menu_srm_tender_notice = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_notice, '新增', NULL, NULL, 'supplier_procurement_srm_tender_notice:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_notice, '修改', NULL, NULL, 'supplier_procurement_srm_tender_notice:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_notice, '删除', NULL, NULL, 'supplier_procurement_srm_tender_notice:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_notice, 0);

-- 供应商协同采购系统 / 其他 / 招标文件（srm_tender_document）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '招标文件', '/supplier_procurement/other/srm_tender_document/list', 'srm_tender_document/index', 'supplier_procurement_srm_tender_document:list', 2, 1, 1, 0);
SET @menu_srm_tender_document = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_document, '新增', NULL, NULL, 'supplier_procurement_srm_tender_document:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_document, '修改', NULL, NULL, 'supplier_procurement_srm_tender_document:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_document, '删除', NULL, NULL, 'supplier_procurement_srm_tender_document:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_document, 0);

-- 供应商协同采购系统 / 其他 / 投标保证金（srm_tender_deposit）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '投标保证金', '/supplier_procurement/other/srm_tender_deposit/list', 'srm_tender_deposit/index', 'supplier_procurement_srm_tender_deposit:list', 2, 1, 1, 0);
SET @menu_srm_tender_deposit = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_deposit, '新增', NULL, NULL, 'supplier_procurement_srm_tender_deposit:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_deposit, '修改', NULL, NULL, 'supplier_procurement_srm_tender_deposit:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_deposit, '删除', NULL, NULL, 'supplier_procurement_srm_tender_deposit:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_deposit, 0);

-- 供应商协同采购系统 / 其他 / 招标答疑（srm_tender_question）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '招标答疑', '/supplier_procurement/other/srm_tender_question/list', 'srm_tender_question/index', 'supplier_procurement_srm_tender_question:list', 2, 1, 1, 0);
SET @menu_srm_tender_question = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_question, '新增', NULL, NULL, 'supplier_procurement_srm_tender_question:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_question, '修改', NULL, NULL, 'supplier_procurement_srm_tender_question:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_question, '删除', NULL, NULL, 'supplier_procurement_srm_tender_question:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_question, 0);

-- 供应商协同采购系统 / 其他 / 评标专家（srm_tender_expert）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评标专家', '/supplier_procurement/other/srm_tender_expert/list', 'srm_tender_expert/index', 'supplier_procurement_srm_tender_expert:list', 2, 1, 1, 0);
SET @menu_srm_tender_expert = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_expert, '新增', NULL, NULL, 'supplier_procurement_srm_tender_expert:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_expert, '修改', NULL, NULL, 'supplier_procurement_srm_tender_expert:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_expert, '删除', NULL, NULL, 'supplier_procurement_srm_tender_expert:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_expert, 0);

-- 供应商协同采购系统 / 出库管理 / 专家抽取记录（srm_tender_expert_pick）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_outbound, '专家抽取记录', '/supplier_procurement/outbound/srm_tender_expert_pick/list', 'srm_tender_expert_pick/index', 'supplier_procurement_srm_tender_expert_pick:list', 2, 1, 1, 0);
SET @menu_srm_tender_expert_pick = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_expert_pick, '新增', NULL, NULL, 'supplier_procurement_srm_tender_expert_pick:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_expert_pick, '修改', NULL, NULL, 'supplier_procurement_srm_tender_expert_pick:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_expert_pick, '删除', NULL, NULL, 'supplier_procurement_srm_tender_expert_pick:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_expert_pick, 0);

-- 供应商协同采购系统 / 其他 / 招标监督记录（srm_tender_supervise）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '招标监督记录', '/supplier_procurement/other/srm_tender_supervise/list', 'srm_tender_supervise/index', 'supplier_procurement_srm_tender_supervise:list', 2, 1, 1, 0);
SET @menu_srm_tender_supervise = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_supervise, '新增', NULL, NULL, 'supplier_procurement_srm_tender_supervise:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_supervise, '修改', NULL, NULL, 'supplier_procurement_srm_tender_supervise:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_supervise, '删除', NULL, NULL, 'supplier_procurement_srm_tender_supervise:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_supervise, 0);

-- 供应商协同采购系统 / 其他 / 招标归档（srm_tender_archive）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '招标归档', '/supplier_procurement/other/srm_tender_archive/list', 'srm_tender_archive/index', 'supplier_procurement_srm_tender_archive:list', 2, 1, 1, 0);
SET @menu_srm_tender_archive = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_archive, '新增', NULL, NULL, 'supplier_procurement_srm_tender_archive:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_archive, '修改', NULL, NULL, 'supplier_procurement_srm_tender_archive:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_tender_archive, '删除', NULL, NULL, 'supplier_procurement_srm_tender_archive:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_tender_archive, 0);

-- 供应商协同采购系统 / 订单管理 / 采购订单（srm_purchase_order）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '采购订单', '/supplier_procurement/order/srm_purchase_order/list', 'srm_purchase_order/index', 'supplier_procurement_srm_purchase_order:list', 2, 1, 1, 0);
SET @menu_srm_purchase_order = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_purchase_order, '新增', NULL, NULL, 'supplier_procurement_srm_purchase_order:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_purchase_order, '修改', NULL, NULL, 'supplier_procurement_srm_purchase_order:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_purchase_order, '删除', NULL, NULL, 'supplier_procurement_srm_purchase_order:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_purchase_order, 0);

-- 供应商协同采购系统 / 订单管理 / 订单明细（srm_order_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '订单明细', '/supplier_procurement/order/srm_order_item/list', 'srm_order_item/index', 'supplier_procurement_srm_order_item:list', 2, 1, 1, 0);
SET @menu_srm_order_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_item, '新增', NULL, NULL, 'supplier_procurement_srm_order_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_item, '修改', NULL, NULL, 'supplier_procurement_srm_order_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_item, '删除', NULL, NULL, 'supplier_procurement_srm_order_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_order_item, 0);

-- 供应商协同采购系统 / 订单管理 / 订单变更记录（srm_order_change）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '订单变更记录', '/supplier_procurement/order/srm_order_change/list', 'srm_order_change/index', 'supplier_procurement_srm_order_change:list', 2, 1, 1, 0);
SET @menu_srm_order_change = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_change, '新增', NULL, NULL, 'supplier_procurement_srm_order_change:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_change, '修改', NULL, NULL, 'supplier_procurement_srm_order_change:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_change, '删除', NULL, NULL, 'supplier_procurement_srm_order_change:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_order_change, 0);

-- 供应商协同采购系统 / 其他 / 交货排程（srm_delivery_plan）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '交货排程', '/supplier_procurement/other/srm_delivery_plan/list', 'srm_delivery_plan/index', 'supplier_procurement_srm_delivery_plan:list', 2, 1, 1, 0);
SET @menu_srm_delivery_plan = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_plan, '新增', NULL, NULL, 'supplier_procurement_srm_delivery_plan:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_plan, '修改', NULL, NULL, 'supplier_procurement_srm_delivery_plan:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_plan, '删除', NULL, NULL, 'supplier_procurement_srm_delivery_plan:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_delivery_plan, 0);

-- 供应商协同采购系统 / 出库管理 / 发货通知单（srm_shipment_note）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_outbound, '发货通知单', '/supplier_procurement/outbound/srm_shipment_note/list', 'srm_shipment_note/index', 'supplier_procurement_srm_shipment_note:list', 2, 1, 1, 0);
SET @menu_srm_shipment_note = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_note, '新增', NULL, NULL, 'supplier_procurement_srm_shipment_note:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_note, '修改', NULL, NULL, 'supplier_procurement_srm_shipment_note:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_note, '删除', NULL, NULL, 'supplier_procurement_srm_shipment_note:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_shipment_note, 0);

-- 供应商协同采购系统 / 出库管理 / 发货明细（srm_shipment_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_outbound, '发货明细', '/supplier_procurement/outbound/srm_shipment_item/list', 'srm_shipment_item/index', 'supplier_procurement_srm_shipment_item:list', 2, 1, 1, 0);
SET @menu_srm_shipment_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_item, '新增', NULL, NULL, 'supplier_procurement_srm_shipment_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_item, '修改', NULL, NULL, 'supplier_procurement_srm_shipment_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_item, '删除', NULL, NULL, 'supplier_procurement_srm_shipment_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_shipment_item, 0);

-- 供应商协同采购系统 / 系统管理 / 物流跟踪（srm_logistics_track）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '物流跟踪', '/supplier_procurement/system/srm_logistics_track/list', 'srm_logistics_track/index', 'supplier_procurement_srm_logistics_track:list', 2, 1, 1, 0);
SET @menu_srm_logistics_track = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_logistics_track, '新增', NULL, NULL, 'supplier_procurement_srm_logistics_track:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_logistics_track, '修改', NULL, NULL, 'supplier_procurement_srm_logistics_track:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_logistics_track, '删除', NULL, NULL, 'supplier_procurement_srm_logistics_track:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_logistics_track, 0);

-- 供应商协同采购系统 / 订单管理 / 订单审批（srm_order_approval）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '订单审批', '/supplier_procurement/order/srm_order_approval/list', 'srm_order_approval/index', 'supplier_procurement_srm_order_approval:list', 2, 1, 1, 0);
SET @menu_srm_order_approval = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_approval, '新增', NULL, NULL, 'supplier_procurement_srm_order_approval:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_approval, '修改', NULL, NULL, 'supplier_procurement_srm_order_approval:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_approval, '删除', NULL, NULL, 'supplier_procurement_srm_order_approval:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_order_approval, 0);

-- 供应商协同采购系统 / 订单管理 / 订单价格调整（srm_order_price_adjust）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '订单价格调整', '/supplier_procurement/order/srm_order_price_adjust/list', 'srm_order_price_adjust/index', 'supplier_procurement_srm_order_price_adjust:list', 2, 1, 1, 0);
SET @menu_srm_order_price_adjust = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_price_adjust, '新增', NULL, NULL, 'supplier_procurement_srm_order_price_adjust:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_price_adjust, '修改', NULL, NULL, 'supplier_procurement_srm_order_price_adjust:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_price_adjust, '删除', NULL, NULL, 'supplier_procurement_srm_order_price_adjust:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_order_price_adjust, 0);

-- 供应商协同采购系统 / 订单管理 / 一揽子订单释放（srm_blanket_release）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '一揽子订单释放', '/supplier_procurement/order/srm_blanket_release/list', 'srm_blanket_release/index', 'supplier_procurement_srm_blanket_release:list', 2, 1, 1, 0);
SET @menu_srm_blanket_release = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_blanket_release, '新增', NULL, NULL, 'supplier_procurement_srm_blanket_release:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_blanket_release, '修改', NULL, NULL, 'supplier_procurement_srm_blanket_release:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_blanket_release, '删除', NULL, NULL, 'supplier_procurement_srm_blanket_release:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_blanket_release, 0);

-- 供应商协同采购系统 / 订单管理 / 订单打印记录（srm_order_print）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '订单打印记录', '/supplier_procurement/order/srm_order_print/list', 'srm_order_print/index', 'supplier_procurement_srm_order_print:list', 2, 1, 1, 0);
SET @menu_srm_order_print = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_print, '新增', NULL, NULL, 'supplier_procurement_srm_order_print:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_print, '修改', NULL, NULL, 'supplier_procurement_srm_order_print:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_print, '删除', NULL, NULL, 'supplier_procurement_srm_order_print:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_order_print, 0);

-- 供应商协同采购系统 / 其他 / 交期催货（srm_delivery_reminder）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '交期催货', '/supplier_procurement/other/srm_delivery_reminder/list', 'srm_delivery_reminder/index', 'supplier_procurement_srm_delivery_reminder:list', 2, 1, 1, 0);
SET @menu_srm_delivery_reminder = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_reminder, '新增', NULL, NULL, 'supplier_procurement_srm_delivery_reminder:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_reminder, '修改', NULL, NULL, 'supplier_procurement_srm_delivery_reminder:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_reminder, '删除', NULL, NULL, 'supplier_procurement_srm_delivery_reminder:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_delivery_reminder, 0);

-- 供应商协同采购系统 / 订单管理 / 订单接收确认（srm_order_accept_confirm）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '订单接收确认', '/supplier_procurement/order/srm_order_accept_confirm/list', 'srm_order_accept_confirm/index', 'supplier_procurement_srm_order_accept_confirm:list', 2, 1, 1, 0);
SET @menu_srm_order_accept_confirm = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_accept_confirm, '新增', NULL, NULL, 'supplier_procurement_srm_order_accept_confirm:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_accept_confirm, '修改', NULL, NULL, 'supplier_procurement_srm_order_accept_confirm:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_accept_confirm, '删除', NULL, NULL, 'supplier_procurement_srm_order_accept_confirm:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_order_accept_confirm, 0);

-- 供应商协同采购系统 / 其他 / 装箱清单（srm_shipment_packing）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '装箱清单', '/supplier_procurement/other/srm_shipment_packing/list', 'srm_shipment_packing/index', 'supplier_procurement_srm_shipment_packing:list', 2, 1, 1, 0);
SET @menu_srm_shipment_packing = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_packing, '新增', NULL, NULL, 'supplier_procurement_srm_shipment_packing:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_packing, '修改', NULL, NULL, 'supplier_procurement_srm_shipment_packing:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_packing, '删除', NULL, NULL, 'supplier_procurement_srm_shipment_packing:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_shipment_packing, 0);

-- 供应商协同采购系统 / 其他 / 物流轨迹明细（srm_shipment_track_event）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '物流轨迹明细', '/supplier_procurement/other/srm_shipment_track_event/list', 'srm_shipment_track_event/index', 'supplier_procurement_srm_shipment_track_event:list', 2, 1, 1, 0);
SET @menu_srm_shipment_track_event = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_track_event, '新增', NULL, NULL, 'supplier_procurement_srm_shipment_track_event:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_track_event, '修改', NULL, NULL, 'supplier_procurement_srm_shipment_track_event:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_shipment_track_event, '删除', NULL, NULL, 'supplier_procurement_srm_shipment_track_event:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_shipment_track_event, 0);

-- 供应商协同采购系统 / 产品管理 / 订单物料分配（srm_order_allocation）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '订单物料分配', '/supplier_procurement/product/srm_order_allocation/list', 'srm_order_allocation/index', 'supplier_procurement_srm_order_allocation:list', 2, 1, 1, 0);
SET @menu_srm_order_allocation = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_allocation, '新增', NULL, NULL, 'supplier_procurement_srm_order_allocation:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_allocation, '修改', NULL, NULL, 'supplier_procurement_srm_order_allocation:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_order_allocation, '删除', NULL, NULL, 'supplier_procurement_srm_order_allocation:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_order_allocation, 0);

-- 供应商协同采购系统 / 入库管理 / 到货通知（srm_arrival_notice）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_inbound, '到货通知', '/supplier_procurement/inbound/srm_arrival_notice/list', 'srm_arrival_notice/index', 'supplier_procurement_srm_arrival_notice:list', 2, 1, 1, 0);
SET @menu_srm_arrival_notice = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_arrival_notice, '新增', NULL, NULL, 'supplier_procurement_srm_arrival_notice:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_arrival_notice, '修改', NULL, NULL, 'supplier_procurement_srm_arrival_notice:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_arrival_notice, '删除', NULL, NULL, 'supplier_procurement_srm_arrival_notice:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_arrival_notice, 0);

-- 供应商协同采购系统 / 入库管理 / 收货单（srm_receipt）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_inbound, '收货单', '/supplier_procurement/inbound/srm_receipt/list', 'srm_receipt/index', 'supplier_procurement_srm_receipt:list', 2, 1, 1, 0);
SET @menu_srm_receipt = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt, '新增', NULL, NULL, 'supplier_procurement_srm_receipt:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt, '修改', NULL, NULL, 'supplier_procurement_srm_receipt:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt, '删除', NULL, NULL, 'supplier_procurement_srm_receipt:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_receipt, 0);

-- 供应商协同采购系统 / 入库管理 / 收货明细（srm_receipt_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_inbound, '收货明细', '/supplier_procurement/inbound/srm_receipt_item/list', 'srm_receipt_item/index', 'supplier_procurement_srm_receipt_item:list', 2, 1, 1, 0);
SET @menu_srm_receipt_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt_item, '新增', NULL, NULL, 'supplier_procurement_srm_receipt_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt_item, '修改', NULL, NULL, 'supplier_procurement_srm_receipt_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt_item, '删除', NULL, NULL, 'supplier_procurement_srm_receipt_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_receipt_item, 0);

-- 供应商协同采购系统 / 其他 / 来料检验单（srm_inspection）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '来料检验单', '/supplier_procurement/other/srm_inspection/list', 'srm_inspection/index', 'supplier_procurement_srm_inspection:list', 2, 1, 1, 0);
SET @menu_srm_inspection = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection, '新增', NULL, NULL, 'supplier_procurement_srm_inspection:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection, '修改', NULL, NULL, 'supplier_procurement_srm_inspection:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection, '删除', NULL, NULL, 'supplier_procurement_srm_inspection:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_inspection, 0);

-- 供应商协同采购系统 / 其他 / 检验项目明细（srm_inspection_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '检验项目明细', '/supplier_procurement/other/srm_inspection_item/list', 'srm_inspection_item/index', 'supplier_procurement_srm_inspection_item:list', 2, 1, 1, 0);
SET @menu_srm_inspection_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_item, '新增', NULL, NULL, 'supplier_procurement_srm_inspection_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_item, '修改', NULL, NULL, 'supplier_procurement_srm_inspection_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_item, '删除', NULL, NULL, 'supplier_procurement_srm_inspection_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_inspection_item, 0);

-- 供应商协同采购系统 / 其他 / 不合格处置单（srm_defect_handling）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '不合格处置单', '/supplier_procurement/other/srm_defect_handling/list', 'srm_defect_handling/index', 'supplier_procurement_srm_defect_handling:list', 2, 1, 1, 0);
SET @menu_srm_defect_handling = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_defect_handling, '新增', NULL, NULL, 'supplier_procurement_srm_defect_handling:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_defect_handling, '修改', NULL, NULL, 'supplier_procurement_srm_defect_handling:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_defect_handling, '删除', NULL, NULL, 'supplier_procurement_srm_defect_handling:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_defect_handling, 0);

-- 供应商协同采购系统 / 入库管理 / 上架入库记录（srm_receipt_shelf）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_inbound, '上架入库记录', '/supplier_procurement/inbound/srm_receipt_shelf/list', 'srm_receipt_shelf/index', 'supplier_procurement_srm_receipt_shelf:list', 2, 1, 1, 0);
SET @menu_srm_receipt_shelf = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt_shelf, '新增', NULL, NULL, 'supplier_procurement_srm_receipt_shelf:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt_shelf, '修改', NULL, NULL, 'supplier_procurement_srm_receipt_shelf:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt_shelf, '删除', NULL, NULL, 'supplier_procurement_srm_receipt_shelf:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_receipt_shelf, 0);

-- 供应商协同采购系统 / 订单管理 / 退货单（srm_return_order）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '退货单', '/supplier_procurement/order/srm_return_order/list', 'srm_return_order/index', 'supplier_procurement_srm_return_order:list', 2, 1, 1, 0);
SET @menu_srm_return_order = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_return_order, '新增', NULL, NULL, 'supplier_procurement_srm_return_order:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_return_order, '修改', NULL, NULL, 'supplier_procurement_srm_return_order:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_return_order, '删除', NULL, NULL, 'supplier_procurement_srm_return_order:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_return_order, 0);

-- 供应商协同采购系统 / 入库管理 / 收货差异（srm_receipt_dispute）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_inbound, '收货差异', '/supplier_procurement/inbound/srm_receipt_dispute/list', 'srm_receipt_dispute/index', 'supplier_procurement_srm_receipt_dispute:list', 2, 1, 1, 0);
SET @menu_srm_receipt_dispute = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt_dispute, '新增', NULL, NULL, 'supplier_procurement_srm_receipt_dispute:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt_dispute, '修改', NULL, NULL, 'supplier_procurement_srm_receipt_dispute:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_receipt_dispute, '删除', NULL, NULL, 'supplier_procurement_srm_receipt_dispute:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_receipt_dispute, 0);

-- 供应商协同采购系统 / 其他 / 检验标准（srm_inspection_standard）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '检验标准', '/supplier_procurement/other/srm_inspection_standard/list', 'srm_inspection_standard/index', 'supplier_procurement_srm_inspection_standard:list', 2, 1, 1, 0);
SET @menu_srm_inspection_standard = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_standard, '新增', NULL, NULL, 'supplier_procurement_srm_inspection_standard:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_standard, '修改', NULL, NULL, 'supplier_procurement_srm_inspection_standard:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_standard, '删除', NULL, NULL, 'supplier_procurement_srm_inspection_standard:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_inspection_standard, 0);

-- 供应商协同采购系统 / 其他 / 抽样记录（srm_inspection_sample）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '抽样记录', '/supplier_procurement/other/srm_inspection_sample/list', 'srm_inspection_sample/index', 'supplier_procurement_srm_inspection_sample:list', 2, 1, 1, 0);
SET @menu_srm_inspection_sample = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_sample, '新增', NULL, NULL, 'supplier_procurement_srm_inspection_sample:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_sample, '修改', NULL, NULL, 'supplier_procurement_srm_inspection_sample:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_sample, '删除', NULL, NULL, 'supplier_procurement_srm_inspection_sample:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_inspection_sample, 0);

-- 供应商协同采购系统 / 其他 / 检测设备（srm_inspection_equipment）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '检测设备', '/supplier_procurement/other/srm_inspection_equipment/list', 'srm_inspection_equipment/index', 'supplier_procurement_srm_inspection_equipment:list', 2, 1, 1, 0);
SET @menu_srm_inspection_equipment = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_equipment, '新增', NULL, NULL, 'supplier_procurement_srm_inspection_equipment:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_equipment, '修改', NULL, NULL, 'supplier_procurement_srm_inspection_equipment:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_inspection_equipment, '删除', NULL, NULL, 'supplier_procurement_srm_inspection_equipment:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_inspection_equipment, 0);

-- 供应商协同采购系统 / 其他 / 隔离处置（srm_quarantine）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '隔离处置', '/supplier_procurement/other/srm_quarantine/list', 'srm_quarantine/index', 'supplier_procurement_srm_quarantine:list', 2, 1, 1, 0);
SET @menu_srm_quarantine = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quarantine, '新增', NULL, NULL, 'supplier_procurement_srm_quarantine:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quarantine, '修改', NULL, NULL, 'supplier_procurement_srm_quarantine:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quarantine, '删除', NULL, NULL, 'supplier_procurement_srm_quarantine:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quarantine, 0);

-- 供应商协同采购系统 / 其他 / 质量问题登记（srm_quality_issue）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '质量问题登记', '/supplier_procurement/other/srm_quality_issue/list', 'srm_quality_issue/index', 'supplier_procurement_srm_quality_issue:list', 2, 1, 1, 0);
SET @menu_srm_quality_issue = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_issue, '新增', NULL, NULL, 'supplier_procurement_srm_quality_issue:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_issue, '修改', NULL, NULL, 'supplier_procurement_srm_quality_issue:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_issue, '删除', NULL, NULL, 'supplier_procurement_srm_quality_issue:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_issue, 0);

-- 供应商协同采购系统 / 其他 / 纠正措施单（srm_corrective_action）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '纠正措施单', '/supplier_procurement/other/srm_corrective_action/list', 'srm_corrective_action/index', 'supplier_procurement_srm_corrective_action:list', 2, 1, 1, 0);
SET @menu_srm_corrective_action = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_corrective_action, '新增', NULL, NULL, 'supplier_procurement_srm_corrective_action:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_corrective_action, '修改', NULL, NULL, 'supplier_procurement_srm_corrective_action:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_corrective_action, '删除', NULL, NULL, 'supplier_procurement_srm_corrective_action:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_corrective_action, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商质量审核（srm_quality_audit）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商质量审核', '/supplier_procurement/customer/srm_quality_audit/list', 'srm_quality_audit/index', 'supplier_procurement_srm_quality_audit:list', 2, 1, 1, 0);
SET @menu_srm_quality_audit = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_audit, '新增', NULL, NULL, 'supplier_procurement_srm_quality_audit:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_audit, '修改', NULL, NULL, 'supplier_procurement_srm_quality_audit:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_audit, '删除', NULL, NULL, 'supplier_procurement_srm_quality_audit:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_audit, 0);

-- 供应商协同采购系统 / 其他 / 质量索赔单（srm_quality_claim）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '质量索赔单', '/supplier_procurement/other/srm_quality_claim/list', 'srm_quality_claim/index', 'supplier_procurement_srm_quality_claim:list', 2, 1, 1, 0);
SET @menu_srm_quality_claim = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_claim, '新增', NULL, NULL, 'supplier_procurement_srm_quality_claim:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_claim, '修改', NULL, NULL, 'supplier_procurement_srm_quality_claim:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_claim, '删除', NULL, NULL, 'supplier_procurement_srm_quality_claim:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_claim, 0);

-- 供应商协同采购系统 / 其他 / 质量审核不符合项（srm_quality_audit_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '质量审核不符合项', '/supplier_procurement/other/srm_quality_audit_item/list', 'srm_quality_audit_item/index', 'supplier_procurement_srm_quality_audit_item:list', 2, 1, 1, 0);
SET @menu_srm_quality_audit_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_audit_item, '新增', NULL, NULL, 'supplier_procurement_srm_quality_audit_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_audit_item, '修改', NULL, NULL, 'supplier_procurement_srm_quality_audit_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_audit_item, '删除', NULL, NULL, 'supplier_procurement_srm_quality_audit_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_audit_item, 0);

-- 供应商协同采购系统 / 其他 / 索赔明细（srm_quality_claim_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '索赔明细', '/supplier_procurement/other/srm_quality_claim_item/list', 'srm_quality_claim_item/index', 'supplier_procurement_srm_quality_claim_item:list', 2, 1, 1, 0);
SET @menu_srm_quality_claim_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_claim_item, '新增', NULL, NULL, 'supplier_procurement_srm_quality_claim_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_claim_item, '修改', NULL, NULL, 'supplier_procurement_srm_quality_claim_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_claim_item, '删除', NULL, NULL, 'supplier_procurement_srm_quality_claim_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_claim_item, 0);

-- 供应商协同采购系统 / 其他 / 质量例会（srm_quality_meeting）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '质量例会', '/supplier_procurement/other/srm_quality_meeting/list', 'srm_quality_meeting/index', 'supplier_procurement_srm_quality_meeting:list', 2, 1, 1, 0);
SET @menu_srm_quality_meeting = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_meeting, '新增', NULL, NULL, 'supplier_procurement_srm_quality_meeting:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_meeting, '修改', NULL, NULL, 'supplier_procurement_srm_quality_meeting:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_meeting, '删除', NULL, NULL, 'supplier_procurement_srm_quality_meeting:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_meeting, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商质量月报（srm_quality_report）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商质量月报', '/supplier_procurement/customer/srm_quality_report/list', 'srm_quality_report/index', 'supplier_procurement_srm_quality_report:list', 2, 1, 1, 0);
SET @menu_srm_quality_report = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_report, '新增', NULL, NULL, 'supplier_procurement_srm_quality_report:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_report, '修改', NULL, NULL, 'supplier_procurement_srm_quality_report:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_report, '删除', NULL, NULL, 'supplier_procurement_srm_quality_report:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_report, 0);

-- 供应商协同采购系统 / 其他 / 质量追溯（srm_quality_trace）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '质量追溯', '/supplier_procurement/other/srm_quality_trace/list', 'srm_quality_trace/index', 'supplier_procurement_srm_quality_trace:list', 2, 1, 1, 0);
SET @menu_srm_quality_trace = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_trace, '新增', NULL, NULL, 'supplier_procurement_srm_quality_trace:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_trace, '修改', NULL, NULL, 'supplier_procurement_srm_quality_trace:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_trace, '删除', NULL, NULL, 'supplier_procurement_srm_quality_trace:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_trace, 0);

-- 供应商协同采购系统 / 客户管理 / 质量评分规则（srm_supplier_score_rule）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '质量评分规则', '/supplier_procurement/customer/srm_supplier_score_rule/list', 'srm_supplier_score_rule/index', 'supplier_procurement_srm_supplier_score_rule:list', 2, 1, 1, 0);
SET @menu_srm_supplier_score_rule = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_score_rule, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_score_rule:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_score_rule, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_score_rule:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_score_rule, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_score_rule:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_score_rule, 0);

-- 供应商协同采购系统 / 其他 / 质量通报（srm_quality_notice）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '质量通报', '/supplier_procurement/other/srm_quality_notice/list', 'srm_quality_notice/index', 'supplier_procurement_srm_quality_notice:list', 2, 1, 1, 0);
SET @menu_srm_quality_notice = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_notice, '新增', NULL, NULL, 'supplier_procurement_srm_quality_notice:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_notice, '修改', NULL, NULL, 'supplier_procurement_srm_quality_notice:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_notice, '删除', NULL, NULL, 'supplier_procurement_srm_quality_notice:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_notice, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商质量培训（srm_quality_training）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商质量培训', '/supplier_procurement/customer/srm_quality_training/list', 'srm_quality_training/index', 'supplier_procurement_srm_quality_training:list', 2, 1, 1, 0);
SET @menu_srm_quality_training = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_training, '新增', NULL, NULL, 'supplier_procurement_srm_quality_training:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_training, '修改', NULL, NULL, 'supplier_procurement_srm_quality_training:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_training, '删除', NULL, NULL, 'supplier_procurement_srm_quality_training:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_training, 0);

-- 供应商协同采购系统 / 其他 / 采购合同（srm_contract）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购合同', '/supplier_procurement/other/srm_contract/list', 'srm_contract/index', 'supplier_procurement_srm_contract:list', 2, 1, 1, 0);
SET @menu_srm_contract = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract, '新增', NULL, NULL, 'supplier_procurement_srm_contract:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract, '修改', NULL, NULL, 'supplier_procurement_srm_contract:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract, '删除', NULL, NULL, 'supplier_procurement_srm_contract:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract, 0);

-- 供应商协同采购系统 / 其他 / 合同明细（srm_contract_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合同明细', '/supplier_procurement/other/srm_contract_item/list', 'srm_contract_item/index', 'supplier_procurement_srm_contract_item:list', 2, 1, 1, 0);
SET @menu_srm_contract_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_item, '新增', NULL, NULL, 'supplier_procurement_srm_contract_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_item, '修改', NULL, NULL, 'supplier_procurement_srm_contract_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_item, '删除', NULL, NULL, 'supplier_procurement_srm_contract_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_item, 0);

-- 供应商协同采购系统 / 计费管理 / 合同付款计划（srm_contract_payment_plan）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '合同付款计划', '/supplier_procurement/charge/srm_contract_payment_plan/list', 'srm_contract_payment_plan/index', 'supplier_procurement_srm_contract_payment_plan:list', 2, 1, 1, 0);
SET @menu_srm_contract_payment_plan = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_payment_plan, '新增', NULL, NULL, 'supplier_procurement_srm_contract_payment_plan:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_payment_plan, '修改', NULL, NULL, 'supplier_procurement_srm_contract_payment_plan:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_payment_plan, '删除', NULL, NULL, 'supplier_procurement_srm_contract_payment_plan:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_payment_plan, 0);

-- 供应商协同采购系统 / 其他 / 合同变更（srm_contract_change）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合同变更', '/supplier_procurement/other/srm_contract_change/list', 'srm_contract_change/index', 'supplier_procurement_srm_contract_change:list', 2, 1, 1, 0);
SET @menu_srm_contract_change = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_change, '新增', NULL, NULL, 'supplier_procurement_srm_contract_change:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_change, '修改', NULL, NULL, 'supplier_procurement_srm_contract_change:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_change, '删除', NULL, NULL, 'supplier_procurement_srm_contract_change:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_change, 0);

-- 供应商协同采购系统 / 其他 / 合同履约评价（srm_contract_performance）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合同履约评价', '/supplier_procurement/other/srm_contract_performance/list', 'srm_contract_performance/index', 'supplier_procurement_srm_contract_performance:list', 2, 1, 1, 0);
SET @menu_srm_contract_performance = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_performance, '新增', NULL, NULL, 'supplier_procurement_srm_contract_performance:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_performance, '修改', NULL, NULL, 'supplier_procurement_srm_contract_performance:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_performance, '删除', NULL, NULL, 'supplier_procurement_srm_contract_performance:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_performance, 0);

-- 供应商协同采购系统 / 其他 / 框架协议（srm_framework_agreement）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '框架协议', '/supplier_procurement/other/srm_framework_agreement/list', 'srm_framework_agreement/index', 'supplier_procurement_srm_framework_agreement:list', 2, 1, 1, 0);
SET @menu_srm_framework_agreement = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_framework_agreement, '新增', NULL, NULL, 'supplier_procurement_srm_framework_agreement:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_framework_agreement, '修改', NULL, NULL, 'supplier_procurement_srm_framework_agreement:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_framework_agreement, '删除', NULL, NULL, 'supplier_procurement_srm_framework_agreement:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_framework_agreement, 0);

-- 供应商协同采购系统 / 计费管理 / 框架协议价格（srm_agreement_price）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '框架协议价格', '/supplier_procurement/charge/srm_agreement_price/list', 'srm_agreement_price/index', 'supplier_procurement_srm_agreement_price:list', 2, 1, 1, 0);
SET @menu_srm_agreement_price = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_agreement_price, '新增', NULL, NULL, 'supplier_procurement_srm_agreement_price:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_agreement_price, '修改', NULL, NULL, 'supplier_procurement_srm_agreement_price:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_agreement_price, '删除', NULL, NULL, 'supplier_procurement_srm_agreement_price:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_agreement_price, 0);

-- 供应商协同采购系统 / 流程管理 / 合同审批（srm_contract_approval）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '合同审批', '/supplier_procurement/flow/srm_contract_approval/list', 'srm_contract_approval/index', 'supplier_procurement_srm_contract_approval:list', 2, 1, 1, 0);
SET @menu_srm_contract_approval = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_approval, '新增', NULL, NULL, 'supplier_procurement_srm_contract_approval:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_approval, '修改', NULL, NULL, 'supplier_procurement_srm_contract_approval:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_approval, '删除', NULL, NULL, 'supplier_procurement_srm_contract_approval:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_approval, 0);

-- 供应商协同采购系统 / 其他 / 合同归档（srm_contract_archive）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合同归档', '/supplier_procurement/other/srm_contract_archive/list', 'srm_contract_archive/index', 'supplier_procurement_srm_contract_archive:list', 2, 1, 1, 0);
SET @menu_srm_contract_archive = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_archive, '新增', NULL, NULL, 'supplier_procurement_srm_contract_archive:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_archive, '修改', NULL, NULL, 'supplier_procurement_srm_contract_archive:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_archive, '删除', NULL, NULL, 'supplier_procurement_srm_contract_archive:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_archive, 0);

-- 供应商协同采购系统 / 其他 / 合同模板（srm_contract_template）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合同模板', '/supplier_procurement/other/srm_contract_template/list', 'srm_contract_template/index', 'supplier_procurement_srm_contract_template:list', 2, 1, 1, 0);
SET @menu_srm_contract_template = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_template, '新增', NULL, NULL, 'supplier_procurement_srm_contract_template:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_template, '修改', NULL, NULL, 'supplier_procurement_srm_contract_template:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_template, '删除', NULL, NULL, 'supplier_procurement_srm_contract_template:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_template, 0);

-- 供应商协同采购系统 / 其他 / 合同到期提醒（srm_contract_remind）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合同到期提醒', '/supplier_procurement/other/srm_contract_remind/list', 'srm_contract_remind/index', 'supplier_procurement_srm_contract_remind:list', 2, 1, 1, 0);
SET @menu_srm_contract_remind = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_remind, '新增', NULL, NULL, 'supplier_procurement_srm_contract_remind:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_remind, '修改', NULL, NULL, 'supplier_procurement_srm_contract_remind:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_remind, '删除', NULL, NULL, 'supplier_procurement_srm_contract_remind:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_remind, 0);

-- 供应商协同采购系统 / 其他 / 履约担保（srm_contract_guarantee）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '履约担保', '/supplier_procurement/other/srm_contract_guarantee/list', 'srm_contract_guarantee/index', 'supplier_procurement_srm_contract_guarantee:list', 2, 1, 1, 0);
SET @menu_srm_contract_guarantee = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_guarantee, '新增', NULL, NULL, 'supplier_procurement_srm_contract_guarantee:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_guarantee, '修改', NULL, NULL, 'supplier_procurement_srm_contract_guarantee:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_guarantee, '删除', NULL, NULL, 'supplier_procurement_srm_contract_guarantee:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_guarantee, 0);

-- 供应商协同采购系统 / 其他 / 合同条款（srm_contract_term）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合同条款', '/supplier_procurement/other/srm_contract_term/list', 'srm_contract_term/index', 'supplier_procurement_srm_contract_term:list', 2, 1, 1, 0);
SET @menu_srm_contract_term = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_term, '新增', NULL, NULL, 'supplier_procurement_srm_contract_term:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_term, '修改', NULL, NULL, 'supplier_procurement_srm_contract_term:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_term, '删除', NULL, NULL, 'supplier_procurement_srm_contract_term:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_term, 0);

-- 供应商协同采购系统 / 其他 / 合同补充协议（srm_contract_supplement）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合同补充协议', '/supplier_procurement/other/srm_contract_supplement/list', 'srm_contract_supplement/index', 'supplier_procurement_srm_contract_supplement:list', 2, 1, 1, 0);
SET @menu_srm_contract_supplement = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_supplement, '新增', NULL, NULL, 'supplier_procurement_srm_contract_supplement:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_supplement, '修改', NULL, NULL, 'supplier_procurement_srm_contract_supplement:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_contract_supplement, '删除', NULL, NULL, 'supplier_procurement_srm_contract_supplement:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_contract_supplement, 0);

-- 供应商协同采购系统 / 其他 / 采购发票（srm_invoice）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购发票', '/supplier_procurement/other/srm_invoice/list', 'srm_invoice/index', 'supplier_procurement_srm_invoice:list', 2, 1, 1, 0);
SET @menu_srm_invoice = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_invoice, '新增', NULL, NULL, 'supplier_procurement_srm_invoice:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_invoice, '修改', NULL, NULL, 'supplier_procurement_srm_invoice:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_invoice, '删除', NULL, NULL, 'supplier_procurement_srm_invoice:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_invoice, 0);

-- 供应商协同采购系统 / 其他 / 发票明细（srm_invoice_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '发票明细', '/supplier_procurement/other/srm_invoice_item/list', 'srm_invoice_item/index', 'supplier_procurement_srm_invoice_item:list', 2, 1, 1, 0);
SET @menu_srm_invoice_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_invoice_item, '新增', NULL, NULL, 'supplier_procurement_srm_invoice_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_invoice_item, '修改', NULL, NULL, 'supplier_procurement_srm_invoice_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_invoice_item, '删除', NULL, NULL, 'supplier_procurement_srm_invoice_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_invoice_item, 0);

-- 供应商协同采购系统 / 计费管理 / 付款申请（srm_payment）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '付款申请', '/supplier_procurement/charge/srm_payment/list', 'srm_payment/index', 'supplier_procurement_srm_payment:list', 2, 1, 1, 0);
SET @menu_srm_payment = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment, '新增', NULL, NULL, 'supplier_procurement_srm_payment:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment, '修改', NULL, NULL, 'supplier_procurement_srm_payment:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment, '删除', NULL, NULL, 'supplier_procurement_srm_payment:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_payment, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商对账单（srm_settlement）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商对账单', '/supplier_procurement/customer/srm_settlement/list', 'srm_settlement/index', 'supplier_procurement_srm_settlement:list', 2, 1, 1, 0);
SET @menu_srm_settlement = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_settlement, '新增', NULL, NULL, 'supplier_procurement_srm_settlement:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_settlement, '修改', NULL, NULL, 'supplier_procurement_srm_settlement:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_settlement, '删除', NULL, NULL, 'supplier_procurement_srm_settlement:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_settlement, 0);

-- 供应商协同采购系统 / 计费管理 / 对账明细（srm_settlement_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '对账明细', '/supplier_procurement/charge/srm_settlement_item/list', 'srm_settlement_item/index', 'supplier_procurement_srm_settlement_item:list', 2, 1, 1, 0);
SET @menu_srm_settlement_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_settlement_item, '新增', NULL, NULL, 'supplier_procurement_srm_settlement_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_settlement_item, '修改', NULL, NULL, 'supplier_procurement_srm_settlement_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_settlement_item, '删除', NULL, NULL, 'supplier_procurement_srm_settlement_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_settlement_item, 0);

-- 供应商协同采购系统 / 其他 / 应付账款台账（srm_account_payable）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '应付账款台账', '/supplier_procurement/other/srm_account_payable/list', 'srm_account_payable/index', 'supplier_procurement_srm_account_payable:list', 2, 1, 1, 0);
SET @menu_srm_account_payable = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_account_payable, '新增', NULL, NULL, 'supplier_procurement_srm_account_payable:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_account_payable, '修改', NULL, NULL, 'supplier_procurement_srm_account_payable:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_account_payable, '删除', NULL, NULL, 'supplier_procurement_srm_account_payable:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_account_payable, 0);

-- 供应商协同采购系统 / 其他 / 扣款单（srm_deduction）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '扣款单', '/supplier_procurement/other/srm_deduction/list', 'srm_deduction/index', 'supplier_procurement_srm_deduction:list', 2, 1, 1, 0);
SET @menu_srm_deduction = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_deduction, '新增', NULL, NULL, 'supplier_procurement_srm_deduction:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_deduction, '修改', NULL, NULL, 'supplier_procurement_srm_deduction:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_deduction, '删除', NULL, NULL, 'supplier_procurement_srm_deduction:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_deduction, 0);

-- 供应商协同采购系统 / 计费管理 / 预付款（srm_prepayment）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '预付款', '/supplier_procurement/charge/srm_prepayment/list', 'srm_prepayment/index', 'supplier_procurement_srm_prepayment:list', 2, 1, 1, 0);
SET @menu_srm_prepayment = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_prepayment, '新增', NULL, NULL, 'supplier_procurement_srm_prepayment:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_prepayment, '修改', NULL, NULL, 'supplier_procurement_srm_prepayment:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_prepayment, '删除', NULL, NULL, 'supplier_procurement_srm_prepayment:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_prepayment, 0);

-- 供应商协同采购系统 / 流程管理 / 付款审批（srm_payment_approval）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '付款审批', '/supplier_procurement/flow/srm_payment_approval/list', 'srm_payment_approval/index', 'supplier_procurement_srm_payment_approval:list', 2, 1, 1, 0);
SET @menu_srm_payment_approval = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment_approval, '新增', NULL, NULL, 'supplier_procurement_srm_payment_approval:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment_approval, '修改', NULL, NULL, 'supplier_procurement_srm_payment_approval:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment_approval, '删除', NULL, NULL, 'supplier_procurement_srm_payment_approval:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_payment_approval, 0);

-- 供应商协同采购系统 / 其他 / 发票认证（srm_invoice_verify）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '发票认证', '/supplier_procurement/other/srm_invoice_verify/list', 'srm_invoice_verify/index', 'supplier_procurement_srm_invoice_verify:list', 2, 1, 1, 0);
SET @menu_srm_invoice_verify = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_invoice_verify, '新增', NULL, NULL, 'supplier_procurement_srm_invoice_verify:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_invoice_verify, '修改', NULL, NULL, 'supplier_procurement_srm_invoice_verify:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_invoice_verify, '删除', NULL, NULL, 'supplier_procurement_srm_invoice_verify:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_invoice_verify, 0);

-- 供应商协同采购系统 / 其他 / 对账差异处理（srm_reconciliation_diff）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '对账差异处理', '/supplier_procurement/other/srm_reconciliation_diff/list', 'srm_reconciliation_diff/index', 'supplier_procurement_srm_reconciliation_diff:list', 2, 1, 1, 0);
SET @menu_srm_reconciliation_diff = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_reconciliation_diff, '新增', NULL, NULL, 'supplier_procurement_srm_reconciliation_diff:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_reconciliation_diff, '修改', NULL, NULL, 'supplier_procurement_srm_reconciliation_diff:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_reconciliation_diff, '删除', NULL, NULL, 'supplier_procurement_srm_reconciliation_diff:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_reconciliation_diff, 0);

-- 供应商协同采购系统 / 产品管理 / 付款批次（srm_payment_batch）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '付款批次', '/supplier_procurement/product/srm_payment_batch/list', 'srm_payment_batch/index', 'supplier_procurement_srm_payment_batch:list', 2, 1, 1, 0);
SET @menu_srm_payment_batch = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment_batch, '新增', NULL, NULL, 'supplier_procurement_srm_payment_batch:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment_batch, '修改', NULL, NULL, 'supplier_procurement_srm_payment_batch:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_payment_batch, '删除', NULL, NULL, 'supplier_procurement_srm_payment_batch:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_payment_batch, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商往来余额（srm_supplier_balance）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商往来余额', '/supplier_procurement/customer/srm_supplier_balance/list', 'srm_supplier_balance/index', 'supplier_procurement_srm_supplier_balance:list', 2, 1, 1, 0);
SET @menu_srm_supplier_balance = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_balance, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_balance:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_balance, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_balance:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_balance, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_balance:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_balance, 0);

-- 供应商协同采购系统 / 其他 / 采购方付款账户（srm_bank_account）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购方付款账户', '/supplier_procurement/other/srm_bank_account/list', 'srm_bank_account/index', 'supplier_procurement_srm_bank_account:list', 2, 1, 1, 0);
SET @menu_srm_bank_account = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_bank_account, '新增', NULL, NULL, 'supplier_procurement_srm_bank_account:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_bank_account, '修改', NULL, NULL, 'supplier_procurement_srm_bank_account:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_bank_account, '删除', NULL, NULL, 'supplier_procurement_srm_bank_account:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_bank_account, 0);

-- 供应商协同采购系统 / 其他 / 门户账号（srm_portal_account）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '门户账号', '/supplier_procurement/other/srm_portal_account/list', 'srm_portal_account/index', 'supplier_procurement_srm_portal_account:list', 2, 1, 1, 0);
SET @menu_srm_portal_account = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_account, '新增', NULL, NULL, 'supplier_procurement_srm_portal_account:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_account, '修改', NULL, NULL, 'supplier_procurement_srm_portal_account:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_account, '删除', NULL, NULL, 'supplier_procurement_srm_portal_account:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_portal_account, 0);

-- 供应商协同采购系统 / 其他 / 协同消息（srm_collab_message）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '协同消息', '/supplier_procurement/other/srm_collab_message/list', 'srm_collab_message/index', 'supplier_procurement_srm_collab_message:list', 2, 1, 1, 0);
SET @menu_srm_collab_message = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_collab_message, '新增', NULL, NULL, 'supplier_procurement_srm_collab_message:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_collab_message, '修改', NULL, NULL, 'supplier_procurement_srm_collab_message:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_collab_message, '删除', NULL, NULL, 'supplier_procurement_srm_collab_message:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_collab_message, 0);

-- 供应商协同采购系统 / 其他 / 交货承诺（srm_delivery_commitment）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '交货承诺', '/supplier_procurement/other/srm_delivery_commitment/list', 'srm_delivery_commitment/index', 'supplier_procurement_srm_delivery_commitment:list', 2, 1, 1, 0);
SET @menu_srm_delivery_commitment = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_commitment, '新增', NULL, NULL, 'supplier_procurement_srm_delivery_commitment:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_commitment, '修改', NULL, NULL, 'supplier_procurement_srm_delivery_commitment:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_commitment, '删除', NULL, NULL, 'supplier_procurement_srm_delivery_commitment:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_delivery_commitment, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商反馈（srm_portal_feedback）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商反馈', '/supplier_procurement/customer/srm_portal_feedback/list', 'srm_portal_feedback/index', 'supplier_procurement_srm_portal_feedback:list', 2, 1, 1, 0);
SET @menu_srm_portal_feedback = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_feedback, '新增', NULL, NULL, 'supplier_procurement_srm_portal_feedback:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_feedback, '修改', NULL, NULL, 'supplier_procurement_srm_portal_feedback:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_feedback, '删除', NULL, NULL, 'supplier_procurement_srm_portal_feedback:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_portal_feedback, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商满意度（srm_supplier_satisfaction）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商满意度', '/supplier_procurement/customer/srm_supplier_satisfaction/list', 'srm_supplier_satisfaction/index', 'supplier_procurement_srm_supplier_satisfaction:list', 2, 1, 1, 0);
SET @menu_srm_supplier_satisfaction = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_satisfaction, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_satisfaction:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_satisfaction, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_satisfaction:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_satisfaction, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_satisfaction:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_satisfaction, 0);

-- 供应商协同采购系统 / 系统管理 / 门户登录日志（srm_portal_login_log）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '门户登录日志', '/supplier_procurement/system/srm_portal_login_log/list', 'srm_portal_login_log/index', 'supplier_procurement_srm_portal_login_log:list', 2, 1, 1, 0);
SET @menu_srm_portal_login_log = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_login_log, '新增', NULL, NULL, 'supplier_procurement_srm_portal_login_log:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_login_log, '修改', NULL, NULL, 'supplier_procurement_srm_portal_login_log:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_login_log, '删除', NULL, NULL, 'supplier_procurement_srm_portal_login_log:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_portal_login_log, 0);

-- 供应商协同采购系统 / 其他 / 门户公告（srm_portal_announcement）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '门户公告', '/supplier_procurement/other/srm_portal_announcement/list', 'srm_portal_announcement/index', 'supplier_procurement_srm_portal_announcement:list', 2, 1, 1, 0);
SET @menu_srm_portal_announcement = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_announcement, '新增', NULL, NULL, 'supplier_procurement_srm_portal_announcement:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_announcement, '修改', NULL, NULL, 'supplier_procurement_srm_portal_announcement:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_announcement, '删除', NULL, NULL, 'supplier_procurement_srm_portal_announcement:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_portal_announcement, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商待办（srm_portal_task）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商待办', '/supplier_procurement/customer/srm_portal_task/list', 'srm_portal_task/index', 'supplier_procurement_srm_portal_task:list', 2, 1, 1, 0);
SET @menu_srm_portal_task = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_task, '新增', NULL, NULL, 'supplier_procurement_srm_portal_task:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_task, '修改', NULL, NULL, 'supplier_procurement_srm_portal_task:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_task, '删除', NULL, NULL, 'supplier_procurement_srm_portal_task:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_portal_task, 0);

-- 供应商协同采购系统 / 其他 / 满意度问卷（srm_portal_questionnaire）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '满意度问卷', '/supplier_procurement/other/srm_portal_questionnaire/list', 'srm_portal_questionnaire/index', 'supplier_procurement_srm_portal_questionnaire:list', 2, 1, 1, 0);
SET @menu_srm_portal_questionnaire = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_questionnaire, '新增', NULL, NULL, 'supplier_procurement_srm_portal_questionnaire:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_questionnaire, '修改', NULL, NULL, 'supplier_procurement_srm_portal_questionnaire:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_questionnaire, '删除', NULL, NULL, 'supplier_procurement_srm_portal_questionnaire:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_portal_questionnaire, 0);

-- 供应商协同采购系统 / 其他 / 问卷题目（srm_portal_questionnaire_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '问卷题目', '/supplier_procurement/other/srm_portal_questionnaire_item/list', 'srm_portal_questionnaire_item/index', 'supplier_procurement_srm_portal_questionnaire_item:list', 2, 1, 1, 0);
SET @menu_srm_portal_questionnaire_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_questionnaire_item, '新增', NULL, NULL, 'supplier_procurement_srm_portal_questionnaire_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_questionnaire_item, '修改', NULL, NULL, 'supplier_procurement_srm_portal_questionnaire_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_questionnaire_item, '删除', NULL, NULL, 'supplier_procurement_srm_portal_questionnaire_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_portal_questionnaire_item, 0);

-- 供应商协同采购系统 / 其他 / 问卷答卷（srm_portal_survey_answer）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '问卷答卷', '/supplier_procurement/other/srm_portal_survey_answer/list', 'srm_portal_survey_answer/index', 'supplier_procurement_srm_portal_survey_answer:list', 2, 1, 1, 0);
SET @menu_srm_portal_survey_answer = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_survey_answer, '新增', NULL, NULL, 'supplier_procurement_srm_portal_survey_answer:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_survey_answer, '修改', NULL, NULL, 'supplier_procurement_srm_portal_survey_answer:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_portal_survey_answer, '删除', NULL, NULL, 'supplier_procurement_srm_portal_survey_answer:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_portal_survey_answer, 0);

-- 供应商协同采购系统 / 其他 / 协同催办（srm_collab_reminder）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '协同催办', '/supplier_procurement/other/srm_collab_reminder/list', 'srm_collab_reminder/index', 'supplier_procurement_srm_collab_reminder:list', 2, 1, 1, 0);
SET @menu_srm_collab_reminder = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_collab_reminder, '新增', NULL, NULL, 'supplier_procurement_srm_collab_reminder:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_collab_reminder, '修改', NULL, NULL, 'supplier_procurement_srm_collab_reminder:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_collab_reminder, '删除', NULL, NULL, 'supplier_procurement_srm_collab_reminder:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_collab_reminder, 0);

-- 供应商协同采购系统 / 其他 / 采购合规制度（srm_compliance_policy）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购合规制度', '/supplier_procurement/other/srm_compliance_policy/list', 'srm_compliance_policy/index', 'supplier_procurement_srm_compliance_policy:list', 2, 1, 1, 0);
SET @menu_srm_compliance_policy = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_compliance_policy, '新增', NULL, NULL, 'supplier_procurement_srm_compliance_policy:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_compliance_policy, '修改', NULL, NULL, 'supplier_procurement_srm_compliance_policy:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_compliance_policy, '删除', NULL, NULL, 'supplier_procurement_srm_compliance_policy:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_compliance_policy, 0);

-- 供应商协同采购系统 / 其他 / 合规检查（srm_compliance_check）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合规检查', '/supplier_procurement/other/srm_compliance_check/list', 'srm_compliance_check/index', 'supplier_procurement_srm_compliance_check:list', 2, 1, 1, 0);
SET @menu_srm_compliance_check = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_compliance_check, '新增', NULL, NULL, 'supplier_procurement_srm_compliance_check:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_compliance_check, '修改', NULL, NULL, 'supplier_procurement_srm_compliance_check:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_compliance_check, '删除', NULL, NULL, 'supplier_procurement_srm_compliance_check:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_compliance_check, 0);

-- 供应商协同采购系统 / 其他 / 合规问题整改（srm_compliance_issue）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合规问题整改', '/supplier_procurement/other/srm_compliance_issue/list', 'srm_compliance_issue/index', 'supplier_procurement_srm_compliance_issue:list', 2, 1, 1, 0);
SET @menu_srm_compliance_issue = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_compliance_issue, '新增', NULL, NULL, 'supplier_procurement_srm_compliance_issue:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_compliance_issue, '修改', NULL, NULL, 'supplier_procurement_srm_compliance_issue:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_compliance_issue, '删除', NULL, NULL, 'supplier_procurement_srm_compliance_issue:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_compliance_issue, 0);

-- 供应商协同采购系统 / 其他 / 采购风险登记册（srm_risk_register）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购风险登记册', '/supplier_procurement/other/srm_risk_register/list', 'srm_risk_register/index', 'supplier_procurement_srm_risk_register:list', 2, 1, 1, 0);
SET @menu_srm_risk_register = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_risk_register, '新增', NULL, NULL, 'supplier_procurement_srm_risk_register:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_risk_register, '修改', NULL, NULL, 'supplier_procurement_srm_risk_register:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_risk_register, '删除', NULL, NULL, 'supplier_procurement_srm_risk_register:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_risk_register, 0);

-- 供应商协同采购系统 / 其他 / 风险预警（srm_risk_alert）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '风险预警', '/supplier_procurement/other/srm_risk_alert/list', 'srm_risk_alert/index', 'supplier_procurement_srm_risk_alert:list', 2, 1, 1, 0);
SET @menu_srm_risk_alert = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_risk_alert, '新增', NULL, NULL, 'supplier_procurement_srm_risk_alert:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_risk_alert, '修改', NULL, NULL, 'supplier_procurement_srm_risk_alert:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_risk_alert, '删除', NULL, NULL, 'supplier_procurement_srm_risk_alert:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_risk_alert, 0);

-- 供应商协同采购系统 / 其他 / 风险事件登记（srm_risk_event）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '风险事件登记', '/supplier_procurement/other/srm_risk_event/list', 'srm_risk_event/index', 'supplier_procurement_srm_risk_event:list', 2, 1, 1, 0);
SET @menu_srm_risk_event = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_risk_event, '新增', NULL, NULL, 'supplier_procurement_srm_risk_event:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_risk_event, '修改', NULL, NULL, 'supplier_procurement_srm_risk_event:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_risk_event, '删除', NULL, NULL, 'supplier_procurement_srm_risk_event:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_risk_event, 0);

-- 供应商协同采购系统 / 其他 / 利益冲突申报（srm_conflict_interest）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '利益冲突申报', '/supplier_procurement/other/srm_conflict_interest/list', 'srm_conflict_interest/index', 'supplier_procurement_srm_conflict_interest:list', 2, 1, 1, 0);
SET @menu_srm_conflict_interest = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_conflict_interest, '新增', NULL, NULL, 'supplier_procurement_srm_conflict_interest:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_conflict_interest, '修改', NULL, NULL, 'supplier_procurement_srm_conflict_interest:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_conflict_interest, '删除', NULL, NULL, 'supplier_procurement_srm_conflict_interest:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_conflict_interest, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商回避名单（srm_supplier_avoid）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商回避名单', '/supplier_procurement/customer/srm_supplier_avoid/list', 'srm_supplier_avoid/index', 'supplier_procurement_srm_supplier_avoid:list', 2, 1, 1, 0);
SET @menu_srm_supplier_avoid = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_avoid, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_avoid:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_avoid, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_avoid:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_avoid, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_avoid:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_avoid, 0);

-- 供应商协同采购系统 / 其他 / 采购内部审计（srm_internal_audit）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购内部审计', '/supplier_procurement/other/srm_internal_audit/list', 'srm_internal_audit/index', 'supplier_procurement_srm_internal_audit:list', 2, 1, 1, 0);
SET @menu_srm_internal_audit = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_internal_audit, '新增', NULL, NULL, 'supplier_procurement_srm_internal_audit:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_internal_audit, '修改', NULL, NULL, 'supplier_procurement_srm_internal_audit:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_internal_audit, '删除', NULL, NULL, 'supplier_procurement_srm_internal_audit:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_internal_audit, 0);

-- 供应商协同采购系统 / 其他 / 采购举报投诉（srm_complaint_report）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购举报投诉', '/supplier_procurement/other/srm_complaint_report/list', 'srm_complaint_report/index', 'supplier_procurement_srm_complaint_report:list', 2, 1, 1, 0);
SET @menu_srm_complaint_report = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_complaint_report, '新增', NULL, NULL, 'supplier_procurement_srm_complaint_report:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_complaint_report, '修改', NULL, NULL, 'supplier_procurement_srm_complaint_report:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_complaint_report, '删除', NULL, NULL, 'supplier_procurement_srm_complaint_report:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_complaint_report, 0);

-- 供应商协同采购系统 / 其他 / 采购KPI快照（srm_kpi_snapshot）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购KPI快照', '/supplier_procurement/other/srm_kpi_snapshot/list', 'srm_kpi_snapshot/index', 'supplier_procurement_srm_kpi_snapshot:list', 2, 1, 1, 0);
SET @menu_srm_kpi_snapshot = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_kpi_snapshot, '新增', NULL, NULL, 'supplier_procurement_srm_kpi_snapshot:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_kpi_snapshot, '修改', NULL, NULL, 'supplier_procurement_srm_kpi_snapshot:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_kpi_snapshot, '删除', NULL, NULL, 'supplier_procurement_srm_kpi_snapshot:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_kpi_snapshot, 0);

-- 供应商协同采购系统 / 其他 / 采购支出分析（srm_spend_analysis）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购支出分析', '/supplier_procurement/other/srm_spend_analysis/list', 'srm_spend_analysis/index', 'supplier_procurement_srm_spend_analysis:list', 2, 1, 1, 0);
SET @menu_srm_spend_analysis = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_spend_analysis, '新增', NULL, NULL, 'supplier_procurement_srm_spend_analysis:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_spend_analysis, '修改', NULL, NULL, 'supplier_procurement_srm_spend_analysis:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_spend_analysis, '删除', NULL, NULL, 'supplier_procurement_srm_spend_analysis:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_spend_analysis, 0);

-- 供应商协同采购系统 / 计费管理 / 采购价格走势（srm_price_trend）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '采购价格走势', '/supplier_procurement/charge/srm_price_trend/list', 'srm_price_trend/index', 'supplier_procurement_srm_price_trend:list', 2, 1, 1, 0);
SET @menu_srm_price_trend = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_trend, '新增', NULL, NULL, 'supplier_procurement_srm_price_trend:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_trend, '修改', NULL, NULL, 'supplier_procurement_srm_price_trend:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_price_trend, '删除', NULL, NULL, 'supplier_procurement_srm_price_trend:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_price_trend, 0);

-- 供应商协同采购系统 / 客户管理 / 供应商排名快照（srm_supplier_rank_snapshot）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '供应商排名快照', '/supplier_procurement/customer/srm_supplier_rank_snapshot/list', 'srm_supplier_rank_snapshot/index', 'supplier_procurement_srm_supplier_rank_snapshot:list', 2, 1, 1, 0);
SET @menu_srm_supplier_rank_snapshot = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_rank_snapshot, '新增', NULL, NULL, 'supplier_procurement_srm_supplier_rank_snapshot:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_rank_snapshot, '修改', NULL, NULL, 'supplier_procurement_srm_supplier_rank_snapshot:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_supplier_rank_snapshot, '删除', NULL, NULL, 'supplier_procurement_srm_supplier_rank_snapshot:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_supplier_rank_snapshot, 0);

-- 供应商协同采购系统 / 其他 / 采购降本分析（srm_saving_analysis）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购降本分析', '/supplier_procurement/other/srm_saving_analysis/list', 'srm_saving_analysis/index', 'supplier_procurement_srm_saving_analysis:list', 2, 1, 1, 0);
SET @menu_srm_saving_analysis = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_saving_analysis, '新增', NULL, NULL, 'supplier_procurement_srm_saving_analysis:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_saving_analysis, '修改', NULL, NULL, 'supplier_procurement_srm_saving_analysis:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_saving_analysis, '删除', NULL, NULL, 'supplier_procurement_srm_saving_analysis:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_saving_analysis, 0);

-- 供应商协同采购系统 / 其他 / 交付达成分析（srm_delivery_analysis）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '交付达成分析', '/supplier_procurement/other/srm_delivery_analysis/list', 'srm_delivery_analysis/index', 'supplier_procurement_srm_delivery_analysis:list', 2, 1, 1, 0);
SET @menu_srm_delivery_analysis = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_analysis, '新增', NULL, NULL, 'supplier_procurement_srm_delivery_analysis:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_analysis, '修改', NULL, NULL, 'supplier_procurement_srm_delivery_analysis:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_delivery_analysis, '删除', NULL, NULL, 'supplier_procurement_srm_delivery_analysis:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_delivery_analysis, 0);

-- 供应商协同采购系统 / 其他 / 采购质量分析（srm_quality_analysis）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购质量分析', '/supplier_procurement/other/srm_quality_analysis/list', 'srm_quality_analysis/index', 'supplier_procurement_srm_quality_analysis:list', 2, 1, 1, 0);
SET @menu_srm_quality_analysis = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_analysis, '新增', NULL, NULL, 'supplier_procurement_srm_quality_analysis:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_analysis, '修改', NULL, NULL, 'supplier_procurement_srm_quality_analysis:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_quality_analysis, '删除', NULL, NULL, 'supplier_procurement_srm_quality_analysis:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_quality_analysis, 0);

-- 供应商协同采购系统 / 其他 / 采购周期分析（srm_lead_time_analysis）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '采购周期分析', '/supplier_procurement/other/srm_lead_time_analysis/list', 'srm_lead_time_analysis/index', 'supplier_procurement_srm_lead_time_analysis:list', 2, 1, 1, 0);
SET @menu_srm_lead_time_analysis = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_lead_time_analysis, '新增', NULL, NULL, 'supplier_procurement_srm_lead_time_analysis:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_lead_time_analysis, '修改', NULL, NULL, 'supplier_procurement_srm_lead_time_analysis:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_lead_time_analysis, '删除', NULL, NULL, 'supplier_procurement_srm_lead_time_analysis:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_lead_time_analysis, 0);

-- 供应商协同采购系统 / 库存管理 / 库存周转分析（srm_stock_analysis）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_stock, '库存周转分析', '/supplier_procurement/stock/srm_stock_analysis/list', 'srm_stock_analysis/index', 'supplier_procurement_srm_stock_analysis:list', 2, 1, 1, 0);
SET @menu_srm_stock_analysis = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_stock_analysis, '新增', NULL, NULL, 'supplier_procurement_srm_stock_analysis:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_stock_analysis, '修改', NULL, NULL, 'supplier_procurement_srm_stock_analysis:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_stock_analysis, '删除', NULL, NULL, 'supplier_procurement_srm_stock_analysis:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_stock_analysis, 0);

-- 供应商协同采购系统 / 其他 / 报表配置（srm_report_config）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '报表配置', '/supplier_procurement/other/srm_report_config/list', 'srm_report_config/index', 'supplier_procurement_srm_report_config:list', 2, 1, 1, 0);
SET @menu_srm_report_config = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_report_config, '新增', NULL, NULL, 'supplier_procurement_srm_report_config:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_report_config, '修改', NULL, NULL, 'supplier_procurement_srm_report_config:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_srm_report_config, '删除', NULL, NULL, 'supplier_procurement_srm_report_config:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_srm_report_config, 0);

COMMIT;
