package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmEvalGradeRule 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_eval_grade_rule:*）。
 */
@Component
public class SrmEvalGradeRuleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_eval_grade_rule/page", "supplier_procurement_srm_eval_grade_rule:list");
        m.put("GET /srm_eval_grade_rule/tree", "supplier_procurement_srm_eval_grade_rule:list");
        m.put("GET /srm_eval_grade_rule/options", "supplier_procurement_srm_eval_grade_rule:list");
        m.put("GET /srm_eval_grade_rule/bind-values", "supplier_procurement_srm_eval_grade_rule:list");
        m.put("GET /srm_eval_grade_rule/{id}", "supplier_procurement_srm_eval_grade_rule:list");
        m.put("GET /srm_eval_grade_rule/{id}/with-children", "supplier_procurement_srm_eval_grade_rule:list");
        m.put("POST /srm_eval_grade_rule/export", "supplier_procurement_srm_eval_grade_rule:list");
        m.put("GET /srm_eval_grade_rule/import-template", "supplier_procurement_srm_eval_grade_rule:list");
        m.put("GET /srm_eval_grade_rule/import/failed", "supplier_procurement_srm_eval_grade_rule:list");
        m.put("POST /srm_eval_grade_rule", "supplier_procurement_srm_eval_grade_rule:add");
        m.put("PUT /srm_eval_grade_rule", "supplier_procurement_srm_eval_grade_rule:edit");
        m.put("POST /srm_eval_grade_rule/import", "supplier_procurement_srm_eval_grade_rule:add");
        m.put("POST /srm_eval_grade_rule/save-with-children", "supplier_procurement_srm_eval_grade_rule:edit");
        m.put("DELETE /srm_eval_grade_rule/{id}", "supplier_procurement_srm_eval_grade_rule:remove");
        return m;
    }
}
