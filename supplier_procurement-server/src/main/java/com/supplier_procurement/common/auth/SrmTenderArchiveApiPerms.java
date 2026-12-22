package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmTenderArchive 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_tender_archive:*）。
 */
@Component
public class SrmTenderArchiveApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_tender_archive/page", "supplier_procurement_srm_tender_archive:list");
        m.put("GET /srm_tender_archive/tree", "supplier_procurement_srm_tender_archive:list");
        m.put("GET /srm_tender_archive/options", "supplier_procurement_srm_tender_archive:list");
        m.put("GET /srm_tender_archive/bind-values", "supplier_procurement_srm_tender_archive:list");
        m.put("GET /srm_tender_archive/{id}", "supplier_procurement_srm_tender_archive:list");
        m.put("GET /srm_tender_archive/{id}/with-children", "supplier_procurement_srm_tender_archive:list");
        m.put("POST /srm_tender_archive/export", "supplier_procurement_srm_tender_archive:list");
        m.put("GET /srm_tender_archive/import-template", "supplier_procurement_srm_tender_archive:list");
        m.put("GET /srm_tender_archive/import/failed", "supplier_procurement_srm_tender_archive:list");
        m.put("POST /srm_tender_archive", "supplier_procurement_srm_tender_archive:add");
        m.put("PUT /srm_tender_archive", "supplier_procurement_srm_tender_archive:edit");
        m.put("POST /srm_tender_archive/import", "supplier_procurement_srm_tender_archive:add");
        m.put("POST /srm_tender_archive/save-with-children", "supplier_procurement_srm_tender_archive:edit");
        m.put("DELETE /srm_tender_archive/{id}", "supplier_procurement_srm_tender_archive:remove");
        return m;
    }
}
