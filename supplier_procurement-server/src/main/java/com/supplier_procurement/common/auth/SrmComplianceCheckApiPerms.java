package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmComplianceCheck 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_compliance_check:*）。
 */
@Component
public class SrmComplianceCheckApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_compliance_check/page", "supplier_procurement_srm_compliance_check:list");
        m.put("GET /srm_compliance_check/tree", "supplier_procurement_srm_compliance_check:list");
        m.put("GET /srm_compliance_check/options", "supplier_procurement_srm_compliance_check:list");
        m.put("GET /srm_compliance_check/bind-values", "supplier_procurement_srm_compliance_check:list");
        m.put("GET /srm_compliance_check/{id}", "supplier_procurement_srm_compliance_check:list");
        m.put("GET /srm_compliance_check/{id}/with-children", "supplier_procurement_srm_compliance_check:list");
        m.put("POST /srm_compliance_check/export", "supplier_procurement_srm_compliance_check:list");
        m.put("GET /srm_compliance_check/import-template", "supplier_procurement_srm_compliance_check:list");
        m.put("GET /srm_compliance_check/import/failed", "supplier_procurement_srm_compliance_check:list");
        m.put("POST /srm_compliance_check", "supplier_procurement_srm_compliance_check:add");
        m.put("PUT /srm_compliance_check", "supplier_procurement_srm_compliance_check:edit");
        m.put("POST /srm_compliance_check/import", "supplier_procurement_srm_compliance_check:add");
        m.put("POST /srm_compliance_check/save-with-children", "supplier_procurement_srm_compliance_check:edit");
        m.put("DELETE /srm_compliance_check/{id}", "supplier_procurement_srm_compliance_check:remove");
        return m;
    }
}
