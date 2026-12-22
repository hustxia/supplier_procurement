package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplier 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier:*）。
 */
@Component
public class SrmSupplierApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier/page", "supplier_procurement_srm_supplier:list");
        m.put("GET /srm_supplier/tree", "supplier_procurement_srm_supplier:list");
        m.put("GET /srm_supplier/options", "supplier_procurement_srm_supplier:list");
        m.put("GET /srm_supplier/bind-values", "supplier_procurement_srm_supplier:list");
        m.put("GET /srm_supplier/{id}", "supplier_procurement_srm_supplier:list");
        m.put("GET /srm_supplier/{id}/with-children", "supplier_procurement_srm_supplier:list");
        m.put("POST /srm_supplier/export", "supplier_procurement_srm_supplier:list");
        m.put("GET /srm_supplier/import-template", "supplier_procurement_srm_supplier:list");
        m.put("GET /srm_supplier/import/failed", "supplier_procurement_srm_supplier:list");
        m.put("POST /srm_supplier", "supplier_procurement_srm_supplier:add");
        m.put("PUT /srm_supplier", "supplier_procurement_srm_supplier:edit");
        m.put("POST /srm_supplier/import", "supplier_procurement_srm_supplier:add");
        m.put("POST /srm_supplier/save-with-children", "supplier_procurement_srm_supplier:edit");
        m.put("DELETE /srm_supplier/{id}", "supplier_procurement_srm_supplier:remove");
        return m;
    }
}
