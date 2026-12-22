package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPriceComparison 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_price_comparison:*）。
 */
@Component
public class SrmPriceComparisonApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_price_comparison/page", "supplier_procurement_srm_price_comparison:list");
        m.put("GET /srm_price_comparison/tree", "supplier_procurement_srm_price_comparison:list");
        m.put("GET /srm_price_comparison/options", "supplier_procurement_srm_price_comparison:list");
        m.put("GET /srm_price_comparison/bind-values", "supplier_procurement_srm_price_comparison:list");
        m.put("GET /srm_price_comparison/{id}", "supplier_procurement_srm_price_comparison:list");
        m.put("GET /srm_price_comparison/{id}/with-children", "supplier_procurement_srm_price_comparison:list");
        m.put("POST /srm_price_comparison/export", "supplier_procurement_srm_price_comparison:list");
        m.put("GET /srm_price_comparison/import-template", "supplier_procurement_srm_price_comparison:list");
        m.put("GET /srm_price_comparison/import/failed", "supplier_procurement_srm_price_comparison:list");
        m.put("POST /srm_price_comparison", "supplier_procurement_srm_price_comparison:add");
        m.put("PUT /srm_price_comparison", "supplier_procurement_srm_price_comparison:edit");
        m.put("POST /srm_price_comparison/import", "supplier_procurement_srm_price_comparison:add");
        m.put("POST /srm_price_comparison/save-with-children", "supplier_procurement_srm_price_comparison:edit");
        m.put("DELETE /srm_price_comparison/{id}", "supplier_procurement_srm_price_comparison:remove");
        return m;
    }
}
