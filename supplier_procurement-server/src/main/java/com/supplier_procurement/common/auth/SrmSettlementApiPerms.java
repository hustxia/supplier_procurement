package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSettlement 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_settlement:*）。
 */
@Component
public class SrmSettlementApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_settlement/page", "supplier_procurement_srm_settlement:list");
        m.put("GET /srm_settlement/tree", "supplier_procurement_srm_settlement:list");
        m.put("GET /srm_settlement/options", "supplier_procurement_srm_settlement:list");
        m.put("GET /srm_settlement/bind-values", "supplier_procurement_srm_settlement:list");
        m.put("GET /srm_settlement/{id}", "supplier_procurement_srm_settlement:list");
        m.put("GET /srm_settlement/{id}/with-children", "supplier_procurement_srm_settlement:list");
        m.put("POST /srm_settlement/export", "supplier_procurement_srm_settlement:list");
        m.put("GET /srm_settlement/import-template", "supplier_procurement_srm_settlement:list");
        m.put("GET /srm_settlement/import/failed", "supplier_procurement_srm_settlement:list");
        m.put("POST /srm_settlement", "supplier_procurement_srm_settlement:add");
        m.put("PUT /srm_settlement", "supplier_procurement_srm_settlement:edit");
        m.put("POST /srm_settlement/import", "supplier_procurement_srm_settlement:add");
        m.put("POST /srm_settlement/save-with-children", "supplier_procurement_srm_settlement:edit");
        m.put("DELETE /srm_settlement/{id}", "supplier_procurement_srm_settlement:remove");
        return m;
    }
}
