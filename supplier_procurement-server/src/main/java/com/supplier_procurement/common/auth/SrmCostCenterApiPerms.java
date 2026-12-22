package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmCostCenter 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_cost_center:*）。
 */
@Component
public class SrmCostCenterApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_cost_center/page", "supplier_procurement_srm_cost_center:list");
        m.put("GET /srm_cost_center/tree", "supplier_procurement_srm_cost_center:list");
        m.put("GET /srm_cost_center/options", "supplier_procurement_srm_cost_center:list");
        m.put("GET /srm_cost_center/bind-values", "supplier_procurement_srm_cost_center:list");
        m.put("GET /srm_cost_center/{id}", "supplier_procurement_srm_cost_center:list");
        m.put("GET /srm_cost_center/{id}/with-children", "supplier_procurement_srm_cost_center:list");
        m.put("POST /srm_cost_center/export", "supplier_procurement_srm_cost_center:list");
        m.put("GET /srm_cost_center/import-template", "supplier_procurement_srm_cost_center:list");
        m.put("GET /srm_cost_center/import/failed", "supplier_procurement_srm_cost_center:list");
        m.put("POST /srm_cost_center", "supplier_procurement_srm_cost_center:add");
        m.put("PUT /srm_cost_center", "supplier_procurement_srm_cost_center:edit");
        m.put("POST /srm_cost_center/import", "supplier_procurement_srm_cost_center:add");
        m.put("POST /srm_cost_center/save-with-children", "supplier_procurement_srm_cost_center:edit");
        m.put("DELETE /srm_cost_center/{id}", "supplier_procurement_srm_cost_center:remove");
        return m;
    }
}
