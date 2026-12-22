package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPurchaseChannel 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_purchase_channel:*）。
 */
@Component
public class SrmPurchaseChannelApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_purchase_channel/page", "supplier_procurement_srm_purchase_channel:list");
        m.put("GET /srm_purchase_channel/tree", "supplier_procurement_srm_purchase_channel:list");
        m.put("GET /srm_purchase_channel/options", "supplier_procurement_srm_purchase_channel:list");
        m.put("GET /srm_purchase_channel/bind-values", "supplier_procurement_srm_purchase_channel:list");
        m.put("GET /srm_purchase_channel/{id}", "supplier_procurement_srm_purchase_channel:list");
        m.put("GET /srm_purchase_channel/{id}/with-children", "supplier_procurement_srm_purchase_channel:list");
        m.put("POST /srm_purchase_channel/export", "supplier_procurement_srm_purchase_channel:list");
        m.put("GET /srm_purchase_channel/import-template", "supplier_procurement_srm_purchase_channel:list");
        m.put("GET /srm_purchase_channel/import/failed", "supplier_procurement_srm_purchase_channel:list");
        m.put("POST /srm_purchase_channel", "supplier_procurement_srm_purchase_channel:add");
        m.put("PUT /srm_purchase_channel", "supplier_procurement_srm_purchase_channel:edit");
        m.put("POST /srm_purchase_channel/import", "supplier_procurement_srm_purchase_channel:add");
        m.put("POST /srm_purchase_channel/save-with-children", "supplier_procurement_srm_purchase_channel:edit");
        m.put("DELETE /srm_purchase_channel/{id}", "supplier_procurement_srm_purchase_channel:remove");
        return m;
    }
}
