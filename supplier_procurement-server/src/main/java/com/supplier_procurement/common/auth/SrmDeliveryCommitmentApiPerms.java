package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmDeliveryCommitment 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_delivery_commitment:*）。
 */
@Component
public class SrmDeliveryCommitmentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_delivery_commitment/page", "supplier_procurement_srm_delivery_commitment:list");
        m.put("GET /srm_delivery_commitment/tree", "supplier_procurement_srm_delivery_commitment:list");
        m.put("GET /srm_delivery_commitment/options", "supplier_procurement_srm_delivery_commitment:list");
        m.put("GET /srm_delivery_commitment/bind-values", "supplier_procurement_srm_delivery_commitment:list");
        m.put("GET /srm_delivery_commitment/{id}", "supplier_procurement_srm_delivery_commitment:list");
        m.put("GET /srm_delivery_commitment/{id}/with-children", "supplier_procurement_srm_delivery_commitment:list");
        m.put("POST /srm_delivery_commitment/export", "supplier_procurement_srm_delivery_commitment:list");
        m.put("GET /srm_delivery_commitment/import-template", "supplier_procurement_srm_delivery_commitment:list");
        m.put("GET /srm_delivery_commitment/import/failed", "supplier_procurement_srm_delivery_commitment:list");
        m.put("POST /srm_delivery_commitment", "supplier_procurement_srm_delivery_commitment:add");
        m.put("PUT /srm_delivery_commitment", "supplier_procurement_srm_delivery_commitment:edit");
        m.put("POST /srm_delivery_commitment/import", "supplier_procurement_srm_delivery_commitment:add");
        m.put("POST /srm_delivery_commitment/save-with-children", "supplier_procurement_srm_delivery_commitment:edit");
        m.put("DELETE /srm_delivery_commitment/{id}", "supplier_procurement_srm_delivery_commitment:remove");
        return m;
    }
}
