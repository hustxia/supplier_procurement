package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmInspectionEquipment 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_inspection_equipment:*）。
 */
@Component
public class SrmInspectionEquipmentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_inspection_equipment/page", "supplier_procurement_srm_inspection_equipment:list");
        m.put("GET /srm_inspection_equipment/tree", "supplier_procurement_srm_inspection_equipment:list");
        m.put("GET /srm_inspection_equipment/options", "supplier_procurement_srm_inspection_equipment:list");
        m.put("GET /srm_inspection_equipment/bind-values", "supplier_procurement_srm_inspection_equipment:list");
        m.put("GET /srm_inspection_equipment/{id}", "supplier_procurement_srm_inspection_equipment:list");
        m.put("GET /srm_inspection_equipment/{id}/with-children", "supplier_procurement_srm_inspection_equipment:list");
        m.put("POST /srm_inspection_equipment/export", "supplier_procurement_srm_inspection_equipment:list");
        m.put("GET /srm_inspection_equipment/import-template", "supplier_procurement_srm_inspection_equipment:list");
        m.put("GET /srm_inspection_equipment/import/failed", "supplier_procurement_srm_inspection_equipment:list");
        m.put("POST /srm_inspection_equipment", "supplier_procurement_srm_inspection_equipment:add");
        m.put("PUT /srm_inspection_equipment", "supplier_procurement_srm_inspection_equipment:edit");
        m.put("POST /srm_inspection_equipment/import", "supplier_procurement_srm_inspection_equipment:add");
        m.put("POST /srm_inspection_equipment/save-with-children", "supplier_procurement_srm_inspection_equipment:edit");
        m.put("DELETE /srm_inspection_equipment/{id}", "supplier_procurement_srm_inspection_equipment:remove");
        return m;
    }
}
