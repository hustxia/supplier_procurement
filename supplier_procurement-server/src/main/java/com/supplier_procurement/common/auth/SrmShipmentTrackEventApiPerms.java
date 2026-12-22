package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmShipmentTrackEvent 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_shipment_track_event:*）。
 */
@Component
public class SrmShipmentTrackEventApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_shipment_track_event/page", "supplier_procurement_srm_shipment_track_event:list");
        m.put("GET /srm_shipment_track_event/tree", "supplier_procurement_srm_shipment_track_event:list");
        m.put("GET /srm_shipment_track_event/options", "supplier_procurement_srm_shipment_track_event:list");
        m.put("GET /srm_shipment_track_event/bind-values", "supplier_procurement_srm_shipment_track_event:list");
        m.put("GET /srm_shipment_track_event/{id}", "supplier_procurement_srm_shipment_track_event:list");
        m.put("GET /srm_shipment_track_event/{id}/with-children", "supplier_procurement_srm_shipment_track_event:list");
        m.put("POST /srm_shipment_track_event/export", "supplier_procurement_srm_shipment_track_event:list");
        m.put("GET /srm_shipment_track_event/import-template", "supplier_procurement_srm_shipment_track_event:list");
        m.put("GET /srm_shipment_track_event/import/failed", "supplier_procurement_srm_shipment_track_event:list");
        m.put("POST /srm_shipment_track_event", "supplier_procurement_srm_shipment_track_event:add");
        m.put("PUT /srm_shipment_track_event", "supplier_procurement_srm_shipment_track_event:edit");
        m.put("POST /srm_shipment_track_event/import", "supplier_procurement_srm_shipment_track_event:add");
        m.put("POST /srm_shipment_track_event/save-with-children", "supplier_procurement_srm_shipment_track_event:edit");
        m.put("DELETE /srm_shipment_track_event/{id}", "supplier_procurement_srm_shipment_track_event:remove");
        return m;
    }
}
