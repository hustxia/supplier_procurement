package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPortalFeedback 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_portal_feedback:*）。
 */
@Component
public class SrmPortalFeedbackApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_portal_feedback/page", "supplier_procurement_srm_portal_feedback:list");
        m.put("GET /srm_portal_feedback/tree", "supplier_procurement_srm_portal_feedback:list");
        m.put("GET /srm_portal_feedback/options", "supplier_procurement_srm_portal_feedback:list");
        m.put("GET /srm_portal_feedback/bind-values", "supplier_procurement_srm_portal_feedback:list");
        m.put("GET /srm_portal_feedback/{id}", "supplier_procurement_srm_portal_feedback:list");
        m.put("GET /srm_portal_feedback/{id}/with-children", "supplier_procurement_srm_portal_feedback:list");
        m.put("POST /srm_portal_feedback/export", "supplier_procurement_srm_portal_feedback:list");
        m.put("GET /srm_portal_feedback/import-template", "supplier_procurement_srm_portal_feedback:list");
        m.put("GET /srm_portal_feedback/import/failed", "supplier_procurement_srm_portal_feedback:list");
        m.put("POST /srm_portal_feedback", "supplier_procurement_srm_portal_feedback:add");
        m.put("PUT /srm_portal_feedback", "supplier_procurement_srm_portal_feedback:edit");
        m.put("POST /srm_portal_feedback/import", "supplier_procurement_srm_portal_feedback:add");
        m.put("POST /srm_portal_feedback/save-with-children", "supplier_procurement_srm_portal_feedback:edit");
        m.put("DELETE /srm_portal_feedback/{id}", "supplier_procurement_srm_portal_feedback:remove");
        return m;
    }
}
