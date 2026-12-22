package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmContractPerformance 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_contract_performance:*）。
 */
@Component
public class SrmContractPerformanceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_contract_performance/page", "supplier_procurement_srm_contract_performance:list");
        m.put("GET /srm_contract_performance/tree", "supplier_procurement_srm_contract_performance:list");
        m.put("GET /srm_contract_performance/options", "supplier_procurement_srm_contract_performance:list");
        m.put("GET /srm_contract_performance/bind-values", "supplier_procurement_srm_contract_performance:list");
        m.put("GET /srm_contract_performance/{id}", "supplier_procurement_srm_contract_performance:list");
        m.put("GET /srm_contract_performance/{id}/with-children", "supplier_procurement_srm_contract_performance:list");
        m.put("POST /srm_contract_performance/export", "supplier_procurement_srm_contract_performance:list");
        m.put("GET /srm_contract_performance/import-template", "supplier_procurement_srm_contract_performance:list");
        m.put("GET /srm_contract_performance/import/failed", "supplier_procurement_srm_contract_performance:list");
        m.put("POST /srm_contract_performance", "supplier_procurement_srm_contract_performance:add");
        m.put("PUT /srm_contract_performance", "supplier_procurement_srm_contract_performance:edit");
        m.put("POST /srm_contract_performance/import", "supplier_procurement_srm_contract_performance:add");
        m.put("POST /srm_contract_performance/save-with-children", "supplier_procurement_srm_contract_performance:edit");
        m.put("DELETE /srm_contract_performance/{id}", "supplier_procurement_srm_contract_performance:remove");
        return m;
    }
}
