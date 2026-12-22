package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmOrderPrint 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_order_print:*）。
 */
@Component
public class SrmOrderPrintApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_order_print/page", "supplier_procurement_srm_order_print:list");
        m.put("GET /srm_order_print/tree", "supplier_procurement_srm_order_print:list");
        m.put("GET /srm_order_print/options", "supplier_procurement_srm_order_print:list");
        m.put("GET /srm_order_print/bind-values", "supplier_procurement_srm_order_print:list");
        m.put("GET /srm_order_print/{id}", "supplier_procurement_srm_order_print:list");
        m.put("GET /srm_order_print/{id}/with-children", "supplier_procurement_srm_order_print:list");
        m.put("POST /srm_order_print/export", "supplier_procurement_srm_order_print:list");
        m.put("GET /srm_order_print/import-template", "supplier_procurement_srm_order_print:list");
        m.put("GET /srm_order_print/import/failed", "supplier_procurement_srm_order_print:list");
        m.put("POST /srm_order_print", "supplier_procurement_srm_order_print:add");
        m.put("PUT /srm_order_print", "supplier_procurement_srm_order_print:edit");
        m.put("POST /srm_order_print/import", "supplier_procurement_srm_order_print:add");
        m.put("POST /srm_order_print/save-with-children", "supplier_procurement_srm_order_print:edit");
        m.put("DELETE /srm_order_print/{id}", "supplier_procurement_srm_order_print:remove");
        return m;
    }
}
