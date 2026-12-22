package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmInvoice 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_invoice:*）。
 */
@Component
public class SrmInvoiceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_invoice/page", "supplier_procurement_srm_invoice:list");
        m.put("GET /srm_invoice/tree", "supplier_procurement_srm_invoice:list");
        m.put("GET /srm_invoice/options", "supplier_procurement_srm_invoice:list");
        m.put("GET /srm_invoice/bind-values", "supplier_procurement_srm_invoice:list");
        m.put("GET /srm_invoice/{id}", "supplier_procurement_srm_invoice:list");
        m.put("GET /srm_invoice/{id}/with-children", "supplier_procurement_srm_invoice:list");
        m.put("POST /srm_invoice/export", "supplier_procurement_srm_invoice:list");
        m.put("GET /srm_invoice/import-template", "supplier_procurement_srm_invoice:list");
        m.put("GET /srm_invoice/import/failed", "supplier_procurement_srm_invoice:list");
        m.put("POST /srm_invoice", "supplier_procurement_srm_invoice:add");
        m.put("PUT /srm_invoice", "supplier_procurement_srm_invoice:edit");
        m.put("POST /srm_invoice/import", "supplier_procurement_srm_invoice:add");
        m.put("POST /srm_invoice/save-with-children", "supplier_procurement_srm_invoice:edit");
        m.put("DELETE /srm_invoice/{id}", "supplier_procurement_srm_invoice:remove");
        return m;
    }
}
