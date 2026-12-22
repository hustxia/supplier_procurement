package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierAvoid 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_avoid:*）。
 */
@Component
public class SrmSupplierAvoidApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_avoid/page", "supplier_procurement_srm_supplier_avoid:list");
        m.put("GET /srm_supplier_avoid/tree", "supplier_procurement_srm_supplier_avoid:list");
        m.put("GET /srm_supplier_avoid/options", "supplier_procurement_srm_supplier_avoid:list");
        m.put("GET /srm_supplier_avoid/bind-values", "supplier_procurement_srm_supplier_avoid:list");
        m.put("GET /srm_supplier_avoid/{id}", "supplier_procurement_srm_supplier_avoid:list");
        m.put("GET /srm_supplier_avoid/{id}/with-children", "supplier_procurement_srm_supplier_avoid:list");
        m.put("POST /srm_supplier_avoid/export", "supplier_procurement_srm_supplier_avoid:list");
        m.put("GET /srm_supplier_avoid/import-template", "supplier_procurement_srm_supplier_avoid:list");
        m.put("GET /srm_supplier_avoid/import/failed", "supplier_procurement_srm_supplier_avoid:list");
        m.put("POST /srm_supplier_avoid", "supplier_procurement_srm_supplier_avoid:add");
        m.put("PUT /srm_supplier_avoid", "supplier_procurement_srm_supplier_avoid:edit");
        m.put("POST /srm_supplier_avoid/import", "supplier_procurement_srm_supplier_avoid:add");
        m.put("POST /srm_supplier_avoid/save-with-children", "supplier_procurement_srm_supplier_avoid:edit");
        m.put("DELETE /srm_supplier_avoid/{id}", "supplier_procurement_srm_supplier_avoid:remove");
        return m;
    }
}
