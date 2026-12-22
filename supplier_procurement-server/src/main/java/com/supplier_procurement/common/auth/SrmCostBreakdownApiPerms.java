package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmCostBreakdown 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_cost_breakdown:*）。
 */
@Component
public class SrmCostBreakdownApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_cost_breakdown/page", "supplier_procurement_srm_cost_breakdown:list");
        m.put("GET /srm_cost_breakdown/tree", "supplier_procurement_srm_cost_breakdown:list");
        m.put("GET /srm_cost_breakdown/options", "supplier_procurement_srm_cost_breakdown:list");
        m.put("GET /srm_cost_breakdown/bind-values", "supplier_procurement_srm_cost_breakdown:list");
        m.put("GET /srm_cost_breakdown/{id}", "supplier_procurement_srm_cost_breakdown:list");
        m.put("GET /srm_cost_breakdown/{id}/with-children", "supplier_procurement_srm_cost_breakdown:list");
        m.put("POST /srm_cost_breakdown/export", "supplier_procurement_srm_cost_breakdown:list");
        m.put("GET /srm_cost_breakdown/import-template", "supplier_procurement_srm_cost_breakdown:list");
        m.put("GET /srm_cost_breakdown/import/failed", "supplier_procurement_srm_cost_breakdown:list");
        m.put("POST /srm_cost_breakdown", "supplier_procurement_srm_cost_breakdown:add");
        m.put("PUT /srm_cost_breakdown", "supplier_procurement_srm_cost_breakdown:edit");
        m.put("POST /srm_cost_breakdown/import", "supplier_procurement_srm_cost_breakdown:add");
        m.put("POST /srm_cost_breakdown/save-with-children", "supplier_procurement_srm_cost_breakdown:edit");
        m.put("DELETE /srm_cost_breakdown/{id}", "supplier_procurement_srm_cost_breakdown:remove");
        return m;
    }
}
