package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmMaterialCategory 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_material_category:*）。
 */
@Component
public class SrmMaterialCategoryApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_material_category/page", "supplier_procurement_srm_material_category:list");
        m.put("GET /srm_material_category/tree", "supplier_procurement_srm_material_category:list");
        m.put("GET /srm_material_category/options", "supplier_procurement_srm_material_category:list");
        m.put("GET /srm_material_category/bind-values", "supplier_procurement_srm_material_category:list");
        m.put("GET /srm_material_category/{id}", "supplier_procurement_srm_material_category:list");
        m.put("GET /srm_material_category/{id}/with-children", "supplier_procurement_srm_material_category:list");
        m.put("POST /srm_material_category/export", "supplier_procurement_srm_material_category:list");
        m.put("GET /srm_material_category/import-template", "supplier_procurement_srm_material_category:list");
        m.put("GET /srm_material_category/import/failed", "supplier_procurement_srm_material_category:list");
        m.put("POST /srm_material_category", "supplier_procurement_srm_material_category:add");
        m.put("PUT /srm_material_category", "supplier_procurement_srm_material_category:edit");
        m.put("POST /srm_material_category/import", "supplier_procurement_srm_material_category:add");
        m.put("POST /srm_material_category/save-with-children", "supplier_procurement_srm_material_category:edit");
        m.put("DELETE /srm_material_category/{id}", "supplier_procurement_srm_material_category:remove");
        return m;
    }
}
