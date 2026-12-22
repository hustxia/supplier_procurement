package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierRisk 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_risk:*）。
 */
@Component
public class SrmSupplierRiskApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_risk/page", "supplier_procurement_srm_supplier_risk:list");
        m.put("GET /srm_supplier_risk/tree", "supplier_procurement_srm_supplier_risk:list");
        m.put("GET /srm_supplier_risk/options", "supplier_procurement_srm_supplier_risk:list");
        m.put("GET /srm_supplier_risk/bind-values", "supplier_procurement_srm_supplier_risk:list");
        m.put("GET /srm_supplier_risk/{id}", "supplier_procurement_srm_supplier_risk:list");
        m.put("GET /srm_supplier_risk/{id}/with-children", "supplier_procurement_srm_supplier_risk:list");
        m.put("POST /srm_supplier_risk/export", "supplier_procurement_srm_supplier_risk:list");
        m.put("GET /srm_supplier_risk/import-template", "supplier_procurement_srm_supplier_risk:list");
        m.put("GET /srm_supplier_risk/import/failed", "supplier_procurement_srm_supplier_risk:list");
        m.put("POST /srm_supplier_risk", "supplier_procurement_srm_supplier_risk:add");
        m.put("PUT /srm_supplier_risk", "supplier_procurement_srm_supplier_risk:edit");
        m.put("POST /srm_supplier_risk/import", "supplier_procurement_srm_supplier_risk:add");
        m.put("POST /srm_supplier_risk/save-with-children", "supplier_procurement_srm_supplier_risk:edit");
        m.put("DELETE /srm_supplier_risk/{id}", "supplier_procurement_srm_supplier_risk:remove");
        return m;
    }
}
