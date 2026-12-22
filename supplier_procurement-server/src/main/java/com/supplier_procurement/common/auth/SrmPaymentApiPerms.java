package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPayment 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_payment:*）。
 */
@Component
public class SrmPaymentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_payment/page", "supplier_procurement_srm_payment:list");
        m.put("GET /srm_payment/tree", "supplier_procurement_srm_payment:list");
        m.put("GET /srm_payment/options", "supplier_procurement_srm_payment:list");
        m.put("GET /srm_payment/bind-values", "supplier_procurement_srm_payment:list");
        m.put("GET /srm_payment/{id}", "supplier_procurement_srm_payment:list");
        m.put("GET /srm_payment/{id}/with-children", "supplier_procurement_srm_payment:list");
        m.put("POST /srm_payment/export", "supplier_procurement_srm_payment:list");
        m.put("GET /srm_payment/import-template", "supplier_procurement_srm_payment:list");
        m.put("GET /srm_payment/import/failed", "supplier_procurement_srm_payment:list");
        m.put("POST /srm_payment", "supplier_procurement_srm_payment:add");
        m.put("PUT /srm_payment", "supplier_procurement_srm_payment:edit");
        m.put("POST /srm_payment/import", "supplier_procurement_srm_payment:add");
        m.put("POST /srm_payment/save-with-children", "supplier_procurement_srm_payment:edit");
        m.put("DELETE /srm_payment/{id}", "supplier_procurement_srm_payment:remove");
        return m;
    }
}
