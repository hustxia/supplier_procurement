package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPurchaseOrder 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_purchase_order:*）。
 */
@Component
public class SrmPurchaseOrderApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_purchase_order/page", "supplier_procurement_srm_purchase_order:list");
        m.put("GET /srm_purchase_order/tree", "supplier_procurement_srm_purchase_order:list");
        m.put("GET /srm_purchase_order/options", "supplier_procurement_srm_purchase_order:list");
        m.put("GET /srm_purchase_order/bind-values", "supplier_procurement_srm_purchase_order:list");
        m.put("GET /srm_purchase_order/{id}", "supplier_procurement_srm_purchase_order:list");
        m.put("GET /srm_purchase_order/{id}/with-children", "supplier_procurement_srm_purchase_order:list");
        m.put("POST /srm_purchase_order/export", "supplier_procurement_srm_purchase_order:list");
        m.put("GET /srm_purchase_order/import-template", "supplier_procurement_srm_purchase_order:list");
        m.put("GET /srm_purchase_order/import/failed", "supplier_procurement_srm_purchase_order:list");
        m.put("POST /srm_purchase_order", "supplier_procurement_srm_purchase_order:add");
        m.put("PUT /srm_purchase_order", "supplier_procurement_srm_purchase_order:edit");
        m.put("POST /srm_purchase_order/import", "supplier_procurement_srm_purchase_order:add");
        m.put("POST /srm_purchase_order/save-with-children", "supplier_procurement_srm_purchase_order:edit");
        m.put("DELETE /srm_purchase_order/{id}", "supplier_procurement_srm_purchase_order:remove");
        return m;
    }
}
