package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmInspection 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_inspection:*）。
 */
@Component
public class SrmInspectionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_inspection/page", "supplier_procurement_srm_inspection:list");
        m.put("GET /srm_inspection/tree", "supplier_procurement_srm_inspection:list");
        m.put("GET /srm_inspection/options", "supplier_procurement_srm_inspection:list");
        m.put("GET /srm_inspection/bind-values", "supplier_procurement_srm_inspection:list");
        m.put("GET /srm_inspection/{id}", "supplier_procurement_srm_inspection:list");
        m.put("GET /srm_inspection/{id}/with-children", "supplier_procurement_srm_inspection:list");
        m.put("POST /srm_inspection/export", "supplier_procurement_srm_inspection:list");
        m.put("GET /srm_inspection/import-template", "supplier_procurement_srm_inspection:list");
        m.put("GET /srm_inspection/import/failed", "supplier_procurement_srm_inspection:list");
        m.put("POST /srm_inspection", "supplier_procurement_srm_inspection:add");
        m.put("PUT /srm_inspection", "supplier_procurement_srm_inspection:edit");
        m.put("POST /srm_inspection/import", "supplier_procurement_srm_inspection:add");
        m.put("POST /srm_inspection/save-with-children", "supplier_procurement_srm_inspection:edit");
        m.put("DELETE /srm_inspection/{id}", "supplier_procurement_srm_inspection:remove");
        return m;
    }
}
