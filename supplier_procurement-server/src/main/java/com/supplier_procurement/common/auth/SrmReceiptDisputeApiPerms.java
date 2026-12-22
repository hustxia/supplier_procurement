package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmReceiptDispute 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_receipt_dispute:*）。
 */
@Component
public class SrmReceiptDisputeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_receipt_dispute/page", "supplier_procurement_srm_receipt_dispute:list");
        m.put("GET /srm_receipt_dispute/tree", "supplier_procurement_srm_receipt_dispute:list");
        m.put("GET /srm_receipt_dispute/options", "supplier_procurement_srm_receipt_dispute:list");
        m.put("GET /srm_receipt_dispute/bind-values", "supplier_procurement_srm_receipt_dispute:list");
        m.put("GET /srm_receipt_dispute/{id}", "supplier_procurement_srm_receipt_dispute:list");
        m.put("GET /srm_receipt_dispute/{id}/with-children", "supplier_procurement_srm_receipt_dispute:list");
        m.put("POST /srm_receipt_dispute/export", "supplier_procurement_srm_receipt_dispute:list");
        m.put("GET /srm_receipt_dispute/import-template", "supplier_procurement_srm_receipt_dispute:list");
        m.put("GET /srm_receipt_dispute/import/failed", "supplier_procurement_srm_receipt_dispute:list");
        m.put("POST /srm_receipt_dispute", "supplier_procurement_srm_receipt_dispute:add");
        m.put("PUT /srm_receipt_dispute", "supplier_procurement_srm_receipt_dispute:edit");
        m.put("POST /srm_receipt_dispute/import", "supplier_procurement_srm_receipt_dispute:add");
        m.put("POST /srm_receipt_dispute/save-with-children", "supplier_procurement_srm_receipt_dispute:edit");
        m.put("DELETE /srm_receipt_dispute/{id}", "supplier_procurement_srm_receipt_dispute:remove");
        return m;
    }
}
