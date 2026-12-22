package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmInvoiceVerify 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_invoice_verify:*）。
 */
@Component
public class SrmInvoiceVerifyApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_invoice_verify/page", "supplier_procurement_srm_invoice_verify:list");
        m.put("GET /srm_invoice_verify/tree", "supplier_procurement_srm_invoice_verify:list");
        m.put("GET /srm_invoice_verify/options", "supplier_procurement_srm_invoice_verify:list");
        m.put("GET /srm_invoice_verify/bind-values", "supplier_procurement_srm_invoice_verify:list");
        m.put("GET /srm_invoice_verify/{id}", "supplier_procurement_srm_invoice_verify:list");
        m.put("GET /srm_invoice_verify/{id}/with-children", "supplier_procurement_srm_invoice_verify:list");
        m.put("POST /srm_invoice_verify/export", "supplier_procurement_srm_invoice_verify:list");
        m.put("GET /srm_invoice_verify/import-template", "supplier_procurement_srm_invoice_verify:list");
        m.put("GET /srm_invoice_verify/import/failed", "supplier_procurement_srm_invoice_verify:list");
        m.put("POST /srm_invoice_verify", "supplier_procurement_srm_invoice_verify:add");
        m.put("PUT /srm_invoice_verify", "supplier_procurement_srm_invoice_verify:edit");
        m.put("POST /srm_invoice_verify/import", "supplier_procurement_srm_invoice_verify:add");
        m.put("POST /srm_invoice_verify/save-with-children", "supplier_procurement_srm_invoice_verify:edit");
        m.put("DELETE /srm_invoice_verify/{id}", "supplier_procurement_srm_invoice_verify:remove");
        return m;
    }
}
