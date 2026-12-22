package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmMaterialPriceHistory 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_material_price_history:*）。
 */
@Component
public class SrmMaterialPriceHistoryApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_material_price_history/page", "supplier_procurement_srm_material_price_history:list");
        m.put("GET /srm_material_price_history/tree", "supplier_procurement_srm_material_price_history:list");
        m.put("GET /srm_material_price_history/options", "supplier_procurement_srm_material_price_history:list");
        m.put("GET /srm_material_price_history/bind-values", "supplier_procurement_srm_material_price_history:list");
        m.put("GET /srm_material_price_history/{id}", "supplier_procurement_srm_material_price_history:list");
        m.put("GET /srm_material_price_history/{id}/with-children", "supplier_procurement_srm_material_price_history:list");
        m.put("POST /srm_material_price_history/export", "supplier_procurement_srm_material_price_history:list");
        m.put("GET /srm_material_price_history/import-template", "supplier_procurement_srm_material_price_history:list");
        m.put("GET /srm_material_price_history/import/failed", "supplier_procurement_srm_material_price_history:list");
        m.put("POST /srm_material_price_history", "supplier_procurement_srm_material_price_history:add");
        m.put("PUT /srm_material_price_history", "supplier_procurement_srm_material_price_history:edit");
        m.put("POST /srm_material_price_history/import", "supplier_procurement_srm_material_price_history:add");
        m.put("POST /srm_material_price_history/save-with-children", "supplier_procurement_srm_material_price_history:edit");
        m.put("DELETE /srm_material_price_history/{id}", "supplier_procurement_srm_material_price_history:remove");
        return m;
    }
}
