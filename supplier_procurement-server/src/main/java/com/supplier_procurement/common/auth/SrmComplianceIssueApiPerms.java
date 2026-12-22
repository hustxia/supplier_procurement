package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmComplianceIssue 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_compliance_issue:*）。
 */
@Component
public class SrmComplianceIssueApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_compliance_issue/page", "supplier_procurement_srm_compliance_issue:list");
        m.put("GET /srm_compliance_issue/tree", "supplier_procurement_srm_compliance_issue:list");
        m.put("GET /srm_compliance_issue/options", "supplier_procurement_srm_compliance_issue:list");
        m.put("GET /srm_compliance_issue/bind-values", "supplier_procurement_srm_compliance_issue:list");
        m.put("GET /srm_compliance_issue/{id}", "supplier_procurement_srm_compliance_issue:list");
        m.put("GET /srm_compliance_issue/{id}/with-children", "supplier_procurement_srm_compliance_issue:list");
        m.put("POST /srm_compliance_issue/export", "supplier_procurement_srm_compliance_issue:list");
        m.put("GET /srm_compliance_issue/import-template", "supplier_procurement_srm_compliance_issue:list");
        m.put("GET /srm_compliance_issue/import/failed", "supplier_procurement_srm_compliance_issue:list");
        m.put("POST /srm_compliance_issue", "supplier_procurement_srm_compliance_issue:add");
        m.put("PUT /srm_compliance_issue", "supplier_procurement_srm_compliance_issue:edit");
        m.put("POST /srm_compliance_issue/import", "supplier_procurement_srm_compliance_issue:add");
        m.put("POST /srm_compliance_issue/save-with-children", "supplier_procurement_srm_compliance_issue:edit");
        m.put("DELETE /srm_compliance_issue/{id}", "supplier_procurement_srm_compliance_issue:remove");
        return m;
    }
}
