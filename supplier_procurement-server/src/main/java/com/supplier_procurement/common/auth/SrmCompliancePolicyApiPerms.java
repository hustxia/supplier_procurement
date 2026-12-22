package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmCompliancePolicy 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_compliance_policy:*）。
 */
@Component
public class SrmCompliancePolicyApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_compliance_policy/page", "supplier_procurement_srm_compliance_policy:list");
        m.put("GET /srm_compliance_policy/tree", "supplier_procurement_srm_compliance_policy:list");
        m.put("GET /srm_compliance_policy/options", "supplier_procurement_srm_compliance_policy:list");
        m.put("GET /srm_compliance_policy/bind-values", "supplier_procurement_srm_compliance_policy:list");
        m.put("GET /srm_compliance_policy/{id}", "supplier_procurement_srm_compliance_policy:list");
        m.put("GET /srm_compliance_policy/{id}/with-children", "supplier_procurement_srm_compliance_policy:list");
        m.put("POST /srm_compliance_policy/export", "supplier_procurement_srm_compliance_policy:list");
        m.put("GET /srm_compliance_policy/import-template", "supplier_procurement_srm_compliance_policy:list");
        m.put("GET /srm_compliance_policy/import/failed", "supplier_procurement_srm_compliance_policy:list");
        m.put("POST /srm_compliance_policy", "supplier_procurement_srm_compliance_policy:add");
        m.put("PUT /srm_compliance_policy", "supplier_procurement_srm_compliance_policy:edit");
        m.put("POST /srm_compliance_policy/import", "supplier_procurement_srm_compliance_policy:add");
        m.put("POST /srm_compliance_policy/save-with-children", "supplier_procurement_srm_compliance_policy:edit");
        m.put("DELETE /srm_compliance_policy/{id}", "supplier_procurement_srm_compliance_policy:remove");
        return m;
    }
}
