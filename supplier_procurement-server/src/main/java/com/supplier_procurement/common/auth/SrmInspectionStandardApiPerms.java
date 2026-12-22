package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmInspectionStandard 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_inspection_standard:*）。
 */
@Component
public class SrmInspectionStandardApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_inspection_standard/page", "supplier_procurement_srm_inspection_standard:list");
        m.put("GET /srm_inspection_standard/tree", "supplier_procurement_srm_inspection_standard:list");
        m.put("GET /srm_inspection_standard/options", "supplier_procurement_srm_inspection_standard:list");
        m.put("GET /srm_inspection_standard/bind-values", "supplier_procurement_srm_inspection_standard:list");
        m.put("GET /srm_inspection_standard/{id}", "supplier_procurement_srm_inspection_standard:list");
        m.put("GET /srm_inspection_standard/{id}/with-children", "supplier_procurement_srm_inspection_standard:list");
        m.put("POST /srm_inspection_standard/export", "supplier_procurement_srm_inspection_standard:list");
        m.put("GET /srm_inspection_standard/import-template", "supplier_procurement_srm_inspection_standard:list");
        m.put("GET /srm_inspection_standard/import/failed", "supplier_procurement_srm_inspection_standard:list");
        m.put("POST /srm_inspection_standard", "supplier_procurement_srm_inspection_standard:add");
        m.put("PUT /srm_inspection_standard", "supplier_procurement_srm_inspection_standard:edit");
        m.put("POST /srm_inspection_standard/import", "supplier_procurement_srm_inspection_standard:add");
        m.put("POST /srm_inspection_standard/save-with-children", "supplier_procurement_srm_inspection_standard:edit");
        m.put("DELETE /srm_inspection_standard/{id}", "supplier_procurement_srm_inspection_standard:remove");
        return m;
    }
}
