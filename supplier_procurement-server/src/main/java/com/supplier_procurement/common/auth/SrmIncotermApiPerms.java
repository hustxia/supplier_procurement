package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmIncoterm 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_incoterm:*）。
 */
@Component
public class SrmIncotermApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_incoterm/page", "supplier_procurement_srm_incoterm:list");
        m.put("GET /srm_incoterm/tree", "supplier_procurement_srm_incoterm:list");
        m.put("GET /srm_incoterm/options", "supplier_procurement_srm_incoterm:list");
        m.put("GET /srm_incoterm/bind-values", "supplier_procurement_srm_incoterm:list");
        m.put("GET /srm_incoterm/{id}", "supplier_procurement_srm_incoterm:list");
        m.put("GET /srm_incoterm/{id}/with-children", "supplier_procurement_srm_incoterm:list");
        m.put("POST /srm_incoterm/export", "supplier_procurement_srm_incoterm:list");
        m.put("GET /srm_incoterm/import-template", "supplier_procurement_srm_incoterm:list");
        m.put("GET /srm_incoterm/import/failed", "supplier_procurement_srm_incoterm:list");
        m.put("POST /srm_incoterm", "supplier_procurement_srm_incoterm:add");
        m.put("PUT /srm_incoterm", "supplier_procurement_srm_incoterm:edit");
        m.put("POST /srm_incoterm/import", "supplier_procurement_srm_incoterm:add");
        m.put("POST /srm_incoterm/save-with-children", "supplier_procurement_srm_incoterm:edit");
        m.put("DELETE /srm_incoterm/{id}", "supplier_procurement_srm_incoterm:remove");
        return m;
    }
}
