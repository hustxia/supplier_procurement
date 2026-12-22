package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierScoreRule 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_score_rule:*）。
 */
@Component
public class SrmSupplierScoreRuleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_score_rule/page", "supplier_procurement_srm_supplier_score_rule:list");
        m.put("GET /srm_supplier_score_rule/tree", "supplier_procurement_srm_supplier_score_rule:list");
        m.put("GET /srm_supplier_score_rule/options", "supplier_procurement_srm_supplier_score_rule:list");
        m.put("GET /srm_supplier_score_rule/bind-values", "supplier_procurement_srm_supplier_score_rule:list");
        m.put("GET /srm_supplier_score_rule/{id}", "supplier_procurement_srm_supplier_score_rule:list");
        m.put("GET /srm_supplier_score_rule/{id}/with-children", "supplier_procurement_srm_supplier_score_rule:list");
        m.put("POST /srm_supplier_score_rule/export", "supplier_procurement_srm_supplier_score_rule:list");
        m.put("GET /srm_supplier_score_rule/import-template", "supplier_procurement_srm_supplier_score_rule:list");
        m.put("GET /srm_supplier_score_rule/import/failed", "supplier_procurement_srm_supplier_score_rule:list");
        m.put("POST /srm_supplier_score_rule", "supplier_procurement_srm_supplier_score_rule:add");
        m.put("PUT /srm_supplier_score_rule", "supplier_procurement_srm_supplier_score_rule:edit");
        m.put("POST /srm_supplier_score_rule/import", "supplier_procurement_srm_supplier_score_rule:add");
        m.put("POST /srm_supplier_score_rule/save-with-children", "supplier_procurement_srm_supplier_score_rule:edit");
        m.put("DELETE /srm_supplier_score_rule/{id}", "supplier_procurement_srm_supplier_score_rule:remove");
        return m;
    }
}
