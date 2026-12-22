package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierProduct 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_product:*）。
 */
@Component
public class SrmSupplierProductApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_product/page", "supplier_procurement_srm_supplier_product:list");
        m.put("GET /srm_supplier_product/tree", "supplier_procurement_srm_supplier_product:list");
        m.put("GET /srm_supplier_product/options", "supplier_procurement_srm_supplier_product:list");
        m.put("GET /srm_supplier_product/bind-values", "supplier_procurement_srm_supplier_product:list");
        m.put("GET /srm_supplier_product/{id}", "supplier_procurement_srm_supplier_product:list");
        m.put("GET /srm_supplier_product/{id}/with-children", "supplier_procurement_srm_supplier_product:list");
        m.put("POST /srm_supplier_product/export", "supplier_procurement_srm_supplier_product:list");
        m.put("GET /srm_supplier_product/import-template", "supplier_procurement_srm_supplier_product:list");
        m.put("GET /srm_supplier_product/import/failed", "supplier_procurement_srm_supplier_product:list");
        m.put("POST /srm_supplier_product", "supplier_procurement_srm_supplier_product:add");
        m.put("PUT /srm_supplier_product", "supplier_procurement_srm_supplier_product:edit");
        m.put("POST /srm_supplier_product/import", "supplier_procurement_srm_supplier_product:add");
        m.put("POST /srm_supplier_product/save-with-children", "supplier_procurement_srm_supplier_product:edit");
        m.put("DELETE /srm_supplier_product/{id}", "supplier_procurement_srm_supplier_product:remove");
        return m;
    }
}
