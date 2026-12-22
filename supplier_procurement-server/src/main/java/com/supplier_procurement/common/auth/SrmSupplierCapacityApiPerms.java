package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierCapacity 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_capacity:*）。
 */
@Component
public class SrmSupplierCapacityApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_capacity/page", "supplier_procurement_srm_supplier_capacity:list");
        m.put("GET /srm_supplier_capacity/tree", "supplier_procurement_srm_supplier_capacity:list");
        m.put("GET /srm_supplier_capacity/options", "supplier_procurement_srm_supplier_capacity:list");
        m.put("GET /srm_supplier_capacity/bind-values", "supplier_procurement_srm_supplier_capacity:list");
        m.put("GET /srm_supplier_capacity/{id}", "supplier_procurement_srm_supplier_capacity:list");
        m.put("GET /srm_supplier_capacity/{id}/with-children", "supplier_procurement_srm_supplier_capacity:list");
        m.put("POST /srm_supplier_capacity/export", "supplier_procurement_srm_supplier_capacity:list");
        m.put("GET /srm_supplier_capacity/import-template", "supplier_procurement_srm_supplier_capacity:list");
        m.put("GET /srm_supplier_capacity/import/failed", "supplier_procurement_srm_supplier_capacity:list");
        m.put("POST /srm_supplier_capacity", "supplier_procurement_srm_supplier_capacity:add");
        m.put("PUT /srm_supplier_capacity", "supplier_procurement_srm_supplier_capacity:edit");
        m.put("POST /srm_supplier_capacity/import", "supplier_procurement_srm_supplier_capacity:add");
        m.put("POST /srm_supplier_capacity/save-with-children", "supplier_procurement_srm_supplier_capacity:edit");
        m.put("DELETE /srm_supplier_capacity/{id}", "supplier_procurement_srm_supplier_capacity:remove");
        return m;
    }
}
