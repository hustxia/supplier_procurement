package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQualityTraining 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quality_training:*）。
 */
@Component
public class SrmQualityTrainingApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quality_training/page", "supplier_procurement_srm_quality_training:list");
        m.put("GET /srm_quality_training/tree", "supplier_procurement_srm_quality_training:list");
        m.put("GET /srm_quality_training/options", "supplier_procurement_srm_quality_training:list");
        m.put("GET /srm_quality_training/bind-values", "supplier_procurement_srm_quality_training:list");
        m.put("GET /srm_quality_training/{id}", "supplier_procurement_srm_quality_training:list");
        m.put("GET /srm_quality_training/{id}/with-children", "supplier_procurement_srm_quality_training:list");
        m.put("POST /srm_quality_training/export", "supplier_procurement_srm_quality_training:list");
        m.put("GET /srm_quality_training/import-template", "supplier_procurement_srm_quality_training:list");
        m.put("GET /srm_quality_training/import/failed", "supplier_procurement_srm_quality_training:list");
        m.put("POST /srm_quality_training", "supplier_procurement_srm_quality_training:add");
        m.put("PUT /srm_quality_training", "supplier_procurement_srm_quality_training:edit");
        m.put("POST /srm_quality_training/import", "supplier_procurement_srm_quality_training:add");
        m.put("POST /srm_quality_training/save-with-children", "supplier_procurement_srm_quality_training:edit");
        m.put("DELETE /srm_quality_training/{id}", "supplier_procurement_srm_quality_training:remove");
        return m;
    }
}
