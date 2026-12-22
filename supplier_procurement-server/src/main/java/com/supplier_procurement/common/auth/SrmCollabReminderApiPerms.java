package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmCollabReminder 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_collab_reminder:*）。
 */
@Component
public class SrmCollabReminderApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_collab_reminder/page", "supplier_procurement_srm_collab_reminder:list");
        m.put("GET /srm_collab_reminder/tree", "supplier_procurement_srm_collab_reminder:list");
        m.put("GET /srm_collab_reminder/options", "supplier_procurement_srm_collab_reminder:list");
        m.put("GET /srm_collab_reminder/bind-values", "supplier_procurement_srm_collab_reminder:list");
        m.put("GET /srm_collab_reminder/{id}", "supplier_procurement_srm_collab_reminder:list");
        m.put("GET /srm_collab_reminder/{id}/with-children", "supplier_procurement_srm_collab_reminder:list");
        m.put("POST /srm_collab_reminder/export", "supplier_procurement_srm_collab_reminder:list");
        m.put("GET /srm_collab_reminder/import-template", "supplier_procurement_srm_collab_reminder:list");
        m.put("GET /srm_collab_reminder/import/failed", "supplier_procurement_srm_collab_reminder:list");
        m.put("POST /srm_collab_reminder", "supplier_procurement_srm_collab_reminder:add");
        m.put("PUT /srm_collab_reminder", "supplier_procurement_srm_collab_reminder:edit");
        m.put("POST /srm_collab_reminder/import", "supplier_procurement_srm_collab_reminder:add");
        m.put("POST /srm_collab_reminder/save-with-children", "supplier_procurement_srm_collab_reminder:edit");
        m.put("DELETE /srm_collab_reminder/{id}", "supplier_procurement_srm_collab_reminder:remove");
        return m;
    }
}
