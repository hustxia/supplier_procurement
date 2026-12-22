package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQualityIssue 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quality_issue:*）。
 */
@Component
public class SrmQualityIssueApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quality_issue/page", "supplier_procurement_srm_quality_issue:list");
        m.put("GET /srm_quality_issue/tree", "supplier_procurement_srm_quality_issue:list");
        m.put("GET /srm_quality_issue/options", "supplier_procurement_srm_quality_issue:list");
        m.put("GET /srm_quality_issue/bind-values", "supplier_procurement_srm_quality_issue:list");
        m.put("GET /srm_quality_issue/{id}", "supplier_procurement_srm_quality_issue:list");
        m.put("GET /srm_quality_issue/{id}/with-children", "supplier_procurement_srm_quality_issue:list");
        m.put("POST /srm_quality_issue/export", "supplier_procurement_srm_quality_issue:list");
        m.put("GET /srm_quality_issue/import-template", "supplier_procurement_srm_quality_issue:list");
        m.put("GET /srm_quality_issue/import/failed", "supplier_procurement_srm_quality_issue:list");
        m.put("POST /srm_quality_issue", "supplier_procurement_srm_quality_issue:add");
        m.put("PUT /srm_quality_issue", "supplier_procurement_srm_quality_issue:edit");
        m.put("POST /srm_quality_issue/import", "supplier_procurement_srm_quality_issue:add");
        m.put("POST /srm_quality_issue/save-with-children", "supplier_procurement_srm_quality_issue:edit");
        m.put("DELETE /srm_quality_issue/{id}", "supplier_procurement_srm_quality_issue:remove");
        return m;
    }
}
