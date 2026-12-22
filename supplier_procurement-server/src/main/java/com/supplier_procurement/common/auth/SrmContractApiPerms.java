package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmContract 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_contract:*）。
 */
@Component
public class SrmContractApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_contract/page", "supplier_procurement_srm_contract:list");
        m.put("GET /srm_contract/tree", "supplier_procurement_srm_contract:list");
        m.put("GET /srm_contract/options", "supplier_procurement_srm_contract:list");
        m.put("GET /srm_contract/bind-values", "supplier_procurement_srm_contract:list");
        m.put("GET /srm_contract/{id}", "supplier_procurement_srm_contract:list");
        m.put("GET /srm_contract/{id}/with-children", "supplier_procurement_srm_contract:list");
        m.put("POST /srm_contract/export", "supplier_procurement_srm_contract:list");
        m.put("GET /srm_contract/import-template", "supplier_procurement_srm_contract:list");
        m.put("GET /srm_contract/import/failed", "supplier_procurement_srm_contract:list");
        m.put("POST /srm_contract", "supplier_procurement_srm_contract:add");
        m.put("PUT /srm_contract", "supplier_procurement_srm_contract:edit");
        m.put("POST /srm_contract/import", "supplier_procurement_srm_contract:add");
        m.put("POST /srm_contract/save-with-children", "supplier_procurement_srm_contract:edit");
        m.put("DELETE /srm_contract/{id}", "supplier_procurement_srm_contract:remove");
        return m;
    }
}
