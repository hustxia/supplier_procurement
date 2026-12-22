package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierSatisfaction 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_satisfaction:*）。
 */
@Component
public class SrmSupplierSatisfactionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_satisfaction/page", "supplier_procurement_srm_supplier_satisfaction:list");
        m.put("GET /srm_supplier_satisfaction/tree", "supplier_procurement_srm_supplier_satisfaction:list");
        m.put("GET /srm_supplier_satisfaction/options", "supplier_procurement_srm_supplier_satisfaction:list");
        m.put("GET /srm_supplier_satisfaction/bind-values", "supplier_procurement_srm_supplier_satisfaction:list");
        m.put("GET /srm_supplier_satisfaction/{id}", "supplier_procurement_srm_supplier_satisfaction:list");
        m.put("GET /srm_supplier_satisfaction/{id}/with-children", "supplier_procurement_srm_supplier_satisfaction:list");
        m.put("POST /srm_supplier_satisfaction/export", "supplier_procurement_srm_supplier_satisfaction:list");
        m.put("GET /srm_supplier_satisfaction/import-template", "supplier_procurement_srm_supplier_satisfaction:list");
        m.put("GET /srm_supplier_satisfaction/import/failed", "supplier_procurement_srm_supplier_satisfaction:list");
        m.put("POST /srm_supplier_satisfaction", "supplier_procurement_srm_supplier_satisfaction:add");
        m.put("PUT /srm_supplier_satisfaction", "supplier_procurement_srm_supplier_satisfaction:edit");
        m.put("POST /srm_supplier_satisfaction/import", "supplier_procurement_srm_supplier_satisfaction:add");
        m.put("POST /srm_supplier_satisfaction/save-with-children", "supplier_procurement_srm_supplier_satisfaction:edit");
        m.put("DELETE /srm_supplier_satisfaction/{id}", "supplier_procurement_srm_supplier_satisfaction:remove");
        return m;
    }
}
