package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQuotation 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quotation:*）。
 */
@Component
public class SrmQuotationApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quotation/page", "supplier_procurement_srm_quotation:list");
        m.put("GET /srm_quotation/tree", "supplier_procurement_srm_quotation:list");
        m.put("GET /srm_quotation/options", "supplier_procurement_srm_quotation:list");
        m.put("GET /srm_quotation/bind-values", "supplier_procurement_srm_quotation:list");
        m.put("GET /srm_quotation/{id}", "supplier_procurement_srm_quotation:list");
        m.put("GET /srm_quotation/{id}/with-children", "supplier_procurement_srm_quotation:list");
        m.put("POST /srm_quotation/export", "supplier_procurement_srm_quotation:list");
        m.put("GET /srm_quotation/import-template", "supplier_procurement_srm_quotation:list");
        m.put("GET /srm_quotation/import/failed", "supplier_procurement_srm_quotation:list");
        m.put("POST /srm_quotation", "supplier_procurement_srm_quotation:add");
        m.put("PUT /srm_quotation", "supplier_procurement_srm_quotation:edit");
        m.put("POST /srm_quotation/import", "supplier_procurement_srm_quotation:add");
        m.put("POST /srm_quotation/save-with-children", "supplier_procurement_srm_quotation:edit");
        m.put("DELETE /srm_quotation/{id}", "supplier_procurement_srm_quotation:remove");
        return m;
    }
}
