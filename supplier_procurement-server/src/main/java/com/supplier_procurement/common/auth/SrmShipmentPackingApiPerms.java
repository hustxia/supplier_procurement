package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmShipmentPacking 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_shipment_packing:*）。
 */
@Component
public class SrmShipmentPackingApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_shipment_packing/page", "supplier_procurement_srm_shipment_packing:list");
        m.put("GET /srm_shipment_packing/tree", "supplier_procurement_srm_shipment_packing:list");
        m.put("GET /srm_shipment_packing/options", "supplier_procurement_srm_shipment_packing:list");
        m.put("GET /srm_shipment_packing/bind-values", "supplier_procurement_srm_shipment_packing:list");
        m.put("GET /srm_shipment_packing/{id}", "supplier_procurement_srm_shipment_packing:list");
        m.put("GET /srm_shipment_packing/{id}/with-children", "supplier_procurement_srm_shipment_packing:list");
        m.put("POST /srm_shipment_packing/export", "supplier_procurement_srm_shipment_packing:list");
        m.put("GET /srm_shipment_packing/import-template", "supplier_procurement_srm_shipment_packing:list");
        m.put("GET /srm_shipment_packing/import/failed", "supplier_procurement_srm_shipment_packing:list");
        m.put("POST /srm_shipment_packing", "supplier_procurement_srm_shipment_packing:add");
        m.put("PUT /srm_shipment_packing", "supplier_procurement_srm_shipment_packing:edit");
        m.put("POST /srm_shipment_packing/import", "supplier_procurement_srm_shipment_packing:add");
        m.put("POST /srm_shipment_packing/save-with-children", "supplier_procurement_srm_shipment_packing:edit");
        m.put("DELETE /srm_shipment_packing/{id}", "supplier_procurement_srm_shipment_packing:remove");
        return m;
    }
}
