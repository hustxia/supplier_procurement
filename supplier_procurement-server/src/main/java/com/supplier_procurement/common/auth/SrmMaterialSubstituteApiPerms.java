package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmMaterialSubstitute 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_material_substitute:*）。
 */
@Component
public class SrmMaterialSubstituteApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_material_substitute/page", "supplier_procurement_srm_material_substitute:list");
        m.put("GET /srm_material_substitute/tree", "supplier_procurement_srm_material_substitute:list");
        m.put("GET /srm_material_substitute/options", "supplier_procurement_srm_material_substitute:list");
        m.put("GET /srm_material_substitute/bind-values", "supplier_procurement_srm_material_substitute:list");
        m.put("GET /srm_material_substitute/{id}", "supplier_procurement_srm_material_substitute:list");
        m.put("GET /srm_material_substitute/{id}/with-children", "supplier_procurement_srm_material_substitute:list");
        m.put("POST /srm_material_substitute/export", "supplier_procurement_srm_material_substitute:list");
        m.put("GET /srm_material_substitute/import-template", "supplier_procurement_srm_material_substitute:list");
        m.put("GET /srm_material_substitute/import/failed", "supplier_procurement_srm_material_substitute:list");
        m.put("POST /srm_material_substitute", "supplier_procurement_srm_material_substitute:add");
        m.put("PUT /srm_material_substitute", "supplier_procurement_srm_material_substitute:edit");
        m.put("POST /srm_material_substitute/import", "supplier_procurement_srm_material_substitute:add");
        m.put("POST /srm_material_substitute/save-with-children", "supplier_procurement_srm_material_substitute:edit");
        m.put("DELETE /srm_material_substitute/{id}", "supplier_procurement_srm_material_substitute:remove");
        return m;
    }
}
