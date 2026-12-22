package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmContractGuarantee 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_contract_guarantee:*）。
 */
@Component
public class SrmContractGuaranteeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_contract_guarantee/page", "supplier_procurement_srm_contract_guarantee:list");
        m.put("GET /srm_contract_guarantee/tree", "supplier_procurement_srm_contract_guarantee:list");
        m.put("GET /srm_contract_guarantee/options", "supplier_procurement_srm_contract_guarantee:list");
        m.put("GET /srm_contract_guarantee/bind-values", "supplier_procurement_srm_contract_guarantee:list");
        m.put("GET /srm_contract_guarantee/{id}", "supplier_procurement_srm_contract_guarantee:list");
        m.put("GET /srm_contract_guarantee/{id}/with-children", "supplier_procurement_srm_contract_guarantee:list");
        m.put("POST /srm_contract_guarantee/export", "supplier_procurement_srm_contract_guarantee:list");
        m.put("GET /srm_contract_guarantee/import-template", "supplier_procurement_srm_contract_guarantee:list");
        m.put("GET /srm_contract_guarantee/import/failed", "supplier_procurement_srm_contract_guarantee:list");
        m.put("POST /srm_contract_guarantee", "supplier_procurement_srm_contract_guarantee:add");
        m.put("PUT /srm_contract_guarantee", "supplier_procurement_srm_contract_guarantee:edit");
        m.put("POST /srm_contract_guarantee/import", "supplier_procurement_srm_contract_guarantee:add");
        m.put("POST /srm_contract_guarantee/save-with-children", "supplier_procurement_srm_contract_guarantee:edit");
        m.put("DELETE /srm_contract_guarantee/{id}", "supplier_procurement_srm_contract_guarantee:remove");
        return m;
    }
}
