package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmOrderPriceAdjust 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_order_price_adjust:*）。
 */
@Component
public class SrmOrderPriceAdjustApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_order_price_adjust/page", "supplier_procurement_srm_order_price_adjust:list");
        m.put("GET /srm_order_price_adjust/tree", "supplier_procurement_srm_order_price_adjust:list");
        m.put("GET /srm_order_price_adjust/options", "supplier_procurement_srm_order_price_adjust:list");
        m.put("GET /srm_order_price_adjust/bind-values", "supplier_procurement_srm_order_price_adjust:list");
        m.put("GET /srm_order_price_adjust/{id}", "supplier_procurement_srm_order_price_adjust:list");
        m.put("GET /srm_order_price_adjust/{id}/with-children", "supplier_procurement_srm_order_price_adjust:list");
        m.put("POST /srm_order_price_adjust/export", "supplier_procurement_srm_order_price_adjust:list");
        m.put("GET /srm_order_price_adjust/import-template", "supplier_procurement_srm_order_price_adjust:list");
        m.put("GET /srm_order_price_adjust/import/failed", "supplier_procurement_srm_order_price_adjust:list");
        m.put("POST /srm_order_price_adjust", "supplier_procurement_srm_order_price_adjust:add");
        m.put("PUT /srm_order_price_adjust", "supplier_procurement_srm_order_price_adjust:edit");
        m.put("POST /srm_order_price_adjust/import", "supplier_procurement_srm_order_price_adjust:add");
        m.put("POST /srm_order_price_adjust/save-with-children", "supplier_procurement_srm_order_price_adjust:edit");
        m.put("DELETE /srm_order_price_adjust/{id}", "supplier_procurement_srm_order_price_adjust:remove");
        return m;
    }
}
