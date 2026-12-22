package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierAudit 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_audit:*）。
 */
@Component
public class SrmSupplierAuditApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_audit/page", "supplier_procurement_srm_supplier_audit:list");
        m.put("GET /srm_supplier_audit/tree", "supplier_procurement_srm_supplier_audit:list");
        m.put("GET /srm_supplier_audit/options", "supplier_procurement_srm_supplier_audit:list");
        m.put("GET /srm_supplier_audit/bind-values", "supplier_procurement_srm_supplier_audit:list");
        m.put("GET /srm_supplier_audit/{id}", "supplier_procurement_srm_supplier_audit:list");
        m.put("GET /srm_supplier_audit/{id}/with-children", "supplier_procurement_srm_supplier_audit:list");
        m.put("POST /srm_supplier_audit/export", "supplier_procurement_srm_supplier_audit:list");
        m.put("GET /srm_supplier_audit/import-template", "supplier_procurement_srm_supplier_audit:list");
        m.put("GET /srm_supplier_audit/import/failed", "supplier_procurement_srm_supplier_audit:list");
        m.put("POST /srm_supplier_audit", "supplier_procurement_srm_supplier_audit:add");
        m.put("PUT /srm_supplier_audit", "supplier_procurement_srm_supplier_audit:edit");
        m.put("POST /srm_supplier_audit/import", "supplier_procurement_srm_supplier_audit:add");
        m.put("POST /srm_supplier_audit/save-with-children", "supplier_procurement_srm_supplier_audit:edit");
        m.put("DELETE /srm_supplier_audit/{id}", "supplier_procurement_srm_supplier_audit:remove");
        return m;
    }
}
