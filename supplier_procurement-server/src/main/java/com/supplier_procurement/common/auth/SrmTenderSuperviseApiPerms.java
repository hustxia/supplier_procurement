package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmTenderSupervise 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_tender_supervise:*）。
 */
@Component
public class SrmTenderSuperviseApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_tender_supervise/page", "supplier_procurement_srm_tender_supervise:list");
        m.put("GET /srm_tender_supervise/tree", "supplier_procurement_srm_tender_supervise:list");
        m.put("GET /srm_tender_supervise/options", "supplier_procurement_srm_tender_supervise:list");
        m.put("GET /srm_tender_supervise/bind-values", "supplier_procurement_srm_tender_supervise:list");
        m.put("GET /srm_tender_supervise/{id}", "supplier_procurement_srm_tender_supervise:list");
        m.put("GET /srm_tender_supervise/{id}/with-children", "supplier_procurement_srm_tender_supervise:list");
        m.put("POST /srm_tender_supervise/export", "supplier_procurement_srm_tender_supervise:list");
        m.put("GET /srm_tender_supervise/import-template", "supplier_procurement_srm_tender_supervise:list");
        m.put("GET /srm_tender_supervise/import/failed", "supplier_procurement_srm_tender_supervise:list");
        m.put("POST /srm_tender_supervise", "supplier_procurement_srm_tender_supervise:add");
        m.put("PUT /srm_tender_supervise", "supplier_procurement_srm_tender_supervise:edit");
        m.put("POST /srm_tender_supervise/import", "supplier_procurement_srm_tender_supervise:add");
        m.put("POST /srm_tender_supervise/save-with-children", "supplier_procurement_srm_tender_supervise:edit");
        m.put("DELETE /srm_tender_supervise/{id}", "supplier_procurement_srm_tender_supervise:remove");
        return m;
    }
}
