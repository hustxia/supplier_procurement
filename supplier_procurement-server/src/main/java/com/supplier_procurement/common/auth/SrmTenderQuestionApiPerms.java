package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmTenderQuestion 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_tender_question:*）。
 */
@Component
public class SrmTenderQuestionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_tender_question/page", "supplier_procurement_srm_tender_question:list");
        m.put("GET /srm_tender_question/tree", "supplier_procurement_srm_tender_question:list");
        m.put("GET /srm_tender_question/options", "supplier_procurement_srm_tender_question:list");
        m.put("GET /srm_tender_question/bind-values", "supplier_procurement_srm_tender_question:list");
        m.put("GET /srm_tender_question/{id}", "supplier_procurement_srm_tender_question:list");
        m.put("GET /srm_tender_question/{id}/with-children", "supplier_procurement_srm_tender_question:list");
        m.put("POST /srm_tender_question/export", "supplier_procurement_srm_tender_question:list");
        m.put("GET /srm_tender_question/import-template", "supplier_procurement_srm_tender_question:list");
        m.put("GET /srm_tender_question/import/failed", "supplier_procurement_srm_tender_question:list");
        m.put("POST /srm_tender_question", "supplier_procurement_srm_tender_question:add");
        m.put("PUT /srm_tender_question", "supplier_procurement_srm_tender_question:edit");
        m.put("POST /srm_tender_question/import", "supplier_procurement_srm_tender_question:add");
        m.put("POST /srm_tender_question/save-with-children", "supplier_procurement_srm_tender_question:edit");
        m.put("DELETE /srm_tender_question/{id}", "supplier_procurement_srm_tender_question:remove");
        return m;
    }
}
