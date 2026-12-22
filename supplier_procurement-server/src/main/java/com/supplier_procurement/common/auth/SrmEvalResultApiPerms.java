package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmEvalResult 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_eval_result:*）。
 */
@Component
public class SrmEvalResultApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_eval_result/page", "supplier_procurement_srm_eval_result:list");
        m.put("GET /srm_eval_result/tree", "supplier_procurement_srm_eval_result:list");
        m.put("GET /srm_eval_result/options", "supplier_procurement_srm_eval_result:list");
        m.put("GET /srm_eval_result/bind-values", "supplier_procurement_srm_eval_result:list");
        m.put("GET /srm_eval_result/{id}", "supplier_procurement_srm_eval_result:list");
        m.put("GET /srm_eval_result/{id}/with-children", "supplier_procurement_srm_eval_result:list");
        m.put("POST /srm_eval_result/export", "supplier_procurement_srm_eval_result:list");
        m.put("GET /srm_eval_result/import-template", "supplier_procurement_srm_eval_result:list");
        m.put("GET /srm_eval_result/import/failed", "supplier_procurement_srm_eval_result:list");
        m.put("POST /srm_eval_result", "supplier_procurement_srm_eval_result:add");
        m.put("PUT /srm_eval_result", "supplier_procurement_srm_eval_result:edit");
        m.put("POST /srm_eval_result/import", "supplier_procurement_srm_eval_result:add");
        m.put("POST /srm_eval_result/save-with-children", "supplier_procurement_srm_eval_result:edit");
        m.put("DELETE /srm_eval_result/{id}", "supplier_procurement_srm_eval_result:remove");
        return m;
    }
}
