package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierContact 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_contact:*）。
 */
@Component
public class SrmSupplierContactApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_contact/page", "supplier_procurement_srm_supplier_contact:list");
        m.put("GET /srm_supplier_contact/tree", "supplier_procurement_srm_supplier_contact:list");
        m.put("GET /srm_supplier_contact/options", "supplier_procurement_srm_supplier_contact:list");
        m.put("GET /srm_supplier_contact/bind-values", "supplier_procurement_srm_supplier_contact:list");
        m.put("GET /srm_supplier_contact/{id}", "supplier_procurement_srm_supplier_contact:list");
        m.put("GET /srm_supplier_contact/{id}/with-children", "supplier_procurement_srm_supplier_contact:list");
        m.put("POST /srm_supplier_contact/export", "supplier_procurement_srm_supplier_contact:list");
        m.put("GET /srm_supplier_contact/import-template", "supplier_procurement_srm_supplier_contact:list");
        m.put("GET /srm_supplier_contact/import/failed", "supplier_procurement_srm_supplier_contact:list");
        m.put("POST /srm_supplier_contact", "supplier_procurement_srm_supplier_contact:add");
        m.put("PUT /srm_supplier_contact", "supplier_procurement_srm_supplier_contact:edit");
        m.put("POST /srm_supplier_contact/import", "supplier_procurement_srm_supplier_contact:add");
        m.put("POST /srm_supplier_contact/save-with-children", "supplier_procurement_srm_supplier_contact:edit");
        m.put("DELETE /srm_supplier_contact/{id}", "supplier_procurement_srm_supplier_contact:remove");
        return m;
    }
}
