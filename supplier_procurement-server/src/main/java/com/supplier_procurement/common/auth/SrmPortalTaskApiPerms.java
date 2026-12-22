package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPortalTask 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_portal_task:*）。
 */
@Component
public class SrmPortalTaskApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_portal_task/page", "supplier_procurement_srm_portal_task:list");
        m.put("GET /srm_portal_task/tree", "supplier_procurement_srm_portal_task:list");
        m.put("GET /srm_portal_task/options", "supplier_procurement_srm_portal_task:list");
        m.put("GET /srm_portal_task/bind-values", "supplier_procurement_srm_portal_task:list");
        m.put("GET /srm_portal_task/{id}", "supplier_procurement_srm_portal_task:list");
        m.put("GET /srm_portal_task/{id}/with-children", "supplier_procurement_srm_portal_task:list");
        m.put("POST /srm_portal_task/export", "supplier_procurement_srm_portal_task:list");
        m.put("GET /srm_portal_task/import-template", "supplier_procurement_srm_portal_task:list");
        m.put("GET /srm_portal_task/import/failed", "supplier_procurement_srm_portal_task:list");
        m.put("POST /srm_portal_task", "supplier_procurement_srm_portal_task:add");
        m.put("PUT /srm_portal_task", "supplier_procurement_srm_portal_task:edit");
        m.put("POST /srm_portal_task/import", "supplier_procurement_srm_portal_task:add");
        m.put("POST /srm_portal_task/save-with-children", "supplier_procurement_srm_portal_task:edit");
        m.put("DELETE /srm_portal_task/{id}", "supplier_procurement_srm_portal_task:remove");
        return m;
    }
}
