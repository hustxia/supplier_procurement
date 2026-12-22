package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQualityClaimItem 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quality_claim_item:*）。
 */
@Component
public class SrmQualityClaimItemApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quality_claim_item/page", "supplier_procurement_srm_quality_claim_item:list");
        m.put("GET /srm_quality_claim_item/tree", "supplier_procurement_srm_quality_claim_item:list");
        m.put("GET /srm_quality_claim_item/options", "supplier_procurement_srm_quality_claim_item:list");
        m.put("GET /srm_quality_claim_item/bind-values", "supplier_procurement_srm_quality_claim_item:list");
        m.put("GET /srm_quality_claim_item/{id}", "supplier_procurement_srm_quality_claim_item:list");
        m.put("GET /srm_quality_claim_item/{id}/with-children", "supplier_procurement_srm_quality_claim_item:list");
        m.put("POST /srm_quality_claim_item/export", "supplier_procurement_srm_quality_claim_item:list");
        m.put("GET /srm_quality_claim_item/import-template", "supplier_procurement_srm_quality_claim_item:list");
        m.put("GET /srm_quality_claim_item/import/failed", "supplier_procurement_srm_quality_claim_item:list");
        m.put("POST /srm_quality_claim_item", "supplier_procurement_srm_quality_claim_item:add");
        m.put("PUT /srm_quality_claim_item", "supplier_procurement_srm_quality_claim_item:edit");
        m.put("POST /srm_quality_claim_item/import", "supplier_procurement_srm_quality_claim_item:add");
        m.put("POST /srm_quality_claim_item/save-with-children", "supplier_procurement_srm_quality_claim_item:edit");
        m.put("DELETE /srm_quality_claim_item/{id}", "supplier_procurement_srm_quality_claim_item:remove");
        return m;
    }
}
