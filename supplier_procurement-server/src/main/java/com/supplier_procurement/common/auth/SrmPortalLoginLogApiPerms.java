package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPortalLoginLog 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_portal_login_log:*）。
 */
@Component
public class SrmPortalLoginLogApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_portal_login_log/page", "supplier_procurement_srm_portal_login_log:list");
        m.put("GET /srm_portal_login_log/tree", "supplier_procurement_srm_portal_login_log:list");
        m.put("GET /srm_portal_login_log/options", "supplier_procurement_srm_portal_login_log:list");
        m.put("GET /srm_portal_login_log/bind-values", "supplier_procurement_srm_portal_login_log:list");
        m.put("GET /srm_portal_login_log/{id}", "supplier_procurement_srm_portal_login_log:list");
        m.put("GET /srm_portal_login_log/{id}/with-children", "supplier_procurement_srm_portal_login_log:list");
        m.put("POST /srm_portal_login_log/export", "supplier_procurement_srm_portal_login_log:list");
        m.put("GET /srm_portal_login_log/import-template", "supplier_procurement_srm_portal_login_log:list");
        m.put("GET /srm_portal_login_log/import/failed", "supplier_procurement_srm_portal_login_log:list");
        m.put("POST /srm_portal_login_log", "supplier_procurement_srm_portal_login_log:add");
        m.put("PUT /srm_portal_login_log", "supplier_procurement_srm_portal_login_log:edit");
        m.put("POST /srm_portal_login_log/import", "supplier_procurement_srm_portal_login_log:add");
        m.put("POST /srm_portal_login_log/save-with-children", "supplier_procurement_srm_portal_login_log:edit");
        m.put("DELETE /srm_portal_login_log/{id}", "supplier_procurement_srm_portal_login_log:remove");
        return m;
    }
}
