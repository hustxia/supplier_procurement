package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmForecast 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_forecast:*）。
 */
@Component
public class SrmForecastApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_forecast/page", "supplier_procurement_srm_forecast:list");
        m.put("GET /srm_forecast/tree", "supplier_procurement_srm_forecast:list");
        m.put("GET /srm_forecast/options", "supplier_procurement_srm_forecast:list");
        m.put("GET /srm_forecast/bind-values", "supplier_procurement_srm_forecast:list");
        m.put("GET /srm_forecast/{id}", "supplier_procurement_srm_forecast:list");
        m.put("GET /srm_forecast/{id}/with-children", "supplier_procurement_srm_forecast:list");
        m.put("POST /srm_forecast/export", "supplier_procurement_srm_forecast:list");
        m.put("GET /srm_forecast/import-template", "supplier_procurement_srm_forecast:list");
        m.put("GET /srm_forecast/import/failed", "supplier_procurement_srm_forecast:list");
        m.put("POST /srm_forecast", "supplier_procurement_srm_forecast:add");
        m.put("PUT /srm_forecast", "supplier_procurement_srm_forecast:edit");
        m.put("POST /srm_forecast/import", "supplier_procurement_srm_forecast:add");
        m.put("POST /srm_forecast/save-with-children", "supplier_procurement_srm_forecast:edit");
        m.put("DELETE /srm_forecast/{id}", "supplier_procurement_srm_forecast:remove");
        return m;
    }
}
