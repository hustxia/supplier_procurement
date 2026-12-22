package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQualityAnalysis 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quality_analysis:*）。
 */
@Component
public class SrmQualityAnalysisApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quality_analysis/page", "supplier_procurement_srm_quality_analysis:list");
        m.put("GET /srm_quality_analysis/tree", "supplier_procurement_srm_quality_analysis:list");
        m.put("GET /srm_quality_analysis/options", "supplier_procurement_srm_quality_analysis:list");
        m.put("GET /srm_quality_analysis/bind-values", "supplier_procurement_srm_quality_analysis:list");
        m.put("GET /srm_quality_analysis/{id}", "supplier_procurement_srm_quality_analysis:list");
        m.put("GET /srm_quality_analysis/{id}/with-children", "supplier_procurement_srm_quality_analysis:list");
        m.put("POST /srm_quality_analysis/export", "supplier_procurement_srm_quality_analysis:list");
        m.put("GET /srm_quality_analysis/import-template", "supplier_procurement_srm_quality_analysis:list");
        m.put("GET /srm_quality_analysis/import/failed", "supplier_procurement_srm_quality_analysis:list");
        m.put("POST /srm_quality_analysis", "supplier_procurement_srm_quality_analysis:add");
        m.put("PUT /srm_quality_analysis", "supplier_procurement_srm_quality_analysis:edit");
        m.put("POST /srm_quality_analysis/import", "supplier_procurement_srm_quality_analysis:add");
        m.put("POST /srm_quality_analysis/save-with-children", "supplier_procurement_srm_quality_analysis:edit");
        m.put("DELETE /srm_quality_analysis/{id}", "supplier_procurement_srm_quality_analysis:remove");
        return m;
    }
}
