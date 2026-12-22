package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQuarantine 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quarantine:*）。
 */
@Component
public class SrmQuarantineApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quarantine/page", "supplier_procurement_srm_quarantine:list");
        m.put("GET /srm_quarantine/tree", "supplier_procurement_srm_quarantine:list");
        m.put("GET /srm_quarantine/options", "supplier_procurement_srm_quarantine:list");
        m.put("GET /srm_quarantine/bind-values", "supplier_procurement_srm_quarantine:list");
        m.put("GET /srm_quarantine/{id}", "supplier_procurement_srm_quarantine:list");
        m.put("GET /srm_quarantine/{id}/with-children", "supplier_procurement_srm_quarantine:list");
        m.put("POST /srm_quarantine/export", "supplier_procurement_srm_quarantine:list");
        m.put("GET /srm_quarantine/import-template", "supplier_procurement_srm_quarantine:list");
        m.put("GET /srm_quarantine/import/failed", "supplier_procurement_srm_quarantine:list");
        m.put("POST /srm_quarantine", "supplier_procurement_srm_quarantine:add");
        m.put("PUT /srm_quarantine", "supplier_procurement_srm_quarantine:edit");
        m.put("POST /srm_quarantine/import", "supplier_procurement_srm_quarantine:add");
        m.put("POST /srm_quarantine/save-with-children", "supplier_procurement_srm_quarantine:edit");
        m.put("DELETE /srm_quarantine/{id}", "supplier_procurement_srm_quarantine:remove");
        return m;
    }
}
