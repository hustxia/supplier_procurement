package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmBuyer 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_buyer:*）。
 */
@Component
public class SrmBuyerApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_buyer/page", "supplier_procurement_srm_buyer:list");
        m.put("GET /srm_buyer/tree", "supplier_procurement_srm_buyer:list");
        m.put("GET /srm_buyer/options", "supplier_procurement_srm_buyer:list");
        m.put("GET /srm_buyer/bind-values", "supplier_procurement_srm_buyer:list");
        m.put("GET /srm_buyer/{id}", "supplier_procurement_srm_buyer:list");
        m.put("GET /srm_buyer/{id}/with-children", "supplier_procurement_srm_buyer:list");
        m.put("POST /srm_buyer/export", "supplier_procurement_srm_buyer:list");
        m.put("GET /srm_buyer/import-template", "supplier_procurement_srm_buyer:list");
        m.put("GET /srm_buyer/import/failed", "supplier_procurement_srm_buyer:list");
        m.put("POST /srm_buyer", "supplier_procurement_srm_buyer:add");
        m.put("PUT /srm_buyer", "supplier_procurement_srm_buyer:edit");
        m.put("POST /srm_buyer/import", "supplier_procurement_srm_buyer:add");
        m.put("POST /srm_buyer/save-with-children", "supplier_procurement_srm_buyer:edit");
        m.put("DELETE /srm_buyer/{id}", "supplier_procurement_srm_buyer:remove");
        return m;
    }
}
