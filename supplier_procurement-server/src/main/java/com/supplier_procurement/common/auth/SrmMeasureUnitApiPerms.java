package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmMeasureUnit 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_measure_unit:*）。
 */
@Component
public class SrmMeasureUnitApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_measure_unit/page", "supplier_procurement_srm_measure_unit:list");
        m.put("GET /srm_measure_unit/tree", "supplier_procurement_srm_measure_unit:list");
        m.put("GET /srm_measure_unit/options", "supplier_procurement_srm_measure_unit:list");
        m.put("GET /srm_measure_unit/bind-values", "supplier_procurement_srm_measure_unit:list");
        m.put("GET /srm_measure_unit/{id}", "supplier_procurement_srm_measure_unit:list");
        m.put("GET /srm_measure_unit/{id}/with-children", "supplier_procurement_srm_measure_unit:list");
        m.put("POST /srm_measure_unit/export", "supplier_procurement_srm_measure_unit:list");
        m.put("GET /srm_measure_unit/import-template", "supplier_procurement_srm_measure_unit:list");
        m.put("GET /srm_measure_unit/import/failed", "supplier_procurement_srm_measure_unit:list");
        m.put("POST /srm_measure_unit", "supplier_procurement_srm_measure_unit:add");
        m.put("PUT /srm_measure_unit", "supplier_procurement_srm_measure_unit:edit");
        m.put("POST /srm_measure_unit/import", "supplier_procurement_srm_measure_unit:add");
        m.put("POST /srm_measure_unit/save-with-children", "supplier_procurement_srm_measure_unit:edit");
        m.put("DELETE /srm_measure_unit/{id}", "supplier_procurement_srm_measure_unit:remove");
        return m;
    }
}
