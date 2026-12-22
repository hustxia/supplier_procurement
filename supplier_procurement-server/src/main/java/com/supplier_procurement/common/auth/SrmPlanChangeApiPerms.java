package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPlanChange 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_plan_change:*）。
 */
@Component
public class SrmPlanChangeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_plan_change/page", "supplier_procurement_srm_plan_change:list");
        m.put("GET /srm_plan_change/tree", "supplier_procurement_srm_plan_change:list");
        m.put("GET /srm_plan_change/options", "supplier_procurement_srm_plan_change:list");
        m.put("GET /srm_plan_change/bind-values", "supplier_procurement_srm_plan_change:list");
        m.put("GET /srm_plan_change/{id}", "supplier_procurement_srm_plan_change:list");
        m.put("GET /srm_plan_change/{id}/with-children", "supplier_procurement_srm_plan_change:list");
        m.put("POST /srm_plan_change/export", "supplier_procurement_srm_plan_change:list");
        m.put("GET /srm_plan_change/import-template", "supplier_procurement_srm_plan_change:list");
        m.put("GET /srm_plan_change/import/failed", "supplier_procurement_srm_plan_change:list");
        m.put("POST /srm_plan_change", "supplier_procurement_srm_plan_change:add");
        m.put("PUT /srm_plan_change", "supplier_procurement_srm_plan_change:edit");
        m.put("POST /srm_plan_change/import", "supplier_procurement_srm_plan_change:add");
        m.put("POST /srm_plan_change/save-with-children", "supplier_procurement_srm_plan_change:edit");
        m.put("DELETE /srm_plan_change/{id}", "supplier_procurement_srm_plan_change:remove");
        return m;
    }
}
