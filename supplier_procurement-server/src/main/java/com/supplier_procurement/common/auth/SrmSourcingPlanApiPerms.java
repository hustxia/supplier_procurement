package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSourcingPlan 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_sourcing_plan:*）。
 */
@Component
public class SrmSourcingPlanApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_sourcing_plan/page", "supplier_procurement_srm_sourcing_plan:list");
        m.put("GET /srm_sourcing_plan/tree", "supplier_procurement_srm_sourcing_plan:list");
        m.put("GET /srm_sourcing_plan/options", "supplier_procurement_srm_sourcing_plan:list");
        m.put("GET /srm_sourcing_plan/bind-values", "supplier_procurement_srm_sourcing_plan:list");
        m.put("GET /srm_sourcing_plan/{id}", "supplier_procurement_srm_sourcing_plan:list");
        m.put("GET /srm_sourcing_plan/{id}/with-children", "supplier_procurement_srm_sourcing_plan:list");
        m.put("POST /srm_sourcing_plan/export", "supplier_procurement_srm_sourcing_plan:list");
        m.put("GET /srm_sourcing_plan/import-template", "supplier_procurement_srm_sourcing_plan:list");
        m.put("GET /srm_sourcing_plan/import/failed", "supplier_procurement_srm_sourcing_plan:list");
        m.put("POST /srm_sourcing_plan", "supplier_procurement_srm_sourcing_plan:add");
        m.put("PUT /srm_sourcing_plan", "supplier_procurement_srm_sourcing_plan:edit");
        m.put("POST /srm_sourcing_plan/import", "supplier_procurement_srm_sourcing_plan:add");
        m.put("POST /srm_sourcing_plan/save-with-children", "supplier_procurement_srm_sourcing_plan:edit");
        m.put("DELETE /srm_sourcing_plan/{id}", "supplier_procurement_srm_sourcing_plan:remove");
        return m;
    }
}
