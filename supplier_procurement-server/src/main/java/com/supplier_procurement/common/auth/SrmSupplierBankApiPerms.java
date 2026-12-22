package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierBank 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_bank:*）。
 */
@Component
public class SrmSupplierBankApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_bank/page", "supplier_procurement_srm_supplier_bank:list");
        m.put("GET /srm_supplier_bank/tree", "supplier_procurement_srm_supplier_bank:list");
        m.put("GET /srm_supplier_bank/options", "supplier_procurement_srm_supplier_bank:list");
        m.put("GET /srm_supplier_bank/bind-values", "supplier_procurement_srm_supplier_bank:list");
        m.put("GET /srm_supplier_bank/{id}", "supplier_procurement_srm_supplier_bank:list");
        m.put("GET /srm_supplier_bank/{id}/with-children", "supplier_procurement_srm_supplier_bank:list");
        m.put("POST /srm_supplier_bank/export", "supplier_procurement_srm_supplier_bank:list");
        m.put("GET /srm_supplier_bank/import-template", "supplier_procurement_srm_supplier_bank:list");
        m.put("GET /srm_supplier_bank/import/failed", "supplier_procurement_srm_supplier_bank:list");
        m.put("POST /srm_supplier_bank", "supplier_procurement_srm_supplier_bank:add");
        m.put("PUT /srm_supplier_bank", "supplier_procurement_srm_supplier_bank:edit");
        m.put("POST /srm_supplier_bank/import", "supplier_procurement_srm_supplier_bank:add");
        m.put("POST /srm_supplier_bank/save-with-children", "supplier_procurement_srm_supplier_bank:edit");
        m.put("DELETE /srm_supplier_bank/{id}", "supplier_procurement_srm_supplier_bank:remove");
        return m;
    }
}
