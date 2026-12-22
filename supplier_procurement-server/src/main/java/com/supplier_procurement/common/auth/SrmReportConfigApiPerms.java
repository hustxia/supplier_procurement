package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmReportConfig 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_report_config:*）。
 */
@Component
public class SrmReportConfigApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_report_config/page", "supplier_procurement_srm_report_config:list");
        m.put("GET /srm_report_config/tree", "supplier_procurement_srm_report_config:list");
        m.put("GET /srm_report_config/options", "supplier_procurement_srm_report_config:list");
        m.put("GET /srm_report_config/bind-values", "supplier_procurement_srm_report_config:list");
        m.put("GET /srm_report_config/{id}", "supplier_procurement_srm_report_config:list");
        m.put("GET /srm_report_config/{id}/with-children", "supplier_procurement_srm_report_config:list");
        m.put("POST /srm_report_config/export", "supplier_procurement_srm_report_config:list");
        m.put("GET /srm_report_config/import-template", "supplier_procurement_srm_report_config:list");
        m.put("GET /srm_report_config/import/failed", "supplier_procurement_srm_report_config:list");
        m.put("POST /srm_report_config", "supplier_procurement_srm_report_config:add");
        m.put("PUT /srm_report_config", "supplier_procurement_srm_report_config:edit");
        m.put("POST /srm_report_config/import", "supplier_procurement_srm_report_config:add");
        m.put("POST /srm_report_config/save-with-children", "supplier_procurement_srm_report_config:edit");
        m.put("DELETE /srm_report_config/{id}", "supplier_procurement_srm_report_config:remove");
        return m;
    }
}
