package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmArrivalNotice 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_arrival_notice:*）。
 */
@Component
public class SrmArrivalNoticeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_arrival_notice/page", "supplier_procurement_srm_arrival_notice:list");
        m.put("GET /srm_arrival_notice/tree", "supplier_procurement_srm_arrival_notice:list");
        m.put("GET /srm_arrival_notice/options", "supplier_procurement_srm_arrival_notice:list");
        m.put("GET /srm_arrival_notice/bind-values", "supplier_procurement_srm_arrival_notice:list");
        m.put("GET /srm_arrival_notice/{id}", "supplier_procurement_srm_arrival_notice:list");
        m.put("GET /srm_arrival_notice/{id}/with-children", "supplier_procurement_srm_arrival_notice:list");
        m.put("POST /srm_arrival_notice/export", "supplier_procurement_srm_arrival_notice:list");
        m.put("GET /srm_arrival_notice/import-template", "supplier_procurement_srm_arrival_notice:list");
        m.put("GET /srm_arrival_notice/import/failed", "supplier_procurement_srm_arrival_notice:list");
        m.put("POST /srm_arrival_notice", "supplier_procurement_srm_arrival_notice:add");
        m.put("PUT /srm_arrival_notice", "supplier_procurement_srm_arrival_notice:edit");
        m.put("POST /srm_arrival_notice/import", "supplier_procurement_srm_arrival_notice:add");
        m.put("POST /srm_arrival_notice/save-with-children", "supplier_procurement_srm_arrival_notice:edit");
        m.put("DELETE /srm_arrival_notice/{id}", "supplier_procurement_srm_arrival_notice:remove");
        return m;
    }
}
