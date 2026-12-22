package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPrepayment 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_prepayment:*）。
 */
@Component
public class SrmPrepaymentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_prepayment/page", "supplier_procurement_srm_prepayment:list");
        m.put("GET /srm_prepayment/tree", "supplier_procurement_srm_prepayment:list");
        m.put("GET /srm_prepayment/options", "supplier_procurement_srm_prepayment:list");
        m.put("GET /srm_prepayment/bind-values", "supplier_procurement_srm_prepayment:list");
        m.put("GET /srm_prepayment/{id}", "supplier_procurement_srm_prepayment:list");
        m.put("GET /srm_prepayment/{id}/with-children", "supplier_procurement_srm_prepayment:list");
        m.put("POST /srm_prepayment/export", "supplier_procurement_srm_prepayment:list");
        m.put("GET /srm_prepayment/import-template", "supplier_procurement_srm_prepayment:list");
        m.put("GET /srm_prepayment/import/failed", "supplier_procurement_srm_prepayment:list");
        m.put("POST /srm_prepayment", "supplier_procurement_srm_prepayment:add");
        m.put("PUT /srm_prepayment", "supplier_procurement_srm_prepayment:edit");
        m.put("POST /srm_prepayment/import", "supplier_procurement_srm_prepayment:add");
        m.put("POST /srm_prepayment/save-with-children", "supplier_procurement_srm_prepayment:edit");
        m.put("DELETE /srm_prepayment/{id}", "supplier_procurement_srm_prepayment:remove");
        return m;
    }
}
