package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmEvalTask 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_eval_task:*）。
 */
@Component
public class SrmEvalTaskApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_eval_task/page", "supplier_procurement_srm_eval_task:list");
        m.put("GET /srm_eval_task/tree", "supplier_procurement_srm_eval_task:list");
        m.put("GET /srm_eval_task/options", "supplier_procurement_srm_eval_task:list");
        m.put("GET /srm_eval_task/bind-values", "supplier_procurement_srm_eval_task:list");
        m.put("GET /srm_eval_task/{id}", "supplier_procurement_srm_eval_task:list");
        m.put("GET /srm_eval_task/{id}/with-children", "supplier_procurement_srm_eval_task:list");
        m.put("POST /srm_eval_task/export", "supplier_procurement_srm_eval_task:list");
        m.put("GET /srm_eval_task/import-template", "supplier_procurement_srm_eval_task:list");
        m.put("GET /srm_eval_task/import/failed", "supplier_procurement_srm_eval_task:list");
        m.put("POST /srm_eval_task", "supplier_procurement_srm_eval_task:add");
        m.put("PUT /srm_eval_task", "supplier_procurement_srm_eval_task:edit");
        m.put("POST /srm_eval_task/import", "supplier_procurement_srm_eval_task:add");
        m.put("POST /srm_eval_task/save-with-children", "supplier_procurement_srm_eval_task:edit");
        m.put("DELETE /srm_eval_task/{id}", "supplier_procurement_srm_eval_task:remove");
        return m;
    }
}
