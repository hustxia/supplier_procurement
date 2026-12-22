package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmReceiptShelf 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_receipt_shelf:*）。
 */
@Component
public class SrmReceiptShelfApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_receipt_shelf/page", "supplier_procurement_srm_receipt_shelf:list");
        m.put("GET /srm_receipt_shelf/tree", "supplier_procurement_srm_receipt_shelf:list");
        m.put("GET /srm_receipt_shelf/options", "supplier_procurement_srm_receipt_shelf:list");
        m.put("GET /srm_receipt_shelf/bind-values", "supplier_procurement_srm_receipt_shelf:list");
        m.put("GET /srm_receipt_shelf/{id}", "supplier_procurement_srm_receipt_shelf:list");
        m.put("GET /srm_receipt_shelf/{id}/with-children", "supplier_procurement_srm_receipt_shelf:list");
        m.put("POST /srm_receipt_shelf/export", "supplier_procurement_srm_receipt_shelf:list");
        m.put("GET /srm_receipt_shelf/import-template", "supplier_procurement_srm_receipt_shelf:list");
        m.put("GET /srm_receipt_shelf/import/failed", "supplier_procurement_srm_receipt_shelf:list");
        m.put("POST /srm_receipt_shelf", "supplier_procurement_srm_receipt_shelf:add");
        m.put("PUT /srm_receipt_shelf", "supplier_procurement_srm_receipt_shelf:edit");
        m.put("POST /srm_receipt_shelf/import", "supplier_procurement_srm_receipt_shelf:add");
        m.put("POST /srm_receipt_shelf/save-with-children", "supplier_procurement_srm_receipt_shelf:edit");
        m.put("DELETE /srm_receipt_shelf/{id}", "supplier_procurement_srm_receipt_shelf:remove");
        return m;
    }
}
