package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQualityNotice 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quality_notice:*）。
 */
@Component
public class SrmQualityNoticeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quality_notice/page", "supplier_procurement_srm_quality_notice:list");
        m.put("GET /srm_quality_notice/tree", "supplier_procurement_srm_quality_notice:list");
        m.put("GET /srm_quality_notice/options", "supplier_procurement_srm_quality_notice:list");
        m.put("GET /srm_quality_notice/bind-values", "supplier_procurement_srm_quality_notice:list");
        m.put("GET /srm_quality_notice/{id}", "supplier_procurement_srm_quality_notice:list");
        m.put("GET /srm_quality_notice/{id}/with-children", "supplier_procurement_srm_quality_notice:list");
        m.put("POST /srm_quality_notice/export", "supplier_procurement_srm_quality_notice:list");
        m.put("GET /srm_quality_notice/import-template", "supplier_procurement_srm_quality_notice:list");
        m.put("GET /srm_quality_notice/import/failed", "supplier_procurement_srm_quality_notice:list");
        m.put("POST /srm_quality_notice", "supplier_procurement_srm_quality_notice:add");
        m.put("PUT /srm_quality_notice", "supplier_procurement_srm_quality_notice:edit");
        m.put("POST /srm_quality_notice/import", "supplier_procurement_srm_quality_notice:add");
        m.put("POST /srm_quality_notice/save-with-children", "supplier_procurement_srm_quality_notice:edit");
        m.put("DELETE /srm_quality_notice/{id}", "supplier_procurement_srm_quality_notice:remove");
        return m;
    }
}
