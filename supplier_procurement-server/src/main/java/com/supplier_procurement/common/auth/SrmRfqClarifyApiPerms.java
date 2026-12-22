package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmRfqClarify 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_rfq_clarify:*）。
 */
@Component
public class SrmRfqClarifyApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_rfq_clarify/page", "supplier_procurement_srm_rfq_clarify:list");
        m.put("GET /srm_rfq_clarify/tree", "supplier_procurement_srm_rfq_clarify:list");
        m.put("GET /srm_rfq_clarify/options", "supplier_procurement_srm_rfq_clarify:list");
        m.put("GET /srm_rfq_clarify/bind-values", "supplier_procurement_srm_rfq_clarify:list");
        m.put("GET /srm_rfq_clarify/{id}", "supplier_procurement_srm_rfq_clarify:list");
        m.put("GET /srm_rfq_clarify/{id}/with-children", "supplier_procurement_srm_rfq_clarify:list");
        m.put("POST /srm_rfq_clarify/export", "supplier_procurement_srm_rfq_clarify:list");
        m.put("GET /srm_rfq_clarify/import-template", "supplier_procurement_srm_rfq_clarify:list");
        m.put("GET /srm_rfq_clarify/import/failed", "supplier_procurement_srm_rfq_clarify:list");
        m.put("POST /srm_rfq_clarify", "supplier_procurement_srm_rfq_clarify:add");
        m.put("PUT /srm_rfq_clarify", "supplier_procurement_srm_rfq_clarify:edit");
        m.put("POST /srm_rfq_clarify/import", "supplier_procurement_srm_rfq_clarify:add");
        m.put("POST /srm_rfq_clarify/save-with-children", "supplier_procurement_srm_rfq_clarify:edit");
        m.put("DELETE /srm_rfq_clarify/{id}", "supplier_procurement_srm_rfq_clarify:remove");
        return m;
    }
}
