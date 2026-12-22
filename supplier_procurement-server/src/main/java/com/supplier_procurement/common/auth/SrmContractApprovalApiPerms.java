package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmContractApproval 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_contract_approval:*）。
 */
@Component
public class SrmContractApprovalApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_contract_approval/page", "supplier_procurement_srm_contract_approval:list");
        m.put("GET /srm_contract_approval/tree", "supplier_procurement_srm_contract_approval:list");
        m.put("GET /srm_contract_approval/options", "supplier_procurement_srm_contract_approval:list");
        m.put("GET /srm_contract_approval/bind-values", "supplier_procurement_srm_contract_approval:list");
        m.put("GET /srm_contract_approval/{id}", "supplier_procurement_srm_contract_approval:list");
        m.put("GET /srm_contract_approval/{id}/with-children", "supplier_procurement_srm_contract_approval:list");
        m.put("POST /srm_contract_approval/export", "supplier_procurement_srm_contract_approval:list");
        m.put("GET /srm_contract_approval/import-template", "supplier_procurement_srm_contract_approval:list");
        m.put("GET /srm_contract_approval/import/failed", "supplier_procurement_srm_contract_approval:list");
        m.put("POST /srm_contract_approval", "supplier_procurement_srm_contract_approval:add");
        m.put("PUT /srm_contract_approval", "supplier_procurement_srm_contract_approval:edit");
        m.put("POST /srm_contract_approval/import", "supplier_procurement_srm_contract_approval:add");
        m.put("POST /srm_contract_approval/save-with-children", "supplier_procurement_srm_contract_approval:edit");
        m.put("DELETE /srm_contract_approval/{id}", "supplier_procurement_srm_contract_approval:remove");
        return m;
    }
}
