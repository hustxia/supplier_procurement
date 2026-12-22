package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmDeduction 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_deduction:*）。
 */
@Component
public class SrmDeductionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_deduction/page", "supplier_procurement_srm_deduction:list");
        m.put("GET /srm_deduction/tree", "supplier_procurement_srm_deduction:list");
        m.put("GET /srm_deduction/options", "supplier_procurement_srm_deduction:list");
        m.put("GET /srm_deduction/bind-values", "supplier_procurement_srm_deduction:list");
        m.put("GET /srm_deduction/{id}", "supplier_procurement_srm_deduction:list");
        m.put("GET /srm_deduction/{id}/with-children", "supplier_procurement_srm_deduction:list");
        m.put("POST /srm_deduction/export", "supplier_procurement_srm_deduction:list");
        m.put("GET /srm_deduction/import-template", "supplier_procurement_srm_deduction:list");
        m.put("GET /srm_deduction/import/failed", "supplier_procurement_srm_deduction:list");
        m.put("POST /srm_deduction", "supplier_procurement_srm_deduction:add");
        m.put("PUT /srm_deduction", "supplier_procurement_srm_deduction:edit");
        m.put("POST /srm_deduction/import", "supplier_procurement_srm_deduction:add");
        m.put("POST /srm_deduction/save-with-children", "supplier_procurement_srm_deduction:edit");
        m.put("DELETE /srm_deduction/{id}", "supplier_procurement_srm_deduction:remove");
        return m;
    }
}
