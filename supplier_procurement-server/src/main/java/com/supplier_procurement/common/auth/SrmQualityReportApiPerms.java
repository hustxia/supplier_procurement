package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQualityReport 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quality_report:*）。
 */
@Component
public class SrmQualityReportApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quality_report/page", "supplier_procurement_srm_quality_report:list");
        m.put("GET /srm_quality_report/tree", "supplier_procurement_srm_quality_report:list");
        m.put("GET /srm_quality_report/options", "supplier_procurement_srm_quality_report:list");
        m.put("GET /srm_quality_report/bind-values", "supplier_procurement_srm_quality_report:list");
        m.put("GET /srm_quality_report/{id}", "supplier_procurement_srm_quality_report:list");
        m.put("GET /srm_quality_report/{id}/with-children", "supplier_procurement_srm_quality_report:list");
        m.put("POST /srm_quality_report/export", "supplier_procurement_srm_quality_report:list");
        m.put("GET /srm_quality_report/import-template", "supplier_procurement_srm_quality_report:list");
        m.put("GET /srm_quality_report/import/failed", "supplier_procurement_srm_quality_report:list");
        m.put("POST /srm_quality_report", "supplier_procurement_srm_quality_report:add");
        m.put("PUT /srm_quality_report", "supplier_procurement_srm_quality_report:edit");
        m.put("POST /srm_quality_report/import", "supplier_procurement_srm_quality_report:add");
        m.put("POST /srm_quality_report/save-with-children", "supplier_procurement_srm_quality_report:edit");
        m.put("DELETE /srm_quality_report/{id}", "supplier_procurement_srm_quality_report:remove");
        return m;
    }
}
