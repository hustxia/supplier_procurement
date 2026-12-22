package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmEvalImprovement 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_eval_improvement:*）。
 */
@Component
public class SrmEvalImprovementApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_eval_improvement/page", "supplier_procurement_srm_eval_improvement:list");
        m.put("GET /srm_eval_improvement/tree", "supplier_procurement_srm_eval_improvement:list");
        m.put("GET /srm_eval_improvement/options", "supplier_procurement_srm_eval_improvement:list");
        m.put("GET /srm_eval_improvement/bind-values", "supplier_procurement_srm_eval_improvement:list");
        m.put("GET /srm_eval_improvement/{id}", "supplier_procurement_srm_eval_improvement:list");
        m.put("GET /srm_eval_improvement/{id}/with-children", "supplier_procurement_srm_eval_improvement:list");
        m.put("POST /srm_eval_improvement/export", "supplier_procurement_srm_eval_improvement:list");
        m.put("GET /srm_eval_improvement/import-template", "supplier_procurement_srm_eval_improvement:list");
        m.put("GET /srm_eval_improvement/import/failed", "supplier_procurement_srm_eval_improvement:list");
        m.put("POST /srm_eval_improvement", "supplier_procurement_srm_eval_improvement:add");
        m.put("PUT /srm_eval_improvement", "supplier_procurement_srm_eval_improvement:edit");
        m.put("POST /srm_eval_improvement/import", "supplier_procurement_srm_eval_improvement:add");
        m.put("POST /srm_eval_improvement/save-with-children", "supplier_procurement_srm_eval_improvement:edit");
        m.put("DELETE /srm_eval_improvement/{id}", "supplier_procurement_srm_eval_improvement:remove");
        return m;
    }
}
