package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmRiskRegister 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_risk_register:*）。
 */
@Component
public class SrmRiskRegisterApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_risk_register/page", "supplier_procurement_srm_risk_register:list");
        m.put("GET /srm_risk_register/tree", "supplier_procurement_srm_risk_register:list");
        m.put("GET /srm_risk_register/options", "supplier_procurement_srm_risk_register:list");
        m.put("GET /srm_risk_register/bind-values", "supplier_procurement_srm_risk_register:list");
        m.put("GET /srm_risk_register/{id}", "supplier_procurement_srm_risk_register:list");
        m.put("GET /srm_risk_register/{id}/with-children", "supplier_procurement_srm_risk_register:list");
        m.put("POST /srm_risk_register/export", "supplier_procurement_srm_risk_register:list");
        m.put("GET /srm_risk_register/import-template", "supplier_procurement_srm_risk_register:list");
        m.put("GET /srm_risk_register/import/failed", "supplier_procurement_srm_risk_register:list");
        m.put("POST /srm_risk_register", "supplier_procurement_srm_risk_register:add");
        m.put("PUT /srm_risk_register", "supplier_procurement_srm_risk_register:edit");
        m.put("POST /srm_risk_register/import", "supplier_procurement_srm_risk_register:add");
        m.put("POST /srm_risk_register/save-with-children", "supplier_procurement_srm_risk_register:edit");
        m.put("DELETE /srm_risk_register/{id}", "supplier_procurement_srm_risk_register:remove");
        return m;
    }
}
