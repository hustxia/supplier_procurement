package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPortalSurveyAnswer 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_portal_survey_answer:*）。
 */
@Component
public class SrmPortalSurveyAnswerApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_portal_survey_answer/page", "supplier_procurement_srm_portal_survey_answer:list");
        m.put("GET /srm_portal_survey_answer/tree", "supplier_procurement_srm_portal_survey_answer:list");
        m.put("GET /srm_portal_survey_answer/options", "supplier_procurement_srm_portal_survey_answer:list");
        m.put("GET /srm_portal_survey_answer/bind-values", "supplier_procurement_srm_portal_survey_answer:list");
        m.put("GET /srm_portal_survey_answer/{id}", "supplier_procurement_srm_portal_survey_answer:list");
        m.put("GET /srm_portal_survey_answer/{id}/with-children", "supplier_procurement_srm_portal_survey_answer:list");
        m.put("POST /srm_portal_survey_answer/export", "supplier_procurement_srm_portal_survey_answer:list");
        m.put("GET /srm_portal_survey_answer/import-template", "supplier_procurement_srm_portal_survey_answer:list");
        m.put("GET /srm_portal_survey_answer/import/failed", "supplier_procurement_srm_portal_survey_answer:list");
        m.put("POST /srm_portal_survey_answer", "supplier_procurement_srm_portal_survey_answer:add");
        m.put("PUT /srm_portal_survey_answer", "supplier_procurement_srm_portal_survey_answer:edit");
        m.put("POST /srm_portal_survey_answer/import", "supplier_procurement_srm_portal_survey_answer:add");
        m.put("POST /srm_portal_survey_answer/save-with-children", "supplier_procurement_srm_portal_survey_answer:edit");
        m.put("DELETE /srm_portal_survey_answer/{id}", "supplier_procurement_srm_portal_survey_answer:remove");
        return m;
    }
}
