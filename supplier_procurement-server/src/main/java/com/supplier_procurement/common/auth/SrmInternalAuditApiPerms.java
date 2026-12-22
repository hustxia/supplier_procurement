package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmInternalAudit 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_internal_audit:*）。
 */
@Component
public class SrmInternalAuditApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_internal_audit/page", "supplier_procurement_srm_internal_audit:list");
        m.put("GET /srm_internal_audit/tree", "supplier_procurement_srm_internal_audit:list");
        m.put("GET /srm_internal_audit/options", "supplier_procurement_srm_internal_audit:list");
        m.put("GET /srm_internal_audit/bind-values", "supplier_procurement_srm_internal_audit:list");
        m.put("GET /srm_internal_audit/{id}", "supplier_procurement_srm_internal_audit:list");
        m.put("GET /srm_internal_audit/{id}/with-children", "supplier_procurement_srm_internal_audit:list");
        m.put("POST /srm_internal_audit/export", "supplier_procurement_srm_internal_audit:list");
        m.put("GET /srm_internal_audit/import-template", "supplier_procurement_srm_internal_audit:list");
        m.put("GET /srm_internal_audit/import/failed", "supplier_procurement_srm_internal_audit:list");
        m.put("POST /srm_internal_audit", "supplier_procurement_srm_internal_audit:add");
        m.put("PUT /srm_internal_audit", "supplier_procurement_srm_internal_audit:edit");
        m.put("POST /srm_internal_audit/import", "supplier_procurement_srm_internal_audit:add");
        m.put("POST /srm_internal_audit/save-with-children", "supplier_procurement_srm_internal_audit:edit");
        m.put("DELETE /srm_internal_audit/{id}", "supplier_procurement_srm_internal_audit:remove");
        return m;
    }
}
