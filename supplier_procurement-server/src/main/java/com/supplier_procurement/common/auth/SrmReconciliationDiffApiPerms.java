package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmReconciliationDiff 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_reconciliation_diff:*）。
 */
@Component
public class SrmReconciliationDiffApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_reconciliation_diff/page", "supplier_procurement_srm_reconciliation_diff:list");
        m.put("GET /srm_reconciliation_diff/tree", "supplier_procurement_srm_reconciliation_diff:list");
        m.put("GET /srm_reconciliation_diff/options", "supplier_procurement_srm_reconciliation_diff:list");
        m.put("GET /srm_reconciliation_diff/bind-values", "supplier_procurement_srm_reconciliation_diff:list");
        m.put("GET /srm_reconciliation_diff/{id}", "supplier_procurement_srm_reconciliation_diff:list");
        m.put("GET /srm_reconciliation_diff/{id}/with-children", "supplier_procurement_srm_reconciliation_diff:list");
        m.put("POST /srm_reconciliation_diff/export", "supplier_procurement_srm_reconciliation_diff:list");
        m.put("GET /srm_reconciliation_diff/import-template", "supplier_procurement_srm_reconciliation_diff:list");
        m.put("GET /srm_reconciliation_diff/import/failed", "supplier_procurement_srm_reconciliation_diff:list");
        m.put("POST /srm_reconciliation_diff", "supplier_procurement_srm_reconciliation_diff:add");
        m.put("PUT /srm_reconciliation_diff", "supplier_procurement_srm_reconciliation_diff:edit");
        m.put("POST /srm_reconciliation_diff/import", "supplier_procurement_srm_reconciliation_diff:add");
        m.put("POST /srm_reconciliation_diff/save-with-children", "supplier_procurement_srm_reconciliation_diff:edit");
        m.put("DELETE /srm_reconciliation_diff/{id}", "supplier_procurement_srm_reconciliation_diff:remove");
        return m;
    }
}
