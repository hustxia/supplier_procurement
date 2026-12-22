package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierRegister 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_register:*）。
 */
@Component
public class SrmSupplierRegisterApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_register/page", "supplier_procurement_srm_supplier_register:list");
        m.put("GET /srm_supplier_register/tree", "supplier_procurement_srm_supplier_register:list");
        m.put("GET /srm_supplier_register/options", "supplier_procurement_srm_supplier_register:list");
        m.put("GET /srm_supplier_register/bind-values", "supplier_procurement_srm_supplier_register:list");
        m.put("GET /srm_supplier_register/{id}", "supplier_procurement_srm_supplier_register:list");
        m.put("GET /srm_supplier_register/{id}/with-children", "supplier_procurement_srm_supplier_register:list");
        m.put("POST /srm_supplier_register/export", "supplier_procurement_srm_supplier_register:list");
        m.put("GET /srm_supplier_register/import-template", "supplier_procurement_srm_supplier_register:list");
        m.put("GET /srm_supplier_register/import/failed", "supplier_procurement_srm_supplier_register:list");
        m.put("POST /srm_supplier_register", "supplier_procurement_srm_supplier_register:add");
        m.put("PUT /srm_supplier_register", "supplier_procurement_srm_supplier_register:edit");
        m.put("POST /srm_supplier_register/import", "supplier_procurement_srm_supplier_register:add");
        m.put("POST /srm_supplier_register/save-with-children", "supplier_procurement_srm_supplier_register:edit");
        m.put("DELETE /srm_supplier_register/{id}", "supplier_procurement_srm_supplier_register:remove");
        return m;
    }
}
