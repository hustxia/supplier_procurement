package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmInspectionItem 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_inspection_item:*）。
 */
@Component
public class SrmInspectionItemApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_inspection_item/page", "supplier_procurement_srm_inspection_item:list");
        m.put("GET /srm_inspection_item/tree", "supplier_procurement_srm_inspection_item:list");
        m.put("GET /srm_inspection_item/options", "supplier_procurement_srm_inspection_item:list");
        m.put("GET /srm_inspection_item/bind-values", "supplier_procurement_srm_inspection_item:list");
        m.put("GET /srm_inspection_item/{id}", "supplier_procurement_srm_inspection_item:list");
        m.put("GET /srm_inspection_item/{id}/with-children", "supplier_procurement_srm_inspection_item:list");
        m.put("POST /srm_inspection_item/export", "supplier_procurement_srm_inspection_item:list");
        m.put("GET /srm_inspection_item/import-template", "supplier_procurement_srm_inspection_item:list");
        m.put("GET /srm_inspection_item/import/failed", "supplier_procurement_srm_inspection_item:list");
        m.put("POST /srm_inspection_item", "supplier_procurement_srm_inspection_item:add");
        m.put("PUT /srm_inspection_item", "supplier_procurement_srm_inspection_item:edit");
        m.put("POST /srm_inspection_item/import", "supplier_procurement_srm_inspection_item:add");
        m.put("POST /srm_inspection_item/save-with-children", "supplier_procurement_srm_inspection_item:edit");
        m.put("DELETE /srm_inspection_item/{id}", "supplier_procurement_srm_inspection_item:remove");
        return m;
    }
}
