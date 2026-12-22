package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmQualityMeeting 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_quality_meeting:*）。
 */
@Component
public class SrmQualityMeetingApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_quality_meeting/page", "supplier_procurement_srm_quality_meeting:list");
        m.put("GET /srm_quality_meeting/tree", "supplier_procurement_srm_quality_meeting:list");
        m.put("GET /srm_quality_meeting/options", "supplier_procurement_srm_quality_meeting:list");
        m.put("GET /srm_quality_meeting/bind-values", "supplier_procurement_srm_quality_meeting:list");
        m.put("GET /srm_quality_meeting/{id}", "supplier_procurement_srm_quality_meeting:list");
        m.put("GET /srm_quality_meeting/{id}/with-children", "supplier_procurement_srm_quality_meeting:list");
        m.put("POST /srm_quality_meeting/export", "supplier_procurement_srm_quality_meeting:list");
        m.put("GET /srm_quality_meeting/import-template", "supplier_procurement_srm_quality_meeting:list");
        m.put("GET /srm_quality_meeting/import/failed", "supplier_procurement_srm_quality_meeting:list");
        m.put("POST /srm_quality_meeting", "supplier_procurement_srm_quality_meeting:add");
        m.put("PUT /srm_quality_meeting", "supplier_procurement_srm_quality_meeting:edit");
        m.put("POST /srm_quality_meeting/import", "supplier_procurement_srm_quality_meeting:add");
        m.put("POST /srm_quality_meeting/save-with-children", "supplier_procurement_srm_quality_meeting:edit");
        m.put("DELETE /srm_quality_meeting/{id}", "supplier_procurement_srm_quality_meeting:remove");
        return m;
    }
}
