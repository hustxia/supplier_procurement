package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmWarehouse 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_warehouse:*）。
 */
@Component
public class SrmWarehouseApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_warehouse/page", "supplier_procurement_srm_warehouse:list");
        m.put("GET /srm_warehouse/tree", "supplier_procurement_srm_warehouse:list");
        m.put("GET /srm_warehouse/options", "supplier_procurement_srm_warehouse:list");
        m.put("GET /srm_warehouse/bind-values", "supplier_procurement_srm_warehouse:list");
        m.put("GET /srm_warehouse/{id}", "supplier_procurement_srm_warehouse:list");
        m.put("GET /srm_warehouse/{id}/with-children", "supplier_procurement_srm_warehouse:list");
        m.put("POST /srm_warehouse/export", "supplier_procurement_srm_warehouse:list");
        m.put("GET /srm_warehouse/import-template", "supplier_procurement_srm_warehouse:list");
        m.put("GET /srm_warehouse/import/failed", "supplier_procurement_srm_warehouse:list");
        m.put("POST /srm_warehouse", "supplier_procurement_srm_warehouse:add");
        m.put("PUT /srm_warehouse", "supplier_procurement_srm_warehouse:edit");
        m.put("POST /srm_warehouse/import", "supplier_procurement_srm_warehouse:add");
        m.put("POST /srm_warehouse/save-with-children", "supplier_procurement_srm_warehouse:edit");
        m.put("DELETE /srm_warehouse/{id}", "supplier_procurement_srm_warehouse:remove");
        return m;
    }
}
