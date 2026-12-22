package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmTenderEvaluation 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_tender_evaluation:*）。
 */
@Component
public class SrmTenderEvaluationApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_tender_evaluation/page", "supplier_procurement_srm_tender_evaluation:list");
        m.put("GET /srm_tender_evaluation/tree", "supplier_procurement_srm_tender_evaluation:list");
        m.put("GET /srm_tender_evaluation/options", "supplier_procurement_srm_tender_evaluation:list");
        m.put("GET /srm_tender_evaluation/bind-values", "supplier_procurement_srm_tender_evaluation:list");
        m.put("GET /srm_tender_evaluation/{id}", "supplier_procurement_srm_tender_evaluation:list");
        m.put("GET /srm_tender_evaluation/{id}/with-children", "supplier_procurement_srm_tender_evaluation:list");
        m.put("POST /srm_tender_evaluation/export", "supplier_procurement_srm_tender_evaluation:list");
        m.put("GET /srm_tender_evaluation/import-template", "supplier_procurement_srm_tender_evaluation:list");
        m.put("GET /srm_tender_evaluation/import/failed", "supplier_procurement_srm_tender_evaluation:list");
        m.put("POST /srm_tender_evaluation", "supplier_procurement_srm_tender_evaluation:add");
        m.put("PUT /srm_tender_evaluation", "supplier_procurement_srm_tender_evaluation:edit");
        m.put("POST /srm_tender_evaluation/import", "supplier_procurement_srm_tender_evaluation:add");
        m.put("POST /srm_tender_evaluation/save-with-children", "supplier_procurement_srm_tender_evaluation:edit");
        m.put("DELETE /srm_tender_evaluation/{id}", "supplier_procurement_srm_tender_evaluation:remove");
        return m;
    }
}
