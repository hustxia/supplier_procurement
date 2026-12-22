package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmSupplierSample 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_supplier_sample:*）。
 */
@Component
public class SrmSupplierSampleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_supplier_sample/page", "supplier_procurement_srm_supplier_sample:list");
        m.put("GET /srm_supplier_sample/tree", "supplier_procurement_srm_supplier_sample:list");
        m.put("GET /srm_supplier_sample/options", "supplier_procurement_srm_supplier_sample:list");
        m.put("GET /srm_supplier_sample/bind-values", "supplier_procurement_srm_supplier_sample:list");
        m.put("GET /srm_supplier_sample/{id}", "supplier_procurement_srm_supplier_sample:list");
        m.put("GET /srm_supplier_sample/{id}/with-children", "supplier_procurement_srm_supplier_sample:list");
        m.put("POST /srm_supplier_sample/export", "supplier_procurement_srm_supplier_sample:list");
        m.put("GET /srm_supplier_sample/import-template", "supplier_procurement_srm_supplier_sample:list");
        m.put("GET /srm_supplier_sample/import/failed", "supplier_procurement_srm_supplier_sample:list");
        m.put("POST /srm_supplier_sample", "supplier_procurement_srm_supplier_sample:add");
        m.put("PUT /srm_supplier_sample", "supplier_procurement_srm_supplier_sample:edit");
        m.put("POST /srm_supplier_sample/import", "supplier_procurement_srm_supplier_sample:add");
        m.put("POST /srm_supplier_sample/save-with-children", "supplier_procurement_srm_supplier_sample:edit");
        m.put("DELETE /srm_supplier_sample/{id}", "supplier_procurement_srm_supplier_sample:remove");
        return m;
    }
}
