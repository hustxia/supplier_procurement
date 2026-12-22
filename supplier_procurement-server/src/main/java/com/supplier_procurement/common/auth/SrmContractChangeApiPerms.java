package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmContractChange 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_contract_change:*）。
 */
@Component
public class SrmContractChangeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_contract_change/page", "supplier_procurement_srm_contract_change:list");
        m.put("GET /srm_contract_change/tree", "supplier_procurement_srm_contract_change:list");
        m.put("GET /srm_contract_change/options", "supplier_procurement_srm_contract_change:list");
        m.put("GET /srm_contract_change/bind-values", "supplier_procurement_srm_contract_change:list");
        m.put("GET /srm_contract_change/{id}", "supplier_procurement_srm_contract_change:list");
        m.put("GET /srm_contract_change/{id}/with-children", "supplier_procurement_srm_contract_change:list");
        m.put("POST /srm_contract_change/export", "supplier_procurement_srm_contract_change:list");
        m.put("GET /srm_contract_change/import-template", "supplier_procurement_srm_contract_change:list");
        m.put("GET /srm_contract_change/import/failed", "supplier_procurement_srm_contract_change:list");
        m.put("POST /srm_contract_change", "supplier_procurement_srm_contract_change:add");
        m.put("PUT /srm_contract_change", "supplier_procurement_srm_contract_change:edit");
        m.put("POST /srm_contract_change/import", "supplier_procurement_srm_contract_change:add");
        m.put("POST /srm_contract_change/save-with-children", "supplier_procurement_srm_contract_change:edit");
        m.put("DELETE /srm_contract_change/{id}", "supplier_procurement_srm_contract_change:remove");
        return m;
    }
}
