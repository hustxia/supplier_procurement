package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmConflictInterest 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_conflict_interest:*）。
 */
@Component
public class SrmConflictInterestApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_conflict_interest/page", "supplier_procurement_srm_conflict_interest:list");
        m.put("GET /srm_conflict_interest/tree", "supplier_procurement_srm_conflict_interest:list");
        m.put("GET /srm_conflict_interest/options", "supplier_procurement_srm_conflict_interest:list");
        m.put("GET /srm_conflict_interest/bind-values", "supplier_procurement_srm_conflict_interest:list");
        m.put("GET /srm_conflict_interest/{id}", "supplier_procurement_srm_conflict_interest:list");
        m.put("GET /srm_conflict_interest/{id}/with-children", "supplier_procurement_srm_conflict_interest:list");
        m.put("POST /srm_conflict_interest/export", "supplier_procurement_srm_conflict_interest:list");
        m.put("GET /srm_conflict_interest/import-template", "supplier_procurement_srm_conflict_interest:list");
        m.put("GET /srm_conflict_interest/import/failed", "supplier_procurement_srm_conflict_interest:list");
        m.put("POST /srm_conflict_interest", "supplier_procurement_srm_conflict_interest:add");
        m.put("PUT /srm_conflict_interest", "supplier_procurement_srm_conflict_interest:edit");
        m.put("POST /srm_conflict_interest/import", "supplier_procurement_srm_conflict_interest:add");
        m.put("POST /srm_conflict_interest/save-with-children", "supplier_procurement_srm_conflict_interest:edit");
        m.put("DELETE /srm_conflict_interest/{id}", "supplier_procurement_srm_conflict_interest:remove");
        return m;
    }
}
