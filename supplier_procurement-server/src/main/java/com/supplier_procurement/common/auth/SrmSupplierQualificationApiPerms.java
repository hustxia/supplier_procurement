package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierQualification 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_qualification:*）。
 */
@Component
public class SrmSupplierQualificationApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_qualification/page", "supplier_procurement_srm_supplier_qualification:list");
        m.put("GET /srm_supplier_qualification/tree", "supplier_procurement_srm_supplier_qualification:list");
        m.put("GET /srm_supplier_qualification/options", "supplier_procurement_srm_supplier_qualification:list");
        m.put("GET /srm_supplier_qualification/bind-values", "supplier_procurement_srm_supplier_qualification:list");
        m.put("GET /srm_supplier_qualification/{id}", "supplier_procurement_srm_supplier_qualification:list");
        m.put("GET /srm_supplier_qualification/{id}/with-children", "supplier_procurement_srm_supplier_qualification:list");
        m.put("POST /srm_supplier_qualification/export", "supplier_procurement_srm_supplier_qualification:list");
        m.put("GET /srm_supplier_qualification/import-template", "supplier_procurement_srm_supplier_qualification:list");
        m.put("GET /srm_supplier_qualification/import/failed", "supplier_procurement_srm_supplier_qualification:list");
        m.put("POST /srm_supplier_qualification", "supplier_procurement_srm_supplier_qualification:add");
        m.put("PUT /srm_supplier_qualification", "supplier_procurement_srm_supplier_qualification:edit");
        m.put("POST /srm_supplier_qualification/import", "supplier_procurement_srm_supplier_qualification:add");
        m.put("POST /srm_supplier_qualification/save-with-children", "supplier_procurement_srm_supplier_qualification:edit");
        m.put("DELETE /srm_supplier_qualification/{id}", "supplier_procurement_srm_supplier_qualification:remove");
        return m;
    }
}
