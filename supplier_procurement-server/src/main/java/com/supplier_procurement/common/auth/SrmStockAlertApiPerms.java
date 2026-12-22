package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmStockAlert 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_stock_alert:*）。
 */
@Component
public class SrmStockAlertApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_stock_alert/page", "supplier_procurement_srm_stock_alert:list");
        m.put("GET /srm_stock_alert/tree", "supplier_procurement_srm_stock_alert:list");
        m.put("GET /srm_stock_alert/options", "supplier_procurement_srm_stock_alert:list");
        m.put("GET /srm_stock_alert/bind-values", "supplier_procurement_srm_stock_alert:list");
        m.put("GET /srm_stock_alert/{id}", "supplier_procurement_srm_stock_alert:list");
        m.put("GET /srm_stock_alert/{id}/with-children", "supplier_procurement_srm_stock_alert:list");
        m.put("POST /srm_stock_alert/export", "supplier_procurement_srm_stock_alert:list");
        m.put("GET /srm_stock_alert/import-template", "supplier_procurement_srm_stock_alert:list");
        m.put("GET /srm_stock_alert/import/failed", "supplier_procurement_srm_stock_alert:list");
        m.put("POST /srm_stock_alert", "supplier_procurement_srm_stock_alert:add");
        m.put("PUT /srm_stock_alert", "supplier_procurement_srm_stock_alert:edit");
        m.put("POST /srm_stock_alert/import", "supplier_procurement_srm_stock_alert:add");
        m.put("POST /srm_stock_alert/save-with-children", "supplier_procurement_srm_stock_alert:edit");
        m.put("DELETE /srm_stock_alert/{id}", "supplier_procurement_srm_stock_alert:remove");
        return m;
    }
}
