package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmFrameworkAgreement 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_framework_agreement:*）。
 */
@Component
public class SrmFrameworkAgreementApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_framework_agreement/page", "supplier_procurement_srm_framework_agreement:list");
        m.put("GET /srm_framework_agreement/tree", "supplier_procurement_srm_framework_agreement:list");
        m.put("GET /srm_framework_agreement/options", "supplier_procurement_srm_framework_agreement:list");
        m.put("GET /srm_framework_agreement/bind-values", "supplier_procurement_srm_framework_agreement:list");
        m.put("GET /srm_framework_agreement/{id}", "supplier_procurement_srm_framework_agreement:list");
        m.put("GET /srm_framework_agreement/{id}/with-children", "supplier_procurement_srm_framework_agreement:list");
        m.put("POST /srm_framework_agreement/export", "supplier_procurement_srm_framework_agreement:list");
        m.put("GET /srm_framework_agreement/import-template", "supplier_procurement_srm_framework_agreement:list");
        m.put("GET /srm_framework_agreement/import/failed", "supplier_procurement_srm_framework_agreement:list");
        m.put("POST /srm_framework_agreement", "supplier_procurement_srm_framework_agreement:add");
        m.put("PUT /srm_framework_agreement", "supplier_procurement_srm_framework_agreement:edit");
        m.put("POST /srm_framework_agreement/import", "supplier_procurement_srm_framework_agreement:add");
        m.put("POST /srm_framework_agreement/save-with-children", "supplier_procurement_srm_framework_agreement:edit");
        m.put("DELETE /srm_framework_agreement/{id}", "supplier_procurement_srm_framework_agreement:remove");
        return m;
    }
}
