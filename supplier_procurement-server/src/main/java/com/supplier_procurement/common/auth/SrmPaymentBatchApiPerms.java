package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmPaymentBatch 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_payment_batch:*）。
 */
@Component
public class SrmPaymentBatchApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_payment_batch/page", "supplier_procurement_srm_payment_batch:list");
        m.put("GET /srm_payment_batch/tree", "supplier_procurement_srm_payment_batch:list");
        m.put("GET /srm_payment_batch/options", "supplier_procurement_srm_payment_batch:list");
        m.put("GET /srm_payment_batch/bind-values", "supplier_procurement_srm_payment_batch:list");
        m.put("GET /srm_payment_batch/{id}", "supplier_procurement_srm_payment_batch:list");
        m.put("GET /srm_payment_batch/{id}/with-children", "supplier_procurement_srm_payment_batch:list");
        m.put("POST /srm_payment_batch/export", "supplier_procurement_srm_payment_batch:list");
        m.put("GET /srm_payment_batch/import-template", "supplier_procurement_srm_payment_batch:list");
        m.put("GET /srm_payment_batch/import/failed", "supplier_procurement_srm_payment_batch:list");
        m.put("POST /srm_payment_batch", "supplier_procurement_srm_payment_batch:add");
        m.put("PUT /srm_payment_batch", "supplier_procurement_srm_payment_batch:edit");
        m.put("POST /srm_payment_batch/import", "supplier_procurement_srm_payment_batch:add");
        m.put("POST /srm_payment_batch/save-with-children", "supplier_procurement_srm_payment_batch:edit");
        m.put("DELETE /srm_payment_batch/{id}", "supplier_procurement_srm_payment_batch:remove");
        return m;
    }
}
