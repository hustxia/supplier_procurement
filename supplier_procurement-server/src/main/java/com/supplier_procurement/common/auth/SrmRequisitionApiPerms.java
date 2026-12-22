package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmRequisition 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_requisition:*）。
 */
@Component
public class SrmRequisitionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_requisition/page", "supplier_procurement_srm_requisition:list");
        m.put("GET /srm_requisition/tree", "supplier_procurement_srm_requisition:list");
        m.put("GET /srm_requisition/options", "supplier_procurement_srm_requisition:list");
        m.put("GET /srm_requisition/bind-values", "supplier_procurement_srm_requisition:list");
        m.put("GET /srm_requisition/{id}", "supplier_procurement_srm_requisition:list");
        m.put("GET /srm_requisition/{id}/with-children", "supplier_procurement_srm_requisition:list");
        m.put("POST /srm_requisition/export", "supplier_procurement_srm_requisition:list");
        m.put("GET /srm_requisition/import-template", "supplier_procurement_srm_requisition:list");
        m.put("GET /srm_requisition/import/failed", "supplier_procurement_srm_requisition:list");
        m.put("POST /srm_requisition", "supplier_procurement_srm_requisition:add");
        m.put("PUT /srm_requisition", "supplier_procurement_srm_requisition:edit");
        m.put("POST /srm_requisition/import", "supplier_procurement_srm_requisition:add");
        m.put("POST /srm_requisition/save-with-children", "supplier_procurement_srm_requisition:edit");
        m.put("DELETE /srm_requisition/{id}", "supplier_procurement_srm_requisition:remove");
        return m;
    }
}
