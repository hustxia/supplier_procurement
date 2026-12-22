package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPaymentTerm 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_payment_term:*）。
 */
@Component
public class SrmPaymentTermApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_payment_term/page", "supplier_procurement_srm_payment_term:list");
        m.put("GET /srm_payment_term/tree", "supplier_procurement_srm_payment_term:list");
        m.put("GET /srm_payment_term/options", "supplier_procurement_srm_payment_term:list");
        m.put("GET /srm_payment_term/bind-values", "supplier_procurement_srm_payment_term:list");
        m.put("GET /srm_payment_term/{id}", "supplier_procurement_srm_payment_term:list");
        m.put("GET /srm_payment_term/{id}/with-children", "supplier_procurement_srm_payment_term:list");
        m.put("POST /srm_payment_term/export", "supplier_procurement_srm_payment_term:list");
        m.put("GET /srm_payment_term/import-template", "supplier_procurement_srm_payment_term:list");
        m.put("GET /srm_payment_term/import/failed", "supplier_procurement_srm_payment_term:list");
        m.put("POST /srm_payment_term", "supplier_procurement_srm_payment_term:add");
        m.put("PUT /srm_payment_term", "supplier_procurement_srm_payment_term:edit");
        m.put("POST /srm_payment_term/import", "supplier_procurement_srm_payment_term:add");
        m.put("POST /srm_payment_term/save-with-children", "supplier_procurement_srm_payment_term:edit");
        m.put("DELETE /srm_payment_term/{id}", "supplier_procurement_srm_payment_term:remove");
        return m;
    }
}
