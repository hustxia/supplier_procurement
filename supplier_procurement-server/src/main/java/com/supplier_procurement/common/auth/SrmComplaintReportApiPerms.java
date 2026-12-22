package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmComplaintReport 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_complaint_report:*）。
 */
@Component
public class SrmComplaintReportApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_complaint_report/page", "supplier_procurement_srm_complaint_report:list");
        m.put("GET /srm_complaint_report/tree", "supplier_procurement_srm_complaint_report:list");
        m.put("GET /srm_complaint_report/options", "supplier_procurement_srm_complaint_report:list");
        m.put("GET /srm_complaint_report/bind-values", "supplier_procurement_srm_complaint_report:list");
        m.put("GET /srm_complaint_report/{id}", "supplier_procurement_srm_complaint_report:list");
        m.put("GET /srm_complaint_report/{id}/with-children", "supplier_procurement_srm_complaint_report:list");
        m.put("POST /srm_complaint_report/export", "supplier_procurement_srm_complaint_report:list");
        m.put("GET /srm_complaint_report/import-template", "supplier_procurement_srm_complaint_report:list");
        m.put("GET /srm_complaint_report/import/failed", "supplier_procurement_srm_complaint_report:list");
        m.put("POST /srm_complaint_report", "supplier_procurement_srm_complaint_report:add");
        m.put("PUT /srm_complaint_report", "supplier_procurement_srm_complaint_report:edit");
        m.put("POST /srm_complaint_report/import", "supplier_procurement_srm_complaint_report:add");
        m.put("POST /srm_complaint_report/save-with-children", "supplier_procurement_srm_complaint_report:edit");
        m.put("DELETE /srm_complaint_report/{id}", "supplier_procurement_srm_complaint_report:remove");
        return m;
    }
}
