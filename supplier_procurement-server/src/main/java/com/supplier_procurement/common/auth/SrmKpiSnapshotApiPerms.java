package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmKpiSnapshot 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_kpi_snapshot:*）。
 */
@Component
public class SrmKpiSnapshotApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_kpi_snapshot/page", "supplier_procurement_srm_kpi_snapshot:list");
        m.put("GET /srm_kpi_snapshot/tree", "supplier_procurement_srm_kpi_snapshot:list");
        m.put("GET /srm_kpi_snapshot/options", "supplier_procurement_srm_kpi_snapshot:list");
        m.put("GET /srm_kpi_snapshot/bind-values", "supplier_procurement_srm_kpi_snapshot:list");
        m.put("GET /srm_kpi_snapshot/{id}", "supplier_procurement_srm_kpi_snapshot:list");
        m.put("GET /srm_kpi_snapshot/{id}/with-children", "supplier_procurement_srm_kpi_snapshot:list");
        m.put("POST /srm_kpi_snapshot/export", "supplier_procurement_srm_kpi_snapshot:list");
        m.put("GET /srm_kpi_snapshot/import-template", "supplier_procurement_srm_kpi_snapshot:list");
        m.put("GET /srm_kpi_snapshot/import/failed", "supplier_procurement_srm_kpi_snapshot:list");
        m.put("POST /srm_kpi_snapshot", "supplier_procurement_srm_kpi_snapshot:add");
        m.put("PUT /srm_kpi_snapshot", "supplier_procurement_srm_kpi_snapshot:edit");
        m.put("POST /srm_kpi_snapshot/import", "supplier_procurement_srm_kpi_snapshot:add");
        m.put("POST /srm_kpi_snapshot/save-with-children", "supplier_procurement_srm_kpi_snapshot:edit");
        m.put("DELETE /srm_kpi_snapshot/{id}", "supplier_procurement_srm_kpi_snapshot:remove");
        return m;
    }
}
