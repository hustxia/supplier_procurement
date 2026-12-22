package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmAccountPayable 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_account_payable:*）。
 */
@Component
public class SrmAccountPayableApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_account_payable/page", "supplier_procurement_srm_account_payable:list");
        m.put("GET /srm_account_payable/tree", "supplier_procurement_srm_account_payable:list");
        m.put("GET /srm_account_payable/options", "supplier_procurement_srm_account_payable:list");
        m.put("GET /srm_account_payable/bind-values", "supplier_procurement_srm_account_payable:list");
        m.put("GET /srm_account_payable/{id}", "supplier_procurement_srm_account_payable:list");
        m.put("GET /srm_account_payable/{id}/with-children", "supplier_procurement_srm_account_payable:list");
        m.put("POST /srm_account_payable/export", "supplier_procurement_srm_account_payable:list");
        m.put("GET /srm_account_payable/import-template", "supplier_procurement_srm_account_payable:list");
        m.put("GET /srm_account_payable/import/failed", "supplier_procurement_srm_account_payable:list");
        m.put("POST /srm_account_payable", "supplier_procurement_srm_account_payable:add");
        m.put("PUT /srm_account_payable", "supplier_procurement_srm_account_payable:edit");
        m.put("POST /srm_account_payable/import", "supplier_procurement_srm_account_payable:add");
        m.put("POST /srm_account_payable/save-with-children", "supplier_procurement_srm_account_payable:edit");
        m.put("DELETE /srm_account_payable/{id}", "supplier_procurement_srm_account_payable:remove");
        return m;
    }
}
