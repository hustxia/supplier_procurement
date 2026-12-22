package com.supplier_procurement.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SrmEvalReward 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（supplier_procurement_srm_eval_reward:*）。
 */
@Component
public class SrmEvalRewardApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /srm_eval_reward/page", "supplier_procurement_srm_eval_reward:list");
        m.put("GET /srm_eval_reward/tree", "supplier_procurement_srm_eval_reward:list");
        m.put("GET /srm_eval_reward/options", "supplier_procurement_srm_eval_reward:list");
        m.put("GET /srm_eval_reward/bind-values", "supplier_procurement_srm_eval_reward:list");
        m.put("GET /srm_eval_reward/{id}", "supplier_procurement_srm_eval_reward:list");
        m.put("GET /srm_eval_reward/{id}/with-children", "supplier_procurement_srm_eval_reward:list");
        m.put("POST /srm_eval_reward/export", "supplier_procurement_srm_eval_reward:list");
        m.put("GET /srm_eval_reward/import-template", "supplier_procurement_srm_eval_reward:list");
        m.put("GET /srm_eval_reward/import/failed", "supplier_procurement_srm_eval_reward:list");
        m.put("POST /srm_eval_reward", "supplier_procurement_srm_eval_reward:add");
        m.put("PUT /srm_eval_reward", "supplier_procurement_srm_eval_reward:edit");
        m.put("POST /srm_eval_reward/import", "supplier_procurement_srm_eval_reward:add");
        m.put("POST /srm_eval_reward/save-with-children", "supplier_procurement_srm_eval_reward:edit");
        m.put("DELETE /srm_eval_reward/{id}", "supplier_procurement_srm_eval_reward:remove");
        return m;
    }
}
