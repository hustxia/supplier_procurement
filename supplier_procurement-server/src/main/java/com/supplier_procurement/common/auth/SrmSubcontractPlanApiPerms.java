package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSubcontractPlan 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_subcontract_plan:*）。
 */
@Component
public class SrmSubcontractPlanApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_subcontract_plan/page", "supplier_procurement_srm_subcontract_plan:list");
        m.put("GET /srm_subcontract_plan/tree", "supplier_procurement_srm_subcontract_plan:list");
        m.put("GET /srm_subcontract_plan/options", "supplier_procurement_srm_subcontract_plan:list");
        m.put("GET /srm_subcontract_plan/bind-values", "supplier_procurement_srm_subcontract_plan:list");
        m.put("GET /srm_subcontract_plan/{id}", "supplier_procurement_srm_subcontract_plan:list");
        m.put("GET /srm_subcontract_plan/{id}/with-children", "supplier_procurement_srm_subcontract_plan:list");
        m.put("POST /srm_subcontract_plan/export", "supplier_procurement_srm_subcontract_plan:list");
        m.put("GET /srm_subcontract_plan/import-template", "supplier_procurement_srm_subcontract_plan:list");
        m.put("GET /srm_subcontract_plan/import/failed", "supplier_procurement_srm_subcontract_plan:list");
        m.put("POST /srm_subcontract_plan", "supplier_procurement_srm_subcontract_plan:add");
        m.put("PUT /srm_subcontract_plan", "supplier_procurement_srm_subcontract_plan:edit");
        m.put("POST /srm_subcontract_plan/import", "supplier_procurement_srm_subcontract_plan:add");
        m.put("POST /srm_subcontract_plan/save-with-children", "supplier_procurement_srm_subcontract_plan:edit");
        m.put("DELETE /srm_subcontract_plan/{id}", "supplier_procurement_srm_subcontract_plan:remove");
        return m;
    }
}
