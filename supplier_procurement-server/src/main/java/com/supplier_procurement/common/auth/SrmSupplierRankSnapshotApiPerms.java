package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierRankSnapshot 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_rank_snapshot:*）。
 */
@Component
public class SrmSupplierRankSnapshotApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_rank_snapshot/page", "supplier_procurement_srm_supplier_rank_snapshot:list");
        m.put("GET /srm_supplier_rank_snapshot/tree", "supplier_procurement_srm_supplier_rank_snapshot:list");
        m.put("GET /srm_supplier_rank_snapshot/options", "supplier_procurement_srm_supplier_rank_snapshot:list");
        m.put("GET /srm_supplier_rank_snapshot/bind-values", "supplier_procurement_srm_supplier_rank_snapshot:list");
        m.put("GET /srm_supplier_rank_snapshot/{id}", "supplier_procurement_srm_supplier_rank_snapshot:list");
        m.put("GET /srm_supplier_rank_snapshot/{id}/with-children", "supplier_procurement_srm_supplier_rank_snapshot:list");
        m.put("POST /srm_supplier_rank_snapshot/export", "supplier_procurement_srm_supplier_rank_snapshot:list");
        m.put("GET /srm_supplier_rank_snapshot/import-template", "supplier_procurement_srm_supplier_rank_snapshot:list");
        m.put("GET /srm_supplier_rank_snapshot/import/failed", "supplier_procurement_srm_supplier_rank_snapshot:list");
        m.put("POST /srm_supplier_rank_snapshot", "supplier_procurement_srm_supplier_rank_snapshot:add");
        m.put("PUT /srm_supplier_rank_snapshot", "supplier_procurement_srm_supplier_rank_snapshot:edit");
        m.put("POST /srm_supplier_rank_snapshot/import", "supplier_procurement_srm_supplier_rank_snapshot:add");
        m.put("POST /srm_supplier_rank_snapshot/save-with-children", "supplier_procurement_srm_supplier_rank_snapshot:edit");
        m.put("DELETE /srm_supplier_rank_snapshot/{id}", "supplier_procurement_srm_supplier_rank_snapshot:remove");
        return m;
    }
}
