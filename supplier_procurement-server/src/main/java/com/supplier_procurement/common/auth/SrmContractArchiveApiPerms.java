package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmContractArchive 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_contract_archive:*）。
 */
@Component
public class SrmContractArchiveApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_contract_archive/page", "supplier_procurement_srm_contract_archive:list");
        m.put("GET /srm_contract_archive/tree", "supplier_procurement_srm_contract_archive:list");
        m.put("GET /srm_contract_archive/options", "supplier_procurement_srm_contract_archive:list");
        m.put("GET /srm_contract_archive/bind-values", "supplier_procurement_srm_contract_archive:list");
        m.put("GET /srm_contract_archive/{id}", "supplier_procurement_srm_contract_archive:list");
        m.put("GET /srm_contract_archive/{id}/with-children", "supplier_procurement_srm_contract_archive:list");
        m.put("POST /srm_contract_archive/export", "supplier_procurement_srm_contract_archive:list");
        m.put("GET /srm_contract_archive/import-template", "supplier_procurement_srm_contract_archive:list");
        m.put("GET /srm_contract_archive/import/failed", "supplier_procurement_srm_contract_archive:list");
        m.put("POST /srm_contract_archive", "supplier_procurement_srm_contract_archive:add");
        m.put("PUT /srm_contract_archive", "supplier_procurement_srm_contract_archive:edit");
        m.put("POST /srm_contract_archive/import", "supplier_procurement_srm_contract_archive:add");
        m.put("POST /srm_contract_archive/save-with-children", "supplier_procurement_srm_contract_archive:edit");
        m.put("DELETE /srm_contract_archive/{id}", "supplier_procurement_srm_contract_archive:remove");
        return m;
    }
}
