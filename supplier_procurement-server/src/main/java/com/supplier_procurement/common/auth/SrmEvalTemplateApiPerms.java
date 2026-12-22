package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmEvalTemplate 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_eval_template:*）。
 */
@Component
public class SrmEvalTemplateApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_eval_template/page", "supplier_procurement_srm_eval_template:list");
        m.put("GET /srm_eval_template/tree", "supplier_procurement_srm_eval_template:list");
        m.put("GET /srm_eval_template/options", "supplier_procurement_srm_eval_template:list");
        m.put("GET /srm_eval_template/bind-values", "supplier_procurement_srm_eval_template:list");
        m.put("GET /srm_eval_template/{id}", "supplier_procurement_srm_eval_template:list");
        m.put("GET /srm_eval_template/{id}/with-children", "supplier_procurement_srm_eval_template:list");
        m.put("POST /srm_eval_template/export", "supplier_procurement_srm_eval_template:list");
        m.put("GET /srm_eval_template/import-template", "supplier_procurement_srm_eval_template:list");
        m.put("GET /srm_eval_template/import/failed", "supplier_procurement_srm_eval_template:list");
        m.put("POST /srm_eval_template", "supplier_procurement_srm_eval_template:add");
        m.put("PUT /srm_eval_template", "supplier_procurement_srm_eval_template:edit");
        m.put("POST /srm_eval_template/import", "supplier_procurement_srm_eval_template:add");
        m.put("POST /srm_eval_template/save-with-children", "supplier_procurement_srm_eval_template:edit");
        m.put("DELETE /srm_eval_template/{id}", "supplier_procurement_srm_eval_template:remove");
        return m;
    }
}
