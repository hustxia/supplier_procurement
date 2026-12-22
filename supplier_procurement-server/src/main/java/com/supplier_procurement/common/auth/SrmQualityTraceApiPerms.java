package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQualityTrace 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quality_trace:*）。
 */
@Component
public class SrmQualityTraceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quality_trace/page", "supplier_procurement_srm_quality_trace:list");
        m.put("GET /srm_quality_trace/tree", "supplier_procurement_srm_quality_trace:list");
        m.put("GET /srm_quality_trace/options", "supplier_procurement_srm_quality_trace:list");
        m.put("GET /srm_quality_trace/bind-values", "supplier_procurement_srm_quality_trace:list");
        m.put("GET /srm_quality_trace/{id}", "supplier_procurement_srm_quality_trace:list");
        m.put("GET /srm_quality_trace/{id}/with-children", "supplier_procurement_srm_quality_trace:list");
        m.put("POST /srm_quality_trace/export", "supplier_procurement_srm_quality_trace:list");
        m.put("GET /srm_quality_trace/import-template", "supplier_procurement_srm_quality_trace:list");
        m.put("GET /srm_quality_trace/import/failed", "supplier_procurement_srm_quality_trace:list");
        m.put("POST /srm_quality_trace", "supplier_procurement_srm_quality_trace:add");
        m.put("PUT /srm_quality_trace", "supplier_procurement_srm_quality_trace:edit");
        m.put("POST /srm_quality_trace/import", "supplier_procurement_srm_quality_trace:add");
        m.put("POST /srm_quality_trace/save-with-children", "supplier_procurement_srm_quality_trace:edit");
        m.put("DELETE /srm_quality_trace/{id}", "supplier_procurement_srm_quality_trace:remove");
        return m;
    }
}
