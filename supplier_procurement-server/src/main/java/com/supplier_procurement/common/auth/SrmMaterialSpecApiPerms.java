package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmMaterialSpec 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_material_spec:*）。
 */
@Component
public class SrmMaterialSpecApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_material_spec/page", "supplier_procurement_srm_material_spec:list");
        m.put("GET /srm_material_spec/tree", "supplier_procurement_srm_material_spec:list");
        m.put("GET /srm_material_spec/options", "supplier_procurement_srm_material_spec:list");
        m.put("GET /srm_material_spec/bind-values", "supplier_procurement_srm_material_spec:list");
        m.put("GET /srm_material_spec/{id}", "supplier_procurement_srm_material_spec:list");
        m.put("GET /srm_material_spec/{id}/with-children", "supplier_procurement_srm_material_spec:list");
        m.put("POST /srm_material_spec/export", "supplier_procurement_srm_material_spec:list");
        m.put("GET /srm_material_spec/import-template", "supplier_procurement_srm_material_spec:list");
        m.put("GET /srm_material_spec/import/failed", "supplier_procurement_srm_material_spec:list");
        m.put("POST /srm_material_spec", "supplier_procurement_srm_material_spec:add");
        m.put("PUT /srm_material_spec", "supplier_procurement_srm_material_spec:edit");
        m.put("POST /srm_material_spec/import", "supplier_procurement_srm_material_spec:add");
        m.put("POST /srm_material_spec/save-with-children", "supplier_procurement_srm_material_spec:edit");
        m.put("DELETE /srm_material_spec/{id}", "supplier_procurement_srm_material_spec:remove");
        return m;
    }
}
