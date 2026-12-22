package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmTenderExpertPick 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_tender_expert_pick:*）。
 */
@Component
public class SrmTenderExpertPickApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_tender_expert_pick/page", "supplier_procurement_srm_tender_expert_pick:list");
        m.put("GET /srm_tender_expert_pick/tree", "supplier_procurement_srm_tender_expert_pick:list");
        m.put("GET /srm_tender_expert_pick/options", "supplier_procurement_srm_tender_expert_pick:list");
        m.put("GET /srm_tender_expert_pick/bind-values", "supplier_procurement_srm_tender_expert_pick:list");
        m.put("GET /srm_tender_expert_pick/{id}", "supplier_procurement_srm_tender_expert_pick:list");
        m.put("GET /srm_tender_expert_pick/{id}/with-children", "supplier_procurement_srm_tender_expert_pick:list");
        m.put("POST /srm_tender_expert_pick/export", "supplier_procurement_srm_tender_expert_pick:list");
        m.put("GET /srm_tender_expert_pick/import-template", "supplier_procurement_srm_tender_expert_pick:list");
        m.put("GET /srm_tender_expert_pick/import/failed", "supplier_procurement_srm_tender_expert_pick:list");
        m.put("POST /srm_tender_expert_pick", "supplier_procurement_srm_tender_expert_pick:add");
        m.put("PUT /srm_tender_expert_pick", "supplier_procurement_srm_tender_expert_pick:edit");
        m.put("POST /srm_tender_expert_pick/import", "supplier_procurement_srm_tender_expert_pick:add");
        m.put("POST /srm_tender_expert_pick/save-with-children", "supplier_procurement_srm_tender_expert_pick:edit");
        m.put("DELETE /srm_tender_expert_pick/{id}", "supplier_procurement_srm_tender_expert_pick:remove");
        return m;
    }
}
