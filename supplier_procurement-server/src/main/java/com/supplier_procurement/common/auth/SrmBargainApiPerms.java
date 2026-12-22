package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmBargain 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_bargain:*）。
 */
@Component
public class SrmBargainApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_bargain/page", "supplier_procurement_srm_bargain:list");
        m.put("GET /srm_bargain/tree", "supplier_procurement_srm_bargain:list");
        m.put("GET /srm_bargain/options", "supplier_procurement_srm_bargain:list");
        m.put("GET /srm_bargain/bind-values", "supplier_procurement_srm_bargain:list");
        m.put("GET /srm_bargain/{id}", "supplier_procurement_srm_bargain:list");
        m.put("GET /srm_bargain/{id}/with-children", "supplier_procurement_srm_bargain:list");
        m.put("POST /srm_bargain/export", "supplier_procurement_srm_bargain:list");
        m.put("GET /srm_bargain/import-template", "supplier_procurement_srm_bargain:list");
        m.put("GET /srm_bargain/import/failed", "supplier_procurement_srm_bargain:list");
        m.put("POST /srm_bargain", "supplier_procurement_srm_bargain:add");
        m.put("PUT /srm_bargain", "supplier_procurement_srm_bargain:edit");
        m.put("POST /srm_bargain/import", "supplier_procurement_srm_bargain:add");
        m.put("POST /srm_bargain/save-with-children", "supplier_procurement_srm_bargain:edit");
        m.put("DELETE /srm_bargain/{id}", "supplier_procurement_srm_bargain:remove");
        return m;
    }
}
