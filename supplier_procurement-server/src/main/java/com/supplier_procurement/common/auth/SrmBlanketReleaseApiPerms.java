package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmBlanketRelease 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_blanket_release:*）。
 */
@Component
public class SrmBlanketReleaseApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_blanket_release/page", "supplier_procurement_srm_blanket_release:list");
        m.put("GET /srm_blanket_release/tree", "supplier_procurement_srm_blanket_release:list");
        m.put("GET /srm_blanket_release/options", "supplier_procurement_srm_blanket_release:list");
        m.put("GET /srm_blanket_release/bind-values", "supplier_procurement_srm_blanket_release:list");
        m.put("GET /srm_blanket_release/{id}", "supplier_procurement_srm_blanket_release:list");
        m.put("GET /srm_blanket_release/{id}/with-children", "supplier_procurement_srm_blanket_release:list");
        m.put("POST /srm_blanket_release/export", "supplier_procurement_srm_blanket_release:list");
        m.put("GET /srm_blanket_release/import-template", "supplier_procurement_srm_blanket_release:list");
        m.put("GET /srm_blanket_release/import/failed", "supplier_procurement_srm_blanket_release:list");
        m.put("POST /srm_blanket_release", "supplier_procurement_srm_blanket_release:add");
        m.put("PUT /srm_blanket_release", "supplier_procurement_srm_blanket_release:edit");
        m.put("POST /srm_blanket_release/import", "supplier_procurement_srm_blanket_release:add");
        m.put("POST /srm_blanket_release/save-with-children", "supplier_procurement_srm_blanket_release:edit");
        m.put("DELETE /srm_blanket_release/{id}", "supplier_procurement_srm_blanket_release:remove");
        return m;
    }
}
