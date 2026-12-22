package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmTenderDocument 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_tender_document:*）。
 */
@Component
public class SrmTenderDocumentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_tender_document/page", "supplier_procurement_srm_tender_document:list");
        m.put("GET /srm_tender_document/tree", "supplier_procurement_srm_tender_document:list");
        m.put("GET /srm_tender_document/options", "supplier_procurement_srm_tender_document:list");
        m.put("GET /srm_tender_document/bind-values", "supplier_procurement_srm_tender_document:list");
        m.put("GET /srm_tender_document/{id}", "supplier_procurement_srm_tender_document:list");
        m.put("GET /srm_tender_document/{id}/with-children", "supplier_procurement_srm_tender_document:list");
        m.put("POST /srm_tender_document/export", "supplier_procurement_srm_tender_document:list");
        m.put("GET /srm_tender_document/import-template", "supplier_procurement_srm_tender_document:list");
        m.put("GET /srm_tender_document/import/failed", "supplier_procurement_srm_tender_document:list");
        m.put("POST /srm_tender_document", "supplier_procurement_srm_tender_document:add");
        m.put("PUT /srm_tender_document", "supplier_procurement_srm_tender_document:edit");
        m.put("POST /srm_tender_document/import", "supplier_procurement_srm_tender_document:add");
        m.put("POST /srm_tender_document/save-with-children", "supplier_procurement_srm_tender_document:edit");
        m.put("DELETE /srm_tender_document/{id}", "supplier_procurement_srm_tender_document:remove");
        return m;
    }
}
