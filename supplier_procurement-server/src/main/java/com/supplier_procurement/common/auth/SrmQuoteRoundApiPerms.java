package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQuoteRound 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quote_round:*）。
 */
@Component
public class SrmQuoteRoundApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quote_round/page", "supplier_procurement_srm_quote_round:list");
        m.put("GET /srm_quote_round/tree", "supplier_procurement_srm_quote_round:list");
        m.put("GET /srm_quote_round/options", "supplier_procurement_srm_quote_round:list");
        m.put("GET /srm_quote_round/bind-values", "supplier_procurement_srm_quote_round:list");
        m.put("GET /srm_quote_round/{id}", "supplier_procurement_srm_quote_round:list");
        m.put("GET /srm_quote_round/{id}/with-children", "supplier_procurement_srm_quote_round:list");
        m.put("POST /srm_quote_round/export", "supplier_procurement_srm_quote_round:list");
        m.put("GET /srm_quote_round/import-template", "supplier_procurement_srm_quote_round:list");
        m.put("GET /srm_quote_round/import/failed", "supplier_procurement_srm_quote_round:list");
        m.put("POST /srm_quote_round", "supplier_procurement_srm_quote_round:add");
        m.put("PUT /srm_quote_round", "supplier_procurement_srm_quote_round:edit");
        m.put("POST /srm_quote_round/import", "supplier_procurement_srm_quote_round:add");
        m.put("POST /srm_quote_round/save-with-children", "supplier_procurement_srm_quote_round:edit");
        m.put("DELETE /srm_quote_round/{id}", "supplier_procurement_srm_quote_round:remove");
        return m;
    }
}
