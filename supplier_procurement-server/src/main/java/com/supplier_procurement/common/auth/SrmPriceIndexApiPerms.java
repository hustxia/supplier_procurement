package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPriceIndex 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_price_index:*）。
 */
@Component
public class SrmPriceIndexApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_price_index/page", "supplier_procurement_srm_price_index:list");
        m.put("GET /srm_price_index/tree", "supplier_procurement_srm_price_index:list");
        m.put("GET /srm_price_index/options", "supplier_procurement_srm_price_index:list");
        m.put("GET /srm_price_index/bind-values", "supplier_procurement_srm_price_index:list");
        m.put("GET /srm_price_index/{id}", "supplier_procurement_srm_price_index:list");
        m.put("GET /srm_price_index/{id}/with-children", "supplier_procurement_srm_price_index:list");
        m.put("POST /srm_price_index/export", "supplier_procurement_srm_price_index:list");
        m.put("GET /srm_price_index/import-template", "supplier_procurement_srm_price_index:list");
        m.put("GET /srm_price_index/import/failed", "supplier_procurement_srm_price_index:list");
        m.put("POST /srm_price_index", "supplier_procurement_srm_price_index:add");
        m.put("PUT /srm_price_index", "supplier_procurement_srm_price_index:edit");
        m.put("POST /srm_price_index/import", "supplier_procurement_srm_price_index:add");
        m.put("POST /srm_price_index/save-with-children", "supplier_procurement_srm_price_index:edit");
        m.put("DELETE /srm_price_index/{id}", "supplier_procurement_srm_price_index:remove");
        return m;
    }
}
