package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmTenderBid 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_tender_bid:*）。
 */
@Component
public class SrmTenderBidApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_tender_bid/page", "supplier_procurement_srm_tender_bid:list");
        m.put("GET /srm_tender_bid/tree", "supplier_procurement_srm_tender_bid:list");
        m.put("GET /srm_tender_bid/options", "supplier_procurement_srm_tender_bid:list");
        m.put("GET /srm_tender_bid/bind-values", "supplier_procurement_srm_tender_bid:list");
        m.put("GET /srm_tender_bid/{id}", "supplier_procurement_srm_tender_bid:list");
        m.put("GET /srm_tender_bid/{id}/with-children", "supplier_procurement_srm_tender_bid:list");
        m.put("POST /srm_tender_bid/export", "supplier_procurement_srm_tender_bid:list");
        m.put("GET /srm_tender_bid/import-template", "supplier_procurement_srm_tender_bid:list");
        m.put("GET /srm_tender_bid/import/failed", "supplier_procurement_srm_tender_bid:list");
        m.put("POST /srm_tender_bid", "supplier_procurement_srm_tender_bid:add");
        m.put("PUT /srm_tender_bid", "supplier_procurement_srm_tender_bid:edit");
        m.put("POST /srm_tender_bid/import", "supplier_procurement_srm_tender_bid:add");
        m.put("POST /srm_tender_bid/save-with-children", "supplier_procurement_srm_tender_bid:edit");
        m.put("DELETE /srm_tender_bid/{id}", "supplier_procurement_srm_tender_bid:remove");
        return m;
    }
}
