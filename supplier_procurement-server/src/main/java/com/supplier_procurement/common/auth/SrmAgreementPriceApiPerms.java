package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmAgreementPrice 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_agreement_price:*）。
 */
@Component
public class SrmAgreementPriceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_agreement_price/page", "supplier_procurement_srm_agreement_price:list");
        m.put("GET /srm_agreement_price/tree", "supplier_procurement_srm_agreement_price:list");
        m.put("GET /srm_agreement_price/options", "supplier_procurement_srm_agreement_price:list");
        m.put("GET /srm_agreement_price/bind-values", "supplier_procurement_srm_agreement_price:list");
        m.put("GET /srm_agreement_price/{id}", "supplier_procurement_srm_agreement_price:list");
        m.put("GET /srm_agreement_price/{id}/with-children", "supplier_procurement_srm_agreement_price:list");
        m.put("POST /srm_agreement_price/export", "supplier_procurement_srm_agreement_price:list");
        m.put("GET /srm_agreement_price/import-template", "supplier_procurement_srm_agreement_price:list");
        m.put("GET /srm_agreement_price/import/failed", "supplier_procurement_srm_agreement_price:list");
        m.put("POST /srm_agreement_price", "supplier_procurement_srm_agreement_price:add");
        m.put("PUT /srm_agreement_price", "supplier_procurement_srm_agreement_price:edit");
        m.put("POST /srm_agreement_price/import", "supplier_procurement_srm_agreement_price:add");
        m.put("POST /srm_agreement_price/save-with-children", "supplier_procurement_srm_agreement_price:edit");
        m.put("DELETE /srm_agreement_price/{id}", "supplier_procurement_srm_agreement_price:remove");
        return m;
    }
}
