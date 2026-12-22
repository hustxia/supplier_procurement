package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierVisit 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_visit:*）。
 */
@Component
public class SrmSupplierVisitApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_visit/page", "supplier_procurement_srm_supplier_visit:list");
        m.put("GET /srm_supplier_visit/tree", "supplier_procurement_srm_supplier_visit:list");
        m.put("GET /srm_supplier_visit/options", "supplier_procurement_srm_supplier_visit:list");
        m.put("GET /srm_supplier_visit/bind-values", "supplier_procurement_srm_supplier_visit:list");
        m.put("GET /srm_supplier_visit/{id}", "supplier_procurement_srm_supplier_visit:list");
        m.put("GET /srm_supplier_visit/{id}/with-children", "supplier_procurement_srm_supplier_visit:list");
        m.put("POST /srm_supplier_visit/export", "supplier_procurement_srm_supplier_visit:list");
        m.put("GET /srm_supplier_visit/import-template", "supplier_procurement_srm_supplier_visit:list");
        m.put("GET /srm_supplier_visit/import/failed", "supplier_procurement_srm_supplier_visit:list");
        m.put("POST /srm_supplier_visit", "supplier_procurement_srm_supplier_visit:add");
        m.put("PUT /srm_supplier_visit", "supplier_procurement_srm_supplier_visit:edit");
        m.put("POST /srm_supplier_visit/import", "supplier_procurement_srm_supplier_visit:add");
        m.put("POST /srm_supplier_visit/save-with-children", "supplier_procurement_srm_supplier_visit:edit");
        m.put("DELETE /srm_supplier_visit/{id}", "supplier_procurement_srm_supplier_visit:remove");
        return m;
    }
}
