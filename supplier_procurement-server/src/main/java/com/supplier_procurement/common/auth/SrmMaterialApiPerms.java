package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmMaterial 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_material:*）。
 */
@Component
public class SrmMaterialApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_material/page", "supplier_procurement_srm_material:list");
        m.put("GET /srm_material/tree", "supplier_procurement_srm_material:list");
        m.put("GET /srm_material/options", "supplier_procurement_srm_material:list");
        m.put("GET /srm_material/bind-values", "supplier_procurement_srm_material:list");
        m.put("GET /srm_material/{id}", "supplier_procurement_srm_material:list");
        m.put("GET /srm_material/{id}/with-children", "supplier_procurement_srm_material:list");
        m.put("POST /srm_material/export", "supplier_procurement_srm_material:list");
        m.put("GET /srm_material/import-template", "supplier_procurement_srm_material:list");
        m.put("GET /srm_material/import/failed", "supplier_procurement_srm_material:list");
        m.put("POST /srm_material", "supplier_procurement_srm_material:add");
        m.put("PUT /srm_material", "supplier_procurement_srm_material:edit");
        m.put("POST /srm_material/import", "supplier_procurement_srm_material:add");
        m.put("POST /srm_material/save-with-children", "supplier_procurement_srm_material:edit");
        m.put("DELETE /srm_material/{id}", "supplier_procurement_srm_material:remove");
        return m;
    }
}
