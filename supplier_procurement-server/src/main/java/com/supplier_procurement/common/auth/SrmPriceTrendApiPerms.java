package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPriceTrend 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_price_trend:*）。
 */
@Component
public class SrmPriceTrendApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_price_trend/page", "supplier_procurement_srm_price_trend:list");
        m.put("GET /srm_price_trend/tree", "supplier_procurement_srm_price_trend:list");
        m.put("GET /srm_price_trend/options", "supplier_procurement_srm_price_trend:list");
        m.put("GET /srm_price_trend/bind-values", "supplier_procurement_srm_price_trend:list");
        m.put("GET /srm_price_trend/{id}", "supplier_procurement_srm_price_trend:list");
        m.put("GET /srm_price_trend/{id}/with-children", "supplier_procurement_srm_price_trend:list");
        m.put("POST /srm_price_trend/export", "supplier_procurement_srm_price_trend:list");
        m.put("GET /srm_price_trend/import-template", "supplier_procurement_srm_price_trend:list");
        m.put("GET /srm_price_trend/import/failed", "supplier_procurement_srm_price_trend:list");
        m.put("POST /srm_price_trend", "supplier_procurement_srm_price_trend:add");
        m.put("PUT /srm_price_trend", "supplier_procurement_srm_price_trend:edit");
        m.put("POST /srm_price_trend/import", "supplier_procurement_srm_price_trend:add");
        m.put("POST /srm_price_trend/save-with-children", "supplier_procurement_srm_price_trend:edit");
        m.put("DELETE /srm_price_trend/{id}", "supplier_procurement_srm_price_trend:remove");
        return m;
    }
}
