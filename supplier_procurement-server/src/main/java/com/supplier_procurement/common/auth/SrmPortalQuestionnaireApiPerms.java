package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPortalQuestionnaire 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_portal_questionnaire:*）。
 */
@Component
public class SrmPortalQuestionnaireApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_portal_questionnaire/page", "supplier_procurement_srm_portal_questionnaire:list");
        m.put("GET /srm_portal_questionnaire/tree", "supplier_procurement_srm_portal_questionnaire:list");
        m.put("GET /srm_portal_questionnaire/options", "supplier_procurement_srm_portal_questionnaire:list");
        m.put("GET /srm_portal_questionnaire/bind-values", "supplier_procurement_srm_portal_questionnaire:list");
        m.put("GET /srm_portal_questionnaire/{id}", "supplier_procurement_srm_portal_questionnaire:list");
        m.put("GET /srm_portal_questionnaire/{id}/with-children", "supplier_procurement_srm_portal_questionnaire:list");
        m.put("POST /srm_portal_questionnaire/export", "supplier_procurement_srm_portal_questionnaire:list");
        m.put("GET /srm_portal_questionnaire/import-template", "supplier_procurement_srm_portal_questionnaire:list");
        m.put("GET /srm_portal_questionnaire/import/failed", "supplier_procurement_srm_portal_questionnaire:list");
        m.put("POST /srm_portal_questionnaire", "supplier_procurement_srm_portal_questionnaire:add");
        m.put("PUT /srm_portal_questionnaire", "supplier_procurement_srm_portal_questionnaire:edit");
        m.put("POST /srm_portal_questionnaire/import", "supplier_procurement_srm_portal_questionnaire:add");
        m.put("POST /srm_portal_questionnaire/save-with-children", "supplier_procurement_srm_portal_questionnaire:edit");
        m.put("DELETE /srm_portal_questionnaire/{id}", "supplier_procurement_srm_portal_questionnaire:remove");
        return m;
    }
}
