package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmOrderAllocation 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_order_allocation:*）。
 */
@Component
public class SrmOrderAllocationApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_order_allocation/page", "supplier_procurement_srm_order_allocation:list");
        m.put("GET /srm_order_allocation/tree", "supplier_procurement_srm_order_allocation:list");
        m.put("GET /srm_order_allocation/options", "supplier_procurement_srm_order_allocation:list");
        m.put("GET /srm_order_allocation/bind-values", "supplier_procurement_srm_order_allocation:list");
        m.put("GET /srm_order_allocation/{id}", "supplier_procurement_srm_order_allocation:list");
        m.put("GET /srm_order_allocation/{id}/with-children", "supplier_procurement_srm_order_allocation:list");
        m.put("POST /srm_order_allocation/export", "supplier_procurement_srm_order_allocation:list");
        m.put("GET /srm_order_allocation/import-template", "supplier_procurement_srm_order_allocation:list");
        m.put("GET /srm_order_allocation/import/failed", "supplier_procurement_srm_order_allocation:list");
        m.put("POST /srm_order_allocation", "supplier_procurement_srm_order_allocation:add");
        m.put("PUT /srm_order_allocation", "supplier_procurement_srm_order_allocation:edit");
        m.put("POST /srm_order_allocation/import", "supplier_procurement_srm_order_allocation:add");
        m.put("POST /srm_order_allocation/save-with-children", "supplier_procurement_srm_order_allocation:edit");
        m.put("DELETE /srm_order_allocation/{id}", "supplier_procurement_srm_order_allocation:remove");
        return m;
    }
}
