package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmDemandPool 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_demand_pool:*）。
 */
@Component
public class SrmDemandPoolApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_demand_pool/page", "supplier_procurement_srm_demand_pool:list");
        m.put("GET /srm_demand_pool/tree", "supplier_procurement_srm_demand_pool:list");
        m.put("GET /srm_demand_pool/options", "supplier_procurement_srm_demand_pool:list");
        m.put("GET /srm_demand_pool/bind-values", "supplier_procurement_srm_demand_pool:list");
        m.put("GET /srm_demand_pool/{id}", "supplier_procurement_srm_demand_pool:list");
        m.put("GET /srm_demand_pool/{id}/with-children", "supplier_procurement_srm_demand_pool:list");
        m.put("POST /srm_demand_pool/export", "supplier_procurement_srm_demand_pool:list");
        m.put("GET /srm_demand_pool/import-template", "supplier_procurement_srm_demand_pool:list");
        m.put("GET /srm_demand_pool/import/failed", "supplier_procurement_srm_demand_pool:list");
        m.put("POST /srm_demand_pool", "supplier_procurement_srm_demand_pool:add");
        m.put("PUT /srm_demand_pool", "supplier_procurement_srm_demand_pool:edit");
        m.put("POST /srm_demand_pool/import", "supplier_procurement_srm_demand_pool:add");
        m.put("POST /srm_demand_pool/save-with-children", "supplier_procurement_srm_demand_pool:edit");
        m.put("DELETE /srm_demand_pool/{id}", "supplier_procurement_srm_demand_pool:remove");
        return m;
    }
}
