package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmCorrectiveAction 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_corrective_action:*）。
 */
@Component
public class SrmCorrectiveActionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_corrective_action/page", "supplier_procurement_srm_corrective_action:list");
        m.put("GET /srm_corrective_action/tree", "supplier_procurement_srm_corrective_action:list");
        m.put("GET /srm_corrective_action/options", "supplier_procurement_srm_corrective_action:list");
        m.put("GET /srm_corrective_action/bind-values", "supplier_procurement_srm_corrective_action:list");
        m.put("GET /srm_corrective_action/{id}", "supplier_procurement_srm_corrective_action:list");
        m.put("GET /srm_corrective_action/{id}/with-children", "supplier_procurement_srm_corrective_action:list");
        m.put("POST /srm_corrective_action/export", "supplier_procurement_srm_corrective_action:list");
        m.put("GET /srm_corrective_action/import-template", "supplier_procurement_srm_corrective_action:list");
        m.put("GET /srm_corrective_action/import/failed", "supplier_procurement_srm_corrective_action:list");
        m.put("POST /srm_corrective_action", "supplier_procurement_srm_corrective_action:add");
        m.put("PUT /srm_corrective_action", "supplier_procurement_srm_corrective_action:edit");
        m.put("POST /srm_corrective_action/import", "supplier_procurement_srm_corrective_action:add");
        m.put("POST /srm_corrective_action/save-with-children", "supplier_procurement_srm_corrective_action:edit");
        m.put("DELETE /srm_corrective_action/{id}", "supplier_procurement_srm_corrective_action:remove");
        return m;
    }
}
