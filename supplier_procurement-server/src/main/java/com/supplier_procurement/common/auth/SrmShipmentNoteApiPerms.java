package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmShipmentNote 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_shipment_note:*）。
 */
@Component
public class SrmShipmentNoteApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_shipment_note/page", "supplier_procurement_srm_shipment_note:list");
        m.put("GET /srm_shipment_note/tree", "supplier_procurement_srm_shipment_note:list");
        m.put("GET /srm_shipment_note/options", "supplier_procurement_srm_shipment_note:list");
        m.put("GET /srm_shipment_note/bind-values", "supplier_procurement_srm_shipment_note:list");
        m.put("GET /srm_shipment_note/{id}", "supplier_procurement_srm_shipment_note:list");
        m.put("GET /srm_shipment_note/{id}/with-children", "supplier_procurement_srm_shipment_note:list");
        m.put("POST /srm_shipment_note/export", "supplier_procurement_srm_shipment_note:list");
        m.put("GET /srm_shipment_note/import-template", "supplier_procurement_srm_shipment_note:list");
        m.put("GET /srm_shipment_note/import/failed", "supplier_procurement_srm_shipment_note:list");
        m.put("POST /srm_shipment_note", "supplier_procurement_srm_shipment_note:add");
        m.put("PUT /srm_shipment_note", "supplier_procurement_srm_shipment_note:edit");
        m.put("POST /srm_shipment_note/import", "supplier_procurement_srm_shipment_note:add");
        m.put("POST /srm_shipment_note/save-with-children", "supplier_procurement_srm_shipment_note:edit");
        m.put("DELETE /srm_shipment_note/{id}", "supplier_procurement_srm_shipment_note:remove");
        return m;
    }
}
