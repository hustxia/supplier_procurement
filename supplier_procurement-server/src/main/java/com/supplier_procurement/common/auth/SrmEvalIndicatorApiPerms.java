package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmEvalIndicator 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_eval_indicator:*）。
 */
@Component
public class SrmEvalIndicatorApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_eval_indicator/page", "supplier_procurement_srm_eval_indicator:list");
        m.put("GET /srm_eval_indicator/tree", "supplier_procurement_srm_eval_indicator:list");
        m.put("GET /srm_eval_indicator/options", "supplier_procurement_srm_eval_indicator:list");
        m.put("GET /srm_eval_indicator/bind-values", "supplier_procurement_srm_eval_indicator:list");
        m.put("GET /srm_eval_indicator/{id}", "supplier_procurement_srm_eval_indicator:list");
        m.put("GET /srm_eval_indicator/{id}/with-children", "supplier_procurement_srm_eval_indicator:list");
        m.put("POST /srm_eval_indicator/export", "supplier_procurement_srm_eval_indicator:list");
        m.put("GET /srm_eval_indicator/import-template", "supplier_procurement_srm_eval_indicator:list");
        m.put("GET /srm_eval_indicator/import/failed", "supplier_procurement_srm_eval_indicator:list");
        m.put("POST /srm_eval_indicator", "supplier_procurement_srm_eval_indicator:add");
        m.put("PUT /srm_eval_indicator", "supplier_procurement_srm_eval_indicator:edit");
        m.put("POST /srm_eval_indicator/import", "supplier_procurement_srm_eval_indicator:add");
        m.put("POST /srm_eval_indicator/save-with-children", "supplier_procurement_srm_eval_indicator:edit");
        m.put("DELETE /srm_eval_indicator/{id}", "supplier_procurement_srm_eval_indicator:remove");
        return m;
    }
}
