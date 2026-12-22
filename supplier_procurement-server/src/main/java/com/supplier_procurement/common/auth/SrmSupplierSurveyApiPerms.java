package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierSurvey 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_survey:*）。
 */
@Component
public class SrmSupplierSurveyApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_survey/page", "supplier_procurement_srm_supplier_survey:list");
        m.put("GET /srm_supplier_survey/tree", "supplier_procurement_srm_supplier_survey:list");
        m.put("GET /srm_supplier_survey/options", "supplier_procurement_srm_supplier_survey:list");
        m.put("GET /srm_supplier_survey/bind-values", "supplier_procurement_srm_supplier_survey:list");
        m.put("GET /srm_supplier_survey/{id}", "supplier_procurement_srm_supplier_survey:list");
        m.put("GET /srm_supplier_survey/{id}/with-children", "supplier_procurement_srm_supplier_survey:list");
        m.put("POST /srm_supplier_survey/export", "supplier_procurement_srm_supplier_survey:list");
        m.put("GET /srm_supplier_survey/import-template", "supplier_procurement_srm_supplier_survey:list");
        m.put("GET /srm_supplier_survey/import/failed", "supplier_procurement_srm_supplier_survey:list");
        m.put("POST /srm_supplier_survey", "supplier_procurement_srm_supplier_survey:add");
        m.put("PUT /srm_supplier_survey", "supplier_procurement_srm_supplier_survey:edit");
        m.put("POST /srm_supplier_survey/import", "supplier_procurement_srm_supplier_survey:add");
        m.put("POST /srm_supplier_survey/save-with-children", "supplier_procurement_srm_supplier_survey:edit");
        m.put("DELETE /srm_supplier_survey/{id}", "supplier_procurement_srm_supplier_survey:remove");
        return m;
    }
}
