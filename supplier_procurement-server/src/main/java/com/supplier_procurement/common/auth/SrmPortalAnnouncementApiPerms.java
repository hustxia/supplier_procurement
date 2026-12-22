package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPortalAnnouncement 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_portal_announcement:*）。
 */
@Component
public class SrmPortalAnnouncementApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_portal_announcement/page", "supplier_procurement_srm_portal_announcement:list");
        m.put("GET /srm_portal_announcement/tree", "supplier_procurement_srm_portal_announcement:list");
        m.put("GET /srm_portal_announcement/options", "supplier_procurement_srm_portal_announcement:list");
        m.put("GET /srm_portal_announcement/bind-values", "supplier_procurement_srm_portal_announcement:list");
        m.put("GET /srm_portal_announcement/{id}", "supplier_procurement_srm_portal_announcement:list");
        m.put("GET /srm_portal_announcement/{id}/with-children", "supplier_procurement_srm_portal_announcement:list");
        m.put("POST /srm_portal_announcement/export", "supplier_procurement_srm_portal_announcement:list");
        m.put("GET /srm_portal_announcement/import-template", "supplier_procurement_srm_portal_announcement:list");
        m.put("GET /srm_portal_announcement/import/failed", "supplier_procurement_srm_portal_announcement:list");
        m.put("POST /srm_portal_announcement", "supplier_procurement_srm_portal_announcement:add");
        m.put("PUT /srm_portal_announcement", "supplier_procurement_srm_portal_announcement:edit");
        m.put("POST /srm_portal_announcement/import", "supplier_procurement_srm_portal_announcement:add");
        m.put("POST /srm_portal_announcement/save-with-children", "supplier_procurement_srm_portal_announcement:edit");
        m.put("DELETE /srm_portal_announcement/{id}", "supplier_procurement_srm_portal_announcement:remove");
        return m;
    }
}
