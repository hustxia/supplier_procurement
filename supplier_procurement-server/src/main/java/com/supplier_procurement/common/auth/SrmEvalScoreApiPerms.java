package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmEvalScore 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_eval_score:*）。
 */
@Component
public class SrmEvalScoreApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_eval_score/page", "supplier_procurement_srm_eval_score:list");
        m.put("GET /srm_eval_score/tree", "supplier_procurement_srm_eval_score:list");
        m.put("GET /srm_eval_score/options", "supplier_procurement_srm_eval_score:list");
        m.put("GET /srm_eval_score/bind-values", "supplier_procurement_srm_eval_score:list");
        m.put("GET /srm_eval_score/{id}", "supplier_procurement_srm_eval_score:list");
        m.put("GET /srm_eval_score/{id}/with-children", "supplier_procurement_srm_eval_score:list");
        m.put("POST /srm_eval_score/export", "supplier_procurement_srm_eval_score:list");
        m.put("GET /srm_eval_score/import-template", "supplier_procurement_srm_eval_score:list");
        m.put("GET /srm_eval_score/import/failed", "supplier_procurement_srm_eval_score:list");
        m.put("POST /srm_eval_score", "supplier_procurement_srm_eval_score:add");
        m.put("PUT /srm_eval_score", "supplier_procurement_srm_eval_score:edit");
        m.put("POST /srm_eval_score/import", "supplier_procurement_srm_eval_score:add");
        m.put("POST /srm_eval_score/save-with-children", "supplier_procurement_srm_eval_score:edit");
        m.put("DELETE /srm_eval_score/{id}", "supplier_procurement_srm_eval_score:remove");
        return m;
    }
}
