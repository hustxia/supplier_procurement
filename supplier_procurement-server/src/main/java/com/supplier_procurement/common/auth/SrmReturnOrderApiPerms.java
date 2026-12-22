package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmReturnOrder 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_return_order:*）。
 */
@Component
public class SrmReturnOrderApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_return_order/page", "supplier_procurement_srm_return_order:list");
        m.put("GET /srm_return_order/tree", "supplier_procurement_srm_return_order:list");
        m.put("GET /srm_return_order/options", "supplier_procurement_srm_return_order:list");
        m.put("GET /srm_return_order/bind-values", "supplier_procurement_srm_return_order:list");
        m.put("GET /srm_return_order/{id}", "supplier_procurement_srm_return_order:list");
        m.put("GET /srm_return_order/{id}/with-children", "supplier_procurement_srm_return_order:list");
        m.put("POST /srm_return_order/export", "supplier_procurement_srm_return_order:list");
        m.put("GET /srm_return_order/import-template", "supplier_procurement_srm_return_order:list");
        m.put("GET /srm_return_order/import/failed", "supplier_procurement_srm_return_order:list");
        m.put("POST /srm_return_order", "supplier_procurement_srm_return_order:add");
        m.put("PUT /srm_return_order", "supplier_procurement_srm_return_order:edit");
        m.put("POST /srm_return_order/import", "supplier_procurement_srm_return_order:add");
        m.put("POST /srm_return_order/save-with-children", "supplier_procurement_srm_return_order:edit");
        m.put("DELETE /srm_return_order/{id}", "supplier_procurement_srm_return_order:remove");
        return m;
    }
}
