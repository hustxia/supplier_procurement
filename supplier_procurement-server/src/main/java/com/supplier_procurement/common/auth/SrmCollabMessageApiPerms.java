package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmCollabMessage 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_collab_message:*）。
 */
@Component
public class SrmCollabMessageApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_collab_message/page", "supplier_procurement_srm_collab_message:list");
        m.put("GET /srm_collab_message/tree", "supplier_procurement_srm_collab_message:list");
        m.put("GET /srm_collab_message/options", "supplier_procurement_srm_collab_message:list");
        m.put("GET /srm_collab_message/bind-values", "supplier_procurement_srm_collab_message:list");
        m.put("GET /srm_collab_message/{id}", "supplier_procurement_srm_collab_message:list");
        m.put("GET /srm_collab_message/{id}/with-children", "supplier_procurement_srm_collab_message:list");
        m.put("POST /srm_collab_message/export", "supplier_procurement_srm_collab_message:list");
        m.put("GET /srm_collab_message/import-template", "supplier_procurement_srm_collab_message:list");
        m.put("GET /srm_collab_message/import/failed", "supplier_procurement_srm_collab_message:list");
        m.put("POST /srm_collab_message", "supplier_procurement_srm_collab_message:add");
        m.put("PUT /srm_collab_message", "supplier_procurement_srm_collab_message:edit");
        m.put("POST /srm_collab_message/import", "supplier_procurement_srm_collab_message:add");
        m.put("POST /srm_collab_message/save-with-children", "supplier_procurement_srm_collab_message:edit");
        m.put("DELETE /srm_collab_message/{id}", "supplier_procurement_srm_collab_message:remove");
        return m;
    }
}
