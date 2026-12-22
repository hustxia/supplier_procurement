package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmMaterialRequirement 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_material_requirement:*）。
 */
@Component
public class SrmMaterialRequirementApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_material_requirement/page", "supplier_procurement_srm_material_requirement:list");
        m.put("GET /srm_material_requirement/tree", "supplier_procurement_srm_material_requirement:list");
        m.put("GET /srm_material_requirement/options", "supplier_procurement_srm_material_requirement:list");
        m.put("GET /srm_material_requirement/bind-values", "supplier_procurement_srm_material_requirement:list");
        m.put("GET /srm_material_requirement/{id}", "supplier_procurement_srm_material_requirement:list");
        m.put("GET /srm_material_requirement/{id}/with-children", "supplier_procurement_srm_material_requirement:list");
        m.put("POST /srm_material_requirement/export", "supplier_procurement_srm_material_requirement:list");
        m.put("GET /srm_material_requirement/import-template", "supplier_procurement_srm_material_requirement:list");
        m.put("GET /srm_material_requirement/import/failed", "supplier_procurement_srm_material_requirement:list");
        m.put("POST /srm_material_requirement", "supplier_procurement_srm_material_requirement:add");
        m.put("PUT /srm_material_requirement", "supplier_procurement_srm_material_requirement:edit");
        m.put("POST /srm_material_requirement/import", "supplier_procurement_srm_material_requirement:add");
        m.put("POST /srm_material_requirement/save-with-children", "supplier_procurement_srm_material_requirement:edit");
        m.put("DELETE /srm_material_requirement/{id}", "supplier_procurement_srm_material_requirement:remove");
        return m;
    }
}
