package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmAward 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_award:*）。
 */
@Component
public class SrmAwardApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_award/page", "supplier_procurement_srm_award:list");
        m.put("GET /srm_award/tree", "supplier_procurement_srm_award:list");
        m.put("GET /srm_award/options", "supplier_procurement_srm_award:list");
        m.put("GET /srm_award/bind-values", "supplier_procurement_srm_award:list");
        m.put("GET /srm_award/{id}", "supplier_procurement_srm_award:list");
        m.put("GET /srm_award/{id}/with-children", "supplier_procurement_srm_award:list");
        m.put("POST /srm_award/export", "supplier_procurement_srm_award:list");
        m.put("GET /srm_award/import-template", "supplier_procurement_srm_award:list");
        m.put("GET /srm_award/import/failed", "supplier_procurement_srm_award:list");
        m.put("POST /srm_award", "supplier_procurement_srm_award:add");
        m.put("PUT /srm_award", "supplier_procurement_srm_award:edit");
        m.put("POST /srm_award/import", "supplier_procurement_srm_award:add");
        m.put("POST /srm_award/save-with-children", "supplier_procurement_srm_award:edit");
        m.put("DELETE /srm_award/{id}", "supplier_procurement_srm_award:remove");
        return m;
    }
}
