package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierRanking 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_ranking:*）。
 */
@Component
public class SrmSupplierRankingApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_ranking/page", "supplier_procurement_srm_supplier_ranking:list");
        m.put("GET /srm_supplier_ranking/tree", "supplier_procurement_srm_supplier_ranking:list");
        m.put("GET /srm_supplier_ranking/options", "supplier_procurement_srm_supplier_ranking:list");
        m.put("GET /srm_supplier_ranking/bind-values", "supplier_procurement_srm_supplier_ranking:list");
        m.put("GET /srm_supplier_ranking/{id}", "supplier_procurement_srm_supplier_ranking:list");
        m.put("GET /srm_supplier_ranking/{id}/with-children", "supplier_procurement_srm_supplier_ranking:list");
        m.put("POST /srm_supplier_ranking/export", "supplier_procurement_srm_supplier_ranking:list");
        m.put("GET /srm_supplier_ranking/import-template", "supplier_procurement_srm_supplier_ranking:list");
        m.put("GET /srm_supplier_ranking/import/failed", "supplier_procurement_srm_supplier_ranking:list");
        m.put("POST /srm_supplier_ranking", "supplier_procurement_srm_supplier_ranking:add");
        m.put("PUT /srm_supplier_ranking", "supplier_procurement_srm_supplier_ranking:edit");
        m.put("POST /srm_supplier_ranking/import", "supplier_procurement_srm_supplier_ranking:add");
        m.put("POST /srm_supplier_ranking/save-with-children", "supplier_procurement_srm_supplier_ranking:edit");
        m.put("DELETE /srm_supplier_ranking/{id}", "supplier_procurement_srm_supplier_ranking:remove");
        return m;
    }
}
