package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmRfq 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_rfq:*）。
 */
@Component
public class SrmRfqApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_rfq/page", "supplier_procurement_srm_rfq:list");
        m.put("GET /srm_rfq/tree", "supplier_procurement_srm_rfq:list");
        m.put("GET /srm_rfq/options", "supplier_procurement_srm_rfq:list");
        m.put("GET /srm_rfq/bind-values", "supplier_procurement_srm_rfq:list");
        m.put("GET /srm_rfq/{id}", "supplier_procurement_srm_rfq:list");
        m.put("GET /srm_rfq/{id}/with-children", "supplier_procurement_srm_rfq:list");
        m.put("POST /srm_rfq/export", "supplier_procurement_srm_rfq:list");
        m.put("GET /srm_rfq/import-template", "supplier_procurement_srm_rfq:list");
        m.put("GET /srm_rfq/import/failed", "supplier_procurement_srm_rfq:list");
        m.put("POST /srm_rfq", "supplier_procurement_srm_rfq:add");
        m.put("PUT /srm_rfq", "supplier_procurement_srm_rfq:edit");
        m.put("POST /srm_rfq/import", "supplier_procurement_srm_rfq:add");
        m.put("POST /srm_rfq/save-with-children", "supplier_procurement_srm_rfq:edit");
        m.put("DELETE /srm_rfq/{id}", "supplier_procurement_srm_rfq:remove");
        return m;
    }
}
