package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmTenderExpert 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_tender_expert:*）。
 */
@Component
public class SrmTenderExpertApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_tender_expert/page", "supplier_procurement_srm_tender_expert:list");
        m.put("GET /srm_tender_expert/tree", "supplier_procurement_srm_tender_expert:list");
        m.put("GET /srm_tender_expert/options", "supplier_procurement_srm_tender_expert:list");
        m.put("GET /srm_tender_expert/bind-values", "supplier_procurement_srm_tender_expert:list");
        m.put("GET /srm_tender_expert/{id}", "supplier_procurement_srm_tender_expert:list");
        m.put("GET /srm_tender_expert/{id}/with-children", "supplier_procurement_srm_tender_expert:list");
        m.put("POST /srm_tender_expert/export", "supplier_procurement_srm_tender_expert:list");
        m.put("GET /srm_tender_expert/import-template", "supplier_procurement_srm_tender_expert:list");
        m.put("GET /srm_tender_expert/import/failed", "supplier_procurement_srm_tender_expert:list");
        m.put("POST /srm_tender_expert", "supplier_procurement_srm_tender_expert:add");
        m.put("PUT /srm_tender_expert", "supplier_procurement_srm_tender_expert:edit");
        m.put("POST /srm_tender_expert/import", "supplier_procurement_srm_tender_expert:add");
        m.put("POST /srm_tender_expert/save-with-children", "supplier_procurement_srm_tender_expert:edit");
        m.put("DELETE /srm_tender_expert/{id}", "supplier_procurement_srm_tender_expert:remove");
        return m;
    }
}
