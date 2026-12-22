package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPurchaseOrg 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_purchase_org:*）。
 */
@Component
public class SrmPurchaseOrgApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_purchase_org/page", "supplier_procurement_srm_purchase_org:list");
        m.put("GET /srm_purchase_org/tree", "supplier_procurement_srm_purchase_org:list");
        m.put("GET /srm_purchase_org/options", "supplier_procurement_srm_purchase_org:list");
        m.put("GET /srm_purchase_org/bind-values", "supplier_procurement_srm_purchase_org:list");
        m.put("GET /srm_purchase_org/{id}", "supplier_procurement_srm_purchase_org:list");
        m.put("GET /srm_purchase_org/{id}/with-children", "supplier_procurement_srm_purchase_org:list");
        m.put("POST /srm_purchase_org/export", "supplier_procurement_srm_purchase_org:list");
        m.put("GET /srm_purchase_org/import-template", "supplier_procurement_srm_purchase_org:list");
        m.put("GET /srm_purchase_org/import/failed", "supplier_procurement_srm_purchase_org:list");
        m.put("POST /srm_purchase_org", "supplier_procurement_srm_purchase_org:add");
        m.put("PUT /srm_purchase_org", "supplier_procurement_srm_purchase_org:edit");
        m.put("POST /srm_purchase_org/import", "supplier_procurement_srm_purchase_org:add");
        m.put("POST /srm_purchase_org/save-with-children", "supplier_procurement_srm_purchase_org:edit");
        m.put("DELETE /srm_purchase_org/{id}", "supplier_procurement_srm_purchase_org:remove");
        return m;
    }
}
