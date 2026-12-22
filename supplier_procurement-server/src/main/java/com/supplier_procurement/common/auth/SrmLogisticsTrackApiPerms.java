package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmLogisticsTrack 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_logistics_track:*）。
 */
@Component
public class SrmLogisticsTrackApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_logistics_track/page", "supplier_procurement_srm_logistics_track:list");
        m.put("GET /srm_logistics_track/tree", "supplier_procurement_srm_logistics_track:list");
        m.put("GET /srm_logistics_track/options", "supplier_procurement_srm_logistics_track:list");
        m.put("GET /srm_logistics_track/bind-values", "supplier_procurement_srm_logistics_track:list");
        m.put("GET /srm_logistics_track/{id}", "supplier_procurement_srm_logistics_track:list");
        m.put("GET /srm_logistics_track/{id}/with-children", "supplier_procurement_srm_logistics_track:list");
        m.put("POST /srm_logistics_track/export", "supplier_procurement_srm_logistics_track:list");
        m.put("GET /srm_logistics_track/import-template", "supplier_procurement_srm_logistics_track:list");
        m.put("GET /srm_logistics_track/import/failed", "supplier_procurement_srm_logistics_track:list");
        m.put("POST /srm_logistics_track", "supplier_procurement_srm_logistics_track:add");
        m.put("PUT /srm_logistics_track", "supplier_procurement_srm_logistics_track:edit");
        m.put("POST /srm_logistics_track/import", "supplier_procurement_srm_logistics_track:add");
        m.put("POST /srm_logistics_track/save-with-children", "supplier_procurement_srm_logistics_track:edit");
        m.put("DELETE /srm_logistics_track/{id}", "supplier_procurement_srm_logistics_track:remove");
        return m;
    }
}
