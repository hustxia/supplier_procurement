package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPaymentApproval 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_payment_approval:*）。
 */
@Component
public class SrmPaymentApprovalApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_payment_approval/page", "supplier_procurement_srm_payment_approval:list");
        m.put("GET /srm_payment_approval/tree", "supplier_procurement_srm_payment_approval:list");
        m.put("GET /srm_payment_approval/options", "supplier_procurement_srm_payment_approval:list");
        m.put("GET /srm_payment_approval/bind-values", "supplier_procurement_srm_payment_approval:list");
        m.put("GET /srm_payment_approval/{id}", "supplier_procurement_srm_payment_approval:list");
        m.put("GET /srm_payment_approval/{id}/with-children", "supplier_procurement_srm_payment_approval:list");
        m.put("POST /srm_payment_approval/export", "supplier_procurement_srm_payment_approval:list");
        m.put("GET /srm_payment_approval/import-template", "supplier_procurement_srm_payment_approval:list");
        m.put("GET /srm_payment_approval/import/failed", "supplier_procurement_srm_payment_approval:list");
        m.put("POST /srm_payment_approval", "supplier_procurement_srm_payment_approval:add");
        m.put("PUT /srm_payment_approval", "supplier_procurement_srm_payment_approval:edit");
        m.put("POST /srm_payment_approval/import", "supplier_procurement_srm_payment_approval:add");
        m.put("POST /srm_payment_approval/save-with-children", "supplier_procurement_srm_payment_approval:edit");
        m.put("DELETE /srm_payment_approval/{id}", "supplier_procurement_srm_payment_approval:remove");
        return m;
    }
}
