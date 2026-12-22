package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierBalance 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_balance:*）。
 */
@Component
public class SrmSupplierBalanceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_balance/page", "supplier_procurement_srm_supplier_balance:list");
        m.put("GET /srm_supplier_balance/tree", "supplier_procurement_srm_supplier_balance:list");
        m.put("GET /srm_supplier_balance/options", "supplier_procurement_srm_supplier_balance:list");
        m.put("GET /srm_supplier_balance/bind-values", "supplier_procurement_srm_supplier_balance:list");
        m.put("GET /srm_supplier_balance/{id}", "supplier_procurement_srm_supplier_balance:list");
        m.put("GET /srm_supplier_balance/{id}/with-children", "supplier_procurement_srm_supplier_balance:list");
        m.put("POST /srm_supplier_balance/export", "supplier_procurement_srm_supplier_balance:list");
        m.put("GET /srm_supplier_balance/import-template", "supplier_procurement_srm_supplier_balance:list");
        m.put("GET /srm_supplier_balance/import/failed", "supplier_procurement_srm_supplier_balance:list");
        m.put("POST /srm_supplier_balance", "supplier_procurement_srm_supplier_balance:add");
        m.put("PUT /srm_supplier_balance", "supplier_procurement_srm_supplier_balance:edit");
        m.put("POST /srm_supplier_balance/import", "supplier_procurement_srm_supplier_balance:add");
        m.put("POST /srm_supplier_balance/save-with-children", "supplier_procurement_srm_supplier_balance:edit");
        m.put("DELETE /srm_supplier_balance/{id}", "supplier_procurement_srm_supplier_balance:remove");
        return m;
    }
}
