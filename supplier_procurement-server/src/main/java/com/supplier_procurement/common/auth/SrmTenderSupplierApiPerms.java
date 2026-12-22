package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmTenderSupplier 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_tender_supplier:*）。
 */
@Component
public class SrmTenderSupplierApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_tender_supplier/page", "supplier_procurement_srm_tender_supplier:list");
        m.put("GET /srm_tender_supplier/tree", "supplier_procurement_srm_tender_supplier:list");
        m.put("GET /srm_tender_supplier/options", "supplier_procurement_srm_tender_supplier:list");
        m.put("GET /srm_tender_supplier/bind-values", "supplier_procurement_srm_tender_supplier:list");
        m.put("GET /srm_tender_supplier/{id}", "supplier_procurement_srm_tender_supplier:list");
        m.put("GET /srm_tender_supplier/{id}/with-children", "supplier_procurement_srm_tender_supplier:list");
        m.put("POST /srm_tender_supplier/export", "supplier_procurement_srm_tender_supplier:list");
        m.put("GET /srm_tender_supplier/import-template", "supplier_procurement_srm_tender_supplier:list");
        m.put("GET /srm_tender_supplier/import/failed", "supplier_procurement_srm_tender_supplier:list");
        m.put("POST /srm_tender_supplier", "supplier_procurement_srm_tender_supplier:add");
        m.put("PUT /srm_tender_supplier", "supplier_procurement_srm_tender_supplier:edit");
        m.put("POST /srm_tender_supplier/import", "supplier_procurement_srm_tender_supplier:add");
        m.put("POST /srm_tender_supplier/save-with-children", "supplier_procurement_srm_tender_supplier:edit");
        m.put("DELETE /srm_tender_supplier/{id}", "supplier_procurement_srm_tender_supplier:remove");
        return m;
    }
}
