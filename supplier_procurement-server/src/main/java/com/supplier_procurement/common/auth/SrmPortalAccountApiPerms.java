package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPortalAccount 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_portal_account:*）。
 */
@Component
public class SrmPortalAccountApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_portal_account/page", "supplier_procurement_srm_portal_account:list");
        m.put("GET /srm_portal_account/tree", "supplier_procurement_srm_portal_account:list");
        m.put("GET /srm_portal_account/options", "supplier_procurement_srm_portal_account:list");
        m.put("GET /srm_portal_account/bind-values", "supplier_procurement_srm_portal_account:list");
        m.put("GET /srm_portal_account/{id}", "supplier_procurement_srm_portal_account:list");
        m.put("GET /srm_portal_account/{id}/with-children", "supplier_procurement_srm_portal_account:list");
        m.put("POST /srm_portal_account/export", "supplier_procurement_srm_portal_account:list");
        m.put("GET /srm_portal_account/import-template", "supplier_procurement_srm_portal_account:list");
        m.put("GET /srm_portal_account/import/failed", "supplier_procurement_srm_portal_account:list");
        m.put("POST /srm_portal_account", "supplier_procurement_srm_portal_account:add");
        m.put("PUT /srm_portal_account", "supplier_procurement_srm_portal_account:edit");
        m.put("POST /srm_portal_account/import", "supplier_procurement_srm_portal_account:add");
        m.put("POST /srm_portal_account/save-with-children", "supplier_procurement_srm_portal_account:edit");
        m.put("DELETE /srm_portal_account/{id}", "supplier_procurement_srm_portal_account:remove");
        return m;
    }
}
