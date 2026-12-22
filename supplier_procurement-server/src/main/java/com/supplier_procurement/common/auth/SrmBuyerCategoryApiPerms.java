package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmBuyerCategory 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_buyer_category:*）。
 */
@Component
public class SrmBuyerCategoryApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_buyer_category/page", "supplier_procurement_srm_buyer_category:list");
        m.put("GET /srm_buyer_category/tree", "supplier_procurement_srm_buyer_category:list");
        m.put("GET /srm_buyer_category/options", "supplier_procurement_srm_buyer_category:list");
        m.put("GET /srm_buyer_category/bind-values", "supplier_procurement_srm_buyer_category:list");
        m.put("GET /srm_buyer_category/{id}", "supplier_procurement_srm_buyer_category:list");
        m.put("GET /srm_buyer_category/{id}/with-children", "supplier_procurement_srm_buyer_category:list");
        m.put("POST /srm_buyer_category/export", "supplier_procurement_srm_buyer_category:list");
        m.put("GET /srm_buyer_category/import-template", "supplier_procurement_srm_buyer_category:list");
        m.put("GET /srm_buyer_category/import/failed", "supplier_procurement_srm_buyer_category:list");
        m.put("POST /srm_buyer_category", "supplier_procurement_srm_buyer_category:add");
        m.put("PUT /srm_buyer_category", "supplier_procurement_srm_buyer_category:edit");
        m.put("POST /srm_buyer_category/import", "supplier_procurement_srm_buyer_category:add");
        m.put("POST /srm_buyer_category/save-with-children", "supplier_procurement_srm_buyer_category:edit");
        m.put("DELETE /srm_buyer_category/{id}", "supplier_procurement_srm_buyer_category:remove");
        return m;
    }
}
