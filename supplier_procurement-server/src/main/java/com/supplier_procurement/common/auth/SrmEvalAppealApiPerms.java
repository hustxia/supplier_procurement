package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmEvalAppeal 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_eval_appeal:*）。
 */
@Component
public class SrmEvalAppealApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_eval_appeal/page", "supplier_procurement_srm_eval_appeal:list");
        m.put("GET /srm_eval_appeal/tree", "supplier_procurement_srm_eval_appeal:list");
        m.put("GET /srm_eval_appeal/options", "supplier_procurement_srm_eval_appeal:list");
        m.put("GET /srm_eval_appeal/bind-values", "supplier_procurement_srm_eval_appeal:list");
        m.put("GET /srm_eval_appeal/{id}", "supplier_procurement_srm_eval_appeal:list");
        m.put("GET /srm_eval_appeal/{id}/with-children", "supplier_procurement_srm_eval_appeal:list");
        m.put("POST /srm_eval_appeal/export", "supplier_procurement_srm_eval_appeal:list");
        m.put("GET /srm_eval_appeal/import-template", "supplier_procurement_srm_eval_appeal:list");
        m.put("GET /srm_eval_appeal/import/failed", "supplier_procurement_srm_eval_appeal:list");
        m.put("POST /srm_eval_appeal", "supplier_procurement_srm_eval_appeal:add");
        m.put("PUT /srm_eval_appeal", "supplier_procurement_srm_eval_appeal:edit");
        m.put("POST /srm_eval_appeal/import", "supplier_procurement_srm_eval_appeal:add");
        m.put("POST /srm_eval_appeal/save-with-children", "supplier_procurement_srm_eval_appeal:edit");
        m.put("DELETE /srm_eval_appeal/{id}", "supplier_procurement_srm_eval_appeal:remove");
        return m;
    }
}
