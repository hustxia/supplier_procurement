package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmContractSupplement 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_contract_supplement:*）。
 */
@Component
public class SrmContractSupplementApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_contract_supplement/page", "supplier_procurement_srm_contract_supplement:list");
        m.put("GET /srm_contract_supplement/tree", "supplier_procurement_srm_contract_supplement:list");
        m.put("GET /srm_contract_supplement/options", "supplier_procurement_srm_contract_supplement:list");
        m.put("GET /srm_contract_supplement/bind-values", "supplier_procurement_srm_contract_supplement:list");
        m.put("GET /srm_contract_supplement/{id}", "supplier_procurement_srm_contract_supplement:list");
        m.put("GET /srm_contract_supplement/{id}/with-children", "supplier_procurement_srm_contract_supplement:list");
        m.put("POST /srm_contract_supplement/export", "supplier_procurement_srm_contract_supplement:list");
        m.put("GET /srm_contract_supplement/import-template", "supplier_procurement_srm_contract_supplement:list");
        m.put("GET /srm_contract_supplement/import/failed", "supplier_procurement_srm_contract_supplement:list");
        m.put("POST /srm_contract_supplement", "supplier_procurement_srm_contract_supplement:add");
        m.put("PUT /srm_contract_supplement", "supplier_procurement_srm_contract_supplement:edit");
        m.put("POST /srm_contract_supplement/import", "supplier_procurement_srm_contract_supplement:add");
        m.put("POST /srm_contract_supplement/save-with-children", "supplier_procurement_srm_contract_supplement:edit");
        m.put("DELETE /srm_contract_supplement/{id}", "supplier_procurement_srm_contract_supplement:remove");
        return m;
    }
}
