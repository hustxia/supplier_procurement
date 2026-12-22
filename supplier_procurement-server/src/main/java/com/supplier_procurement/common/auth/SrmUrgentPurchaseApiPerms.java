package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmUrgentPurchase 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_urgent_purchase:*）。
 */
@Component
public class SrmUrgentPurchaseApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_urgent_purchase/page", "supplier_procurement_srm_urgent_purchase:list");
        m.put("GET /srm_urgent_purchase/tree", "supplier_procurement_srm_urgent_purchase:list");
        m.put("GET /srm_urgent_purchase/options", "supplier_procurement_srm_urgent_purchase:list");
        m.put("GET /srm_urgent_purchase/bind-values", "supplier_procurement_srm_urgent_purchase:list");
        m.put("GET /srm_urgent_purchase/{id}", "supplier_procurement_srm_urgent_purchase:list");
        m.put("GET /srm_urgent_purchase/{id}/with-children", "supplier_procurement_srm_urgent_purchase:list");
        m.put("POST /srm_urgent_purchase/export", "supplier_procurement_srm_urgent_purchase:list");
        m.put("GET /srm_urgent_purchase/import-template", "supplier_procurement_srm_urgent_purchase:list");
        m.put("GET /srm_urgent_purchase/import/failed", "supplier_procurement_srm_urgent_purchase:list");
        m.put("POST /srm_urgent_purchase", "supplier_procurement_srm_urgent_purchase:add");
        m.put("PUT /srm_urgent_purchase", "supplier_procurement_srm_urgent_purchase:edit");
        m.put("POST /srm_urgent_purchase/import", "supplier_procurement_srm_urgent_purchase:add");
        m.put("POST /srm_urgent_purchase/save-with-children", "supplier_procurement_srm_urgent_purchase:edit");
        m.put("DELETE /srm_urgent_purchase/{id}", "supplier_procurement_srm_urgent_purchase:remove");
        return m;
    }
}
