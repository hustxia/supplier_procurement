package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmOrderAcceptConfirm 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_order_accept_confirm:*）。
 */
@Component
public class SrmOrderAcceptConfirmApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_order_accept_confirm/page", "supplier_procurement_srm_order_accept_confirm:list");
        m.put("GET /srm_order_accept_confirm/tree", "supplier_procurement_srm_order_accept_confirm:list");
        m.put("GET /srm_order_accept_confirm/options", "supplier_procurement_srm_order_accept_confirm:list");
        m.put("GET /srm_order_accept_confirm/bind-values", "supplier_procurement_srm_order_accept_confirm:list");
        m.put("GET /srm_order_accept_confirm/{id}", "supplier_procurement_srm_order_accept_confirm:list");
        m.put("GET /srm_order_accept_confirm/{id}/with-children", "supplier_procurement_srm_order_accept_confirm:list");
        m.put("POST /srm_order_accept_confirm/export", "supplier_procurement_srm_order_accept_confirm:list");
        m.put("GET /srm_order_accept_confirm/import-template", "supplier_procurement_srm_order_accept_confirm:list");
        m.put("GET /srm_order_accept_confirm/import/failed", "supplier_procurement_srm_order_accept_confirm:list");
        m.put("POST /srm_order_accept_confirm", "supplier_procurement_srm_order_accept_confirm:add");
        m.put("PUT /srm_order_accept_confirm", "supplier_procurement_srm_order_accept_confirm:edit");
        m.put("POST /srm_order_accept_confirm/import", "supplier_procurement_srm_order_accept_confirm:add");
        m.put("POST /srm_order_accept_confirm/save-with-children", "supplier_procurement_srm_order_accept_confirm:edit");
        m.put("DELETE /srm_order_accept_confirm/{id}", "supplier_procurement_srm_order_accept_confirm:remove");
        return m;
    }
}
