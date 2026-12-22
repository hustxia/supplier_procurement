package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierCert 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_cert:*）。
 */
@Component
public class SrmSupplierCertApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_cert/page", "supplier_procurement_srm_supplier_cert:list");
        m.put("GET /srm_supplier_cert/tree", "supplier_procurement_srm_supplier_cert:list");
        m.put("GET /srm_supplier_cert/options", "supplier_procurement_srm_supplier_cert:list");
        m.put("GET /srm_supplier_cert/bind-values", "supplier_procurement_srm_supplier_cert:list");
        m.put("GET /srm_supplier_cert/{id}", "supplier_procurement_srm_supplier_cert:list");
        m.put("GET /srm_supplier_cert/{id}/with-children", "supplier_procurement_srm_supplier_cert:list");
        m.put("POST /srm_supplier_cert/export", "supplier_procurement_srm_supplier_cert:list");
        m.put("GET /srm_supplier_cert/import-template", "supplier_procurement_srm_supplier_cert:list");
        m.put("GET /srm_supplier_cert/import/failed", "supplier_procurement_srm_supplier_cert:list");
        m.put("POST /srm_supplier_cert", "supplier_procurement_srm_supplier_cert:add");
        m.put("PUT /srm_supplier_cert", "supplier_procurement_srm_supplier_cert:edit");
        m.put("POST /srm_supplier_cert/import", "supplier_procurement_srm_supplier_cert:add");
        m.put("POST /srm_supplier_cert/save-with-children", "supplier_procurement_srm_supplier_cert:edit");
        m.put("DELETE /srm_supplier_cert/{id}", "supplier_procurement_srm_supplier_cert:remove");
        return m;
    }
}
