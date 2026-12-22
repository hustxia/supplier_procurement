/* eslint-disable */
// 该文件由代码生成器自动维护，请勿手工编辑。
// 注册/删除菜单后会自动重建；要移除某个生成页面，请先删除表配置。
// 结构为三级：系统 → 业务域 → 页面，菜单树与路由共用同一套分组推导。
import Layout from '@/layout/index.vue'
import { h } from 'vue'
import { RouterView } from 'vue-router'
const GroupView = { name: 'GroupView', render: () => h(RouterView) }
export default [
  {
    path: '/supplier_procurement',
    component: Layout,
    meta: { title: '供应商协同采购系统', i18nKey: 'menu.supplier_procurement' },
    children: [
      {
        path: 'base',
        component: GroupView,
        meta: { title: '采购基础数据', i18nKey: 'menu.supplier_procurement.base' },
        children: [
          { path: 'srm_material_category/list', name: 'SrmMaterialCategory', component: () => import('@/views/srm_material_category/index.vue'), meta: { title: '物料分类', i18nKey: 'menu.supplier_procurement.base.srm_material_category' } },
          { path: 'srm_material/list', name: 'SrmMaterial', component: () => import('@/views/srm_material/index.vue'), meta: { title: '物料档案', i18nKey: 'menu.supplier_procurement.base.srm_material' } },
          { path: 'srm_material_spec/list', name: 'SrmMaterialSpec', component: () => import('@/views/srm_material_spec/index.vue'), meta: { title: '物料技术规格', i18nKey: 'menu.supplier_procurement.base.srm_material_spec' } },
          { path: 'srm_material_price_history/list', name: 'SrmMaterialPriceHistory', component: () => import('@/views/srm_material_price_history/index.vue'), meta: { title: '物料价格历史', i18nKey: 'menu.supplier_procurement.base.srm_material_price_history' } },
          { path: 'srm_material_substitute/list', name: 'SrmMaterialSubstitute', component: () => import('@/views/srm_material_substitute/index.vue'), meta: { title: '替代物料', i18nKey: 'menu.supplier_procurement.base.srm_material_substitute' } },
          { path: 'srm_measure_unit/list', name: 'SrmMeasureUnit', component: () => import('@/views/srm_measure_unit/index.vue'), meta: { title: '计量单位', i18nKey: 'menu.supplier_procurement.base.srm_measure_unit' } },
          { path: 'srm_warehouse/list', name: 'SrmWarehouse', component: () => import('@/views/srm_warehouse/index.vue'), meta: { title: '仓库档案', i18nKey: 'menu.supplier_procurement.base.srm_warehouse' } },
          { path: 'srm_purchase_org/list', name: 'SrmPurchaseOrg', component: () => import('@/views/srm_purchase_org/index.vue'), meta: { title: '采购组织', i18nKey: 'menu.supplier_procurement.base.srm_purchase_org' } },
          { path: 'srm_buyer/list', name: 'SrmBuyer', component: () => import('@/views/srm_buyer/index.vue'), meta: { title: '采购员档案', i18nKey: 'menu.supplier_procurement.base.srm_buyer' } },
          { path: 'srm_purchase_channel/list', name: 'SrmPurchaseChannel', component: () => import('@/views/srm_purchase_channel/index.vue'), meta: { title: '采购渠道', i18nKey: 'menu.supplier_procurement.base.srm_purchase_channel' } },
          { path: 'srm_buyer_category/list', name: 'SrmBuyerCategory', component: () => import('@/views/srm_buyer_category/index.vue'), meta: { title: '采购员负责品类', i18nKey: 'menu.supplier_procurement.base.srm_buyer_category' } },
          { path: 'srm_incoterm/list', name: 'SrmIncoterm', component: () => import('@/views/srm_incoterm/index.vue'), meta: { title: '贸易条款', i18nKey: 'menu.supplier_procurement.base.srm_incoterm' } },
          { path: 'srm_payment_term/list', name: 'SrmPaymentTerm', component: () => import('@/views/srm_payment_term/index.vue'), meta: { title: '付款条件', i18nKey: 'menu.supplier_procurement.base.srm_payment_term' } },
          { path: 'srm_cost_center/list', name: 'SrmCostCenter', component: () => import('@/views/srm_cost_center/index.vue'), meta: { title: '成本中心', i18nKey: 'menu.supplier_procurement.base.srm_cost_center' } }
        ]
      },
      {
        path: 'supplier',
        component: GroupView,
        meta: { title: '供应商准入', i18nKey: 'menu.supplier_procurement.supplier' },
        children: [
          { path: 'srm_supplier/list', name: 'SrmSupplier', component: () => import('@/views/srm_supplier/index.vue'), meta: { title: '供应商档案', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier' } },
          { path: 'srm_supplier_category/list', name: 'SrmSupplierCategory', component: () => import('@/views/srm_supplier_category/index.vue'), meta: { title: '供应商分类', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_category' } },
          { path: 'srm_supplier_qualification/list', name: 'SrmSupplierQualification', component: () => import('@/views/srm_supplier_qualification/index.vue'), meta: { title: '供应商资质', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_qualification' } },
          { path: 'srm_supplier_audit/list', name: 'SrmSupplierAudit', component: () => import('@/views/srm_supplier_audit/index.vue'), meta: { title: '供应商准入审核', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_audit' } },
          { path: 'srm_supplier_survey/list', name: 'SrmSupplierSurvey', component: () => import('@/views/srm_supplier_survey/index.vue'), meta: { title: '供应商现场考察', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_survey' } },
          { path: 'srm_supplier_contact/list', name: 'SrmSupplierContact', component: () => import('@/views/srm_supplier_contact/index.vue'), meta: { title: '供应商联系人', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_contact' } },
          { path: 'srm_supplier_bank/list', name: 'SrmSupplierBank', component: () => import('@/views/srm_supplier_bank/index.vue'), meta: { title: '供应商银行账户', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_bank' } },
          { path: 'srm_supplier_product/list', name: 'SrmSupplierProduct', component: () => import('@/views/srm_supplier_product/index.vue'), meta: { title: '供应商供货目录', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_product' } },
          { path: 'srm_supplier_capacity/list', name: 'SrmSupplierCapacity', component: () => import('@/views/srm_supplier_capacity/index.vue'), meta: { title: '供应商产能申报', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_capacity' } },
          { path: 'srm_supplier_cert/list', name: 'SrmSupplierCert', component: () => import('@/views/srm_supplier_cert/index.vue'), meta: { title: '供应商体系证书', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_cert' } },
          { path: 'srm_supplier_register/list', name: 'SrmSupplierRegister', component: () => import('@/views/srm_supplier_register/index.vue'), meta: { title: '供应商注册申请', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_register' } },
          { path: 'srm_supplier_sample/list', name: 'SrmSupplierSample', component: () => import('@/views/srm_supplier_sample/index.vue'), meta: { title: '供应商样品试用', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_sample' } },
          { path: 'srm_supplier_visit/list', name: 'SrmSupplierVisit', component: () => import('@/views/srm_supplier_visit/index.vue'), meta: { title: '供应商来访登记', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_visit' } },
          { path: 'srm_supplier_strategy/list', name: 'SrmSupplierStrategy', component: () => import('@/views/srm_supplier_strategy/index.vue'), meta: { title: '供应商战略分级', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_strategy' } },
          { path: 'srm_supplier_risk/list', name: 'SrmSupplierRisk', component: () => import('@/views/srm_supplier_risk/index.vue'), meta: { title: '供应商风险', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_risk' } },
          { path: 'srm_supplier_change/list', name: 'SrmSupplierChange', component: () => import('@/views/srm_supplier_change/index.vue'), meta: { title: '供应商信息变更', i18nKey: 'menu.supplier_procurement.supplier.srm_supplier_change' } }
        ]
      },
      {
        path: 'evaluation',
        component: GroupView,
        meta: { title: '供应商绩效评估', i18nKey: 'menu.supplier_procurement.evaluation' },
        children: [
          { path: 'srm_eval_template/list', name: 'SrmEvalTemplate', component: () => import('@/views/srm_eval_template/index.vue'), meta: { title: '评估模板', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_template' } },
          { path: 'srm_eval_indicator/list', name: 'SrmEvalIndicator', component: () => import('@/views/srm_eval_indicator/index.vue'), meta: { title: '评估指标', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_indicator' } },
          { path: 'srm_eval_plan/list', name: 'SrmEvalPlan', component: () => import('@/views/srm_eval_plan/index.vue'), meta: { title: '评估计划', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_plan' } },
          { path: 'srm_eval_score/list', name: 'SrmEvalScore', component: () => import('@/views/srm_eval_score/index.vue'), meta: { title: '评估打分明细', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_score' } },
          { path: 'srm_eval_result/list', name: 'SrmEvalResult', component: () => import('@/views/srm_eval_result/index.vue'), meta: { title: '评估结果汇总', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_result' } },
          { path: 'srm_eval_improvement/list', name: 'SrmEvalImprovement', component: () => import('@/views/srm_eval_improvement/index.vue'), meta: { title: '绩效改进计划', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_improvement' } },
          { path: 'srm_eval_appeal/list', name: 'SrmEvalAppeal', component: () => import('@/views/srm_eval_appeal/index.vue'), meta: { title: '评估申诉', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_appeal' } },
          { path: 'srm_eval_grade_rule/list', name: 'SrmEvalGradeRule', component: () => import('@/views/srm_eval_grade_rule/index.vue'), meta: { title: '评估等级规则', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_grade_rule' } },
          { path: 'srm_eval_score_adjust/list', name: 'SrmEvalScoreAdjust', component: () => import('@/views/srm_eval_score_adjust/index.vue'), meta: { title: '评估分数调整', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_score_adjust' } },
          { path: 'srm_supplier_ranking/list', name: 'SrmSupplierRanking', component: () => import('@/views/srm_supplier_ranking/index.vue'), meta: { title: '供应商排名', i18nKey: 'menu.supplier_procurement.evaluation.srm_supplier_ranking' } },
          { path: 'srm_eval_reward/list', name: 'SrmEvalReward', component: () => import('@/views/srm_eval_reward/index.vue'), meta: { title: '供应商奖惩记录', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_reward' } },
          { path: 'srm_eval_task/list', name: 'SrmEvalTask', component: () => import('@/views/srm_eval_task/index.vue'), meta: { title: '评估任务', i18nKey: 'menu.supplier_procurement.evaluation.srm_eval_task' } }
        ]
      },
      {
        path: 'demand',
        component: GroupView,
        meta: { title: '采购需求计划', i18nKey: 'menu.supplier_procurement.demand' },
        children: [
          { path: 'srm_material_requirement/list', name: 'SrmMaterialRequirement', component: () => import('@/views/srm_material_requirement/index.vue'), meta: { title: '物料需求明细', i18nKey: 'menu.supplier_procurement.demand.srm_material_requirement' } },
          { path: 'srm_demand_plan/list', name: 'SrmDemandPlan', component: () => import('@/views/srm_demand_plan/index.vue'), meta: { title: '需求计划', i18nKey: 'menu.supplier_procurement.demand.srm_demand_plan' } },
          { path: 'srm_demand_item/list', name: 'SrmDemandItem', component: () => import('@/views/srm_demand_item/index.vue'), meta: { title: '需求计划明细', i18nKey: 'menu.supplier_procurement.demand.srm_demand_item' } },
          { path: 'srm_requisition/list', name: 'SrmRequisition', component: () => import('@/views/srm_requisition/index.vue'), meta: { title: '请购单', i18nKey: 'menu.supplier_procurement.demand.srm_requisition' } },
          { path: 'srm_requisition_item/list', name: 'SrmRequisitionItem', component: () => import('@/views/srm_requisition_item/index.vue'), meta: { title: '请购明细', i18nKey: 'menu.supplier_procurement.demand.srm_requisition_item' } },
          { path: 'srm_sourcing_plan/list', name: 'SrmSourcingPlan', component: () => import('@/views/srm_sourcing_plan/index.vue'), meta: { title: '寻源计划', i18nKey: 'menu.supplier_procurement.demand.srm_sourcing_plan' } },
          { path: 'srm_budget_plan/list', name: 'SrmBudgetPlan', component: () => import('@/views/srm_budget_plan/index.vue'), meta: { title: '采购预算', i18nKey: 'menu.supplier_procurement.demand.srm_budget_plan' } },
          { path: 'srm_plan_change/list', name: 'SrmPlanChange', component: () => import('@/views/srm_plan_change/index.vue'), meta: { title: '需求计划变更', i18nKey: 'menu.supplier_procurement.demand.srm_plan_change' } },
          { path: 'srm_forecast/list', name: 'SrmForecast', component: () => import('@/views/srm_forecast/index.vue'), meta: { title: '采购预测', i18nKey: 'menu.supplier_procurement.demand.srm_forecast' } },
          { path: 'srm_subcontract_plan/list', name: 'SrmSubcontractPlan', component: () => import('@/views/srm_subcontract_plan/index.vue'), meta: { title: '委外加工计划', i18nKey: 'menu.supplier_procurement.demand.srm_subcontract_plan' } },
          { path: 'srm_urgent_purchase/list', name: 'SrmUrgentPurchase', component: () => import('@/views/srm_urgent_purchase/index.vue'), meta: { title: '紧急采购单', i18nKey: 'menu.supplier_procurement.demand.srm_urgent_purchase' } },
          { path: 'srm_demand_pool/list', name: 'SrmDemandPool', component: () => import('@/views/srm_demand_pool/index.vue'), meta: { title: '需求池', i18nKey: 'menu.supplier_procurement.demand.srm_demand_pool' } },
          { path: 'srm_stock_alert/list', name: 'SrmStockAlert', component: () => import('@/views/srm_stock_alert/index.vue'), meta: { title: '安全库存预警', i18nKey: 'menu.supplier_procurement.demand.srm_stock_alert' } },
          { path: 'srm_requisition_approval/list', name: 'SrmRequisitionApproval', component: () => import('@/views/srm_requisition_approval/index.vue'), meta: { title: '请购审批记录', i18nKey: 'menu.supplier_procurement.demand.srm_requisition_approval' } }
        ]
      },
      {
        path: 'sourcing',
        component: GroupView,
        meta: { title: '询价与比价', i18nKey: 'menu.supplier_procurement.sourcing' },
        children: [
          { path: 'srm_price_index/list', name: 'SrmPriceIndex', component: () => import('@/views/srm_price_index/index.vue'), meta: { title: '物料价格指数', i18nKey: 'menu.supplier_procurement.sourcing.srm_price_index' } },
          { path: 'srm_rfq/list', name: 'SrmRfq', component: () => import('@/views/srm_rfq/index.vue'), meta: { title: '询价单', i18nKey: 'menu.supplier_procurement.sourcing.srm_rfq' } },
          { path: 'srm_rfq_item/list', name: 'SrmRfqItem', component: () => import('@/views/srm_rfq_item/index.vue'), meta: { title: '询价明细', i18nKey: 'menu.supplier_procurement.sourcing.srm_rfq_item' } },
          { path: 'srm_award/list', name: 'SrmAward', component: () => import('@/views/srm_award/index.vue'), meta: { title: '定标结果', i18nKey: 'menu.supplier_procurement.sourcing.srm_award' } },
          { path: 'srm_rfq_clarify/list', name: 'SrmRfqClarify', component: () => import('@/views/srm_rfq_clarify/index.vue'), meta: { title: '询价澄清', i18nKey: 'menu.supplier_procurement.sourcing.srm_rfq_clarify' } },
          { path: 'srm_bargain/list', name: 'SrmBargain', component: () => import('@/views/srm_bargain/index.vue'), meta: { title: '议价谈判记录', i18nKey: 'menu.supplier_procurement.sourcing.srm_bargain' } },
          { path: 'srm_sourcing_event/list', name: 'SrmSourcingEvent', component: () => import('@/views/srm_sourcing_event/index.vue'), meta: { title: '寻源事件', i18nKey: 'menu.supplier_procurement.sourcing.srm_sourcing_event' } },
          { path: 'srm_quotation_item/list', name: 'SrmQuotationItem', component: () => import('@/views/srm_quotation_item/index.vue'), meta: { title: '报价明细', i18nKey: 'menu.supplier_procurement.sourcing.srm_quotation_item' } },
          { path: 'srm_price_comparison/list', name: 'SrmPriceComparison', component: () => import('@/views/srm_price_comparison/index.vue'), meta: { title: '比价分析', i18nKey: 'menu.supplier_procurement.sourcing.srm_price_comparison' } },
          { path: 'srm_price_history/list', name: 'SrmPriceHistory', component: () => import('@/views/srm_price_history/index.vue'), meta: { title: '历史价格库', i18nKey: 'menu.supplier_procurement.sourcing.srm_price_history' } },
          { path: 'srm_quote_round/list', name: 'SrmQuoteRound', component: () => import('@/views/srm_quote_round/index.vue'), meta: { title: '多轮报价', i18nKey: 'menu.supplier_procurement.sourcing.srm_quote_round' } },
          { path: 'srm_cost_breakdown/list', name: 'SrmCostBreakdown', component: () => import('@/views/srm_cost_breakdown/index.vue'), meta: { title: '报价成本构成', i18nKey: 'menu.supplier_procurement.sourcing.srm_cost_breakdown' } },
          { path: 'srm_rfq_supplier/list', name: 'SrmRfqSupplier', component: () => import('@/views/srm_rfq_supplier/index.vue'), meta: { title: '询价邀请', i18nKey: 'menu.supplier_procurement.sourcing.srm_rfq_supplier' } },
          { path: 'srm_quotation/list', name: 'SrmQuotation', component: () => import('@/views/srm_quotation/index.vue'), meta: { title: '供应商报价', i18nKey: 'menu.supplier_procurement.sourcing.srm_quotation' } },
          { path: 'srm_award_approval/list', name: 'SrmAwardApproval', component: () => import('@/views/srm_award_approval/index.vue'), meta: { title: '定标审批', i18nKey: 'menu.supplier_procurement.sourcing.srm_award_approval' } }
        ]
      },
      {
        path: 'tender',
        component: GroupView,
        meta: { title: '招标管理', i18nKey: 'menu.supplier_procurement.tender' },
        children: [
          { path: 'srm_tender/list', name: 'SrmTender', component: () => import('@/views/srm_tender/index.vue'), meta: { title: '招标项目', i18nKey: 'menu.supplier_procurement.tender.srm_tender' } },
          { path: 'srm_tender_bid/list', name: 'SrmTenderBid', component: () => import('@/views/srm_tender_bid/index.vue'), meta: { title: '投标开标记录', i18nKey: 'menu.supplier_procurement.tender.srm_tender_bid' } },
          { path: 'srm_tender_evaluation/list', name: 'SrmTenderEvaluation', component: () => import('@/views/srm_tender_evaluation/index.vue'), meta: { title: '评标记录', i18nKey: 'menu.supplier_procurement.tender.srm_tender_evaluation' } },
          { path: 'srm_tender_award/list', name: 'SrmTenderAward', component: () => import('@/views/srm_tender_award/index.vue'), meta: { title: '中标通知', i18nKey: 'menu.supplier_procurement.tender.srm_tender_award' } },
          { path: 'srm_tender_notice/list', name: 'SrmTenderNotice', component: () => import('@/views/srm_tender_notice/index.vue'), meta: { title: '招标公告', i18nKey: 'menu.supplier_procurement.tender.srm_tender_notice' } },
          { path: 'srm_tender_document/list', name: 'SrmTenderDocument', component: () => import('@/views/srm_tender_document/index.vue'), meta: { title: '招标文件', i18nKey: 'menu.supplier_procurement.tender.srm_tender_document' } },
          { path: 'srm_tender_deposit/list', name: 'SrmTenderDeposit', component: () => import('@/views/srm_tender_deposit/index.vue'), meta: { title: '投标保证金', i18nKey: 'menu.supplier_procurement.tender.srm_tender_deposit' } },
          { path: 'srm_tender_question/list', name: 'SrmTenderQuestion', component: () => import('@/views/srm_tender_question/index.vue'), meta: { title: '招标答疑', i18nKey: 'menu.supplier_procurement.tender.srm_tender_question' } },
          { path: 'srm_tender_expert/list', name: 'SrmTenderExpert', component: () => import('@/views/srm_tender_expert/index.vue'), meta: { title: '评标专家', i18nKey: 'menu.supplier_procurement.tender.srm_tender_expert' } },
          { path: 'srm_tender_supervise/list', name: 'SrmTenderSupervise', component: () => import('@/views/srm_tender_supervise/index.vue'), meta: { title: '招标监督记录', i18nKey: 'menu.supplier_procurement.tender.srm_tender_supervise' } },
          { path: 'srm_tender_archive/list', name: 'SrmTenderArchive', component: () => import('@/views/srm_tender_archive/index.vue'), meta: { title: '招标归档', i18nKey: 'menu.supplier_procurement.tender.srm_tender_archive' } },
          { path: 'srm_tender_supplier/list', name: 'SrmTenderSupplier', component: () => import('@/views/srm_tender_supplier/index.vue'), meta: { title: '投标报名', i18nKey: 'menu.supplier_procurement.tender.srm_tender_supplier' } },
          { path: 'srm_tender_expert_pick/list', name: 'SrmTenderExpertPick', component: () => import('@/views/srm_tender_expert_pick/index.vue'), meta: { title: '专家抽取记录', i18nKey: 'menu.supplier_procurement.tender.srm_tender_expert_pick' } }
        ]
      },
      {
        path: 'order',
        component: GroupView,
        meta: { title: '采购订单协同', i18nKey: 'menu.supplier_procurement.order' },
        children: [
          { path: 'srm_order_allocation/list', name: 'SrmOrderAllocation', component: () => import('@/views/srm_order_allocation/index.vue'), meta: { title: '订单物料分配', i18nKey: 'menu.supplier_procurement.order.srm_order_allocation' } },
          { path: 'srm_delivery_plan/list', name: 'SrmDeliveryPlan', component: () => import('@/views/srm_delivery_plan/index.vue'), meta: { title: '交货排程', i18nKey: 'menu.supplier_procurement.order.srm_delivery_plan' } },
          { path: 'srm_delivery_reminder/list', name: 'SrmDeliveryReminder', component: () => import('@/views/srm_delivery_reminder/index.vue'), meta: { title: '交期催货', i18nKey: 'menu.supplier_procurement.order.srm_delivery_reminder' } },
          { path: 'srm_shipment_packing/list', name: 'SrmShipmentPacking', component: () => import('@/views/srm_shipment_packing/index.vue'), meta: { title: '装箱清单', i18nKey: 'menu.supplier_procurement.order.srm_shipment_packing' } },
          { path: 'srm_shipment_track_event/list', name: 'SrmShipmentTrackEvent', component: () => import('@/views/srm_shipment_track_event/index.vue'), meta: { title: '物流轨迹明细', i18nKey: 'menu.supplier_procurement.order.srm_shipment_track_event' } },
          { path: 'srm_shipment_note/list', name: 'SrmShipmentNote', component: () => import('@/views/srm_shipment_note/index.vue'), meta: { title: '发货通知单', i18nKey: 'menu.supplier_procurement.order.srm_shipment_note' } },
          { path: 'srm_shipment_item/list', name: 'SrmShipmentItem', component: () => import('@/views/srm_shipment_item/index.vue'), meta: { title: '发货明细', i18nKey: 'menu.supplier_procurement.order.srm_shipment_item' } },
          { path: 'srm_purchase_order/list', name: 'SrmPurchaseOrder', component: () => import('@/views/srm_purchase_order/index.vue'), meta: { title: '采购订单', i18nKey: 'menu.supplier_procurement.order.srm_purchase_order' } },
          { path: 'srm_order_item/list', name: 'SrmOrderItem', component: () => import('@/views/srm_order_item/index.vue'), meta: { title: '订单明细', i18nKey: 'menu.supplier_procurement.order.srm_order_item' } },
          { path: 'srm_order_change/list', name: 'SrmOrderChange', component: () => import('@/views/srm_order_change/index.vue'), meta: { title: '订单变更记录', i18nKey: 'menu.supplier_procurement.order.srm_order_change' } },
          { path: 'srm_order_approval/list', name: 'SrmOrderApproval', component: () => import('@/views/srm_order_approval/index.vue'), meta: { title: '订单审批', i18nKey: 'menu.supplier_procurement.order.srm_order_approval' } },
          { path: 'srm_order_price_adjust/list', name: 'SrmOrderPriceAdjust', component: () => import('@/views/srm_order_price_adjust/index.vue'), meta: { title: '订单价格调整', i18nKey: 'menu.supplier_procurement.order.srm_order_price_adjust' } },
          { path: 'srm_blanket_release/list', name: 'SrmBlanketRelease', component: () => import('@/views/srm_blanket_release/index.vue'), meta: { title: '一揽子订单释放', i18nKey: 'menu.supplier_procurement.order.srm_blanket_release' } },
          { path: 'srm_order_print/list', name: 'SrmOrderPrint', component: () => import('@/views/srm_order_print/index.vue'), meta: { title: '订单打印记录', i18nKey: 'menu.supplier_procurement.order.srm_order_print' } },
          { path: 'srm_order_accept_confirm/list', name: 'SrmOrderAcceptConfirm', component: () => import('@/views/srm_order_accept_confirm/index.vue'), meta: { title: '订单接收确认', i18nKey: 'menu.supplier_procurement.order.srm_order_accept_confirm' } },
          { path: 'srm_logistics_track/list', name: 'SrmLogisticsTrack', component: () => import('@/views/srm_logistics_track/index.vue'), meta: { title: '物流跟踪', i18nKey: 'menu.supplier_procurement.order.srm_logistics_track' } }
        ]
      },
      {
        path: 'receiving',
        component: GroupView,
        meta: { title: '到货收货与质检', i18nKey: 'menu.supplier_procurement.receiving' },
        children: [
          { path: 'srm_inspection/list', name: 'SrmInspection', component: () => import('@/views/srm_inspection/index.vue'), meta: { title: '来料检验单', i18nKey: 'menu.supplier_procurement.receiving.srm_inspection' } },
          { path: 'srm_inspection_item/list', name: 'SrmInspectionItem', component: () => import('@/views/srm_inspection_item/index.vue'), meta: { title: '检验项目明细', i18nKey: 'menu.supplier_procurement.receiving.srm_inspection_item' } },
          { path: 'srm_defect_handling/list', name: 'SrmDefectHandling', component: () => import('@/views/srm_defect_handling/index.vue'), meta: { title: '不合格处置单', i18nKey: 'menu.supplier_procurement.receiving.srm_defect_handling' } },
          { path: 'srm_inspection_standard/list', name: 'SrmInspectionStandard', component: () => import('@/views/srm_inspection_standard/index.vue'), meta: { title: '检验标准', i18nKey: 'menu.supplier_procurement.receiving.srm_inspection_standard' } },
          { path: 'srm_inspection_sample/list', name: 'SrmInspectionSample', component: () => import('@/views/srm_inspection_sample/index.vue'), meta: { title: '抽样记录', i18nKey: 'menu.supplier_procurement.receiving.srm_inspection_sample' } },
          { path: 'srm_inspection_equipment/list', name: 'SrmInspectionEquipment', component: () => import('@/views/srm_inspection_equipment/index.vue'), meta: { title: '检测设备', i18nKey: 'menu.supplier_procurement.receiving.srm_inspection_equipment' } },
          { path: 'srm_quarantine/list', name: 'SrmQuarantine', component: () => import('@/views/srm_quarantine/index.vue'), meta: { title: '隔离处置', i18nKey: 'menu.supplier_procurement.receiving.srm_quarantine' } },
          { path: 'srm_return_order/list', name: 'SrmReturnOrder', component: () => import('@/views/srm_return_order/index.vue'), meta: { title: '退货单', i18nKey: 'menu.supplier_procurement.receiving.srm_return_order' } },
          { path: 'srm_arrival_notice/list', name: 'SrmArrivalNotice', component: () => import('@/views/srm_arrival_notice/index.vue'), meta: { title: '到货通知', i18nKey: 'menu.supplier_procurement.receiving.srm_arrival_notice' } },
          { path: 'srm_receipt/list', name: 'SrmReceipt', component: () => import('@/views/srm_receipt/index.vue'), meta: { title: '收货单', i18nKey: 'menu.supplier_procurement.receiving.srm_receipt' } },
          { path: 'srm_receipt_item/list', name: 'SrmReceiptItem', component: () => import('@/views/srm_receipt_item/index.vue'), meta: { title: '收货明细', i18nKey: 'menu.supplier_procurement.receiving.srm_receipt_item' } },
          { path: 'srm_receipt_shelf/list', name: 'SrmReceiptShelf', component: () => import('@/views/srm_receipt_shelf/index.vue'), meta: { title: '上架入库记录', i18nKey: 'menu.supplier_procurement.receiving.srm_receipt_shelf' } },
          { path: 'srm_receipt_dispute/list', name: 'SrmReceiptDispute', component: () => import('@/views/srm_receipt_dispute/index.vue'), meta: { title: '收货差异', i18nKey: 'menu.supplier_procurement.receiving.srm_receipt_dispute' } }
        ]
      },
      {
        path: 'quality',
        component: GroupView,
        meta: { title: '供应商质量协同', i18nKey: 'menu.supplier_procurement.quality' },
        children: [
          { path: 'srm_quality_issue/list', name: 'SrmQualityIssue', component: () => import('@/views/srm_quality_issue/index.vue'), meta: { title: '质量问题登记', i18nKey: 'menu.supplier_procurement.quality.srm_quality_issue' } },
          { path: 'srm_corrective_action/list', name: 'SrmCorrectiveAction', component: () => import('@/views/srm_corrective_action/index.vue'), meta: { title: '纠正措施单', i18nKey: 'menu.supplier_procurement.quality.srm_corrective_action' } },
          { path: 'srm_quality_claim/list', name: 'SrmQualityClaim', component: () => import('@/views/srm_quality_claim/index.vue'), meta: { title: '质量索赔单', i18nKey: 'menu.supplier_procurement.quality.srm_quality_claim' } },
          { path: 'srm_quality_audit_item/list', name: 'SrmQualityAuditItem', component: () => import('@/views/srm_quality_audit_item/index.vue'), meta: { title: '质量审核不符合项', i18nKey: 'menu.supplier_procurement.quality.srm_quality_audit_item' } },
          { path: 'srm_quality_claim_item/list', name: 'SrmQualityClaimItem', component: () => import('@/views/srm_quality_claim_item/index.vue'), meta: { title: '索赔明细', i18nKey: 'menu.supplier_procurement.quality.srm_quality_claim_item' } },
          { path: 'srm_quality_meeting/list', name: 'SrmQualityMeeting', component: () => import('@/views/srm_quality_meeting/index.vue'), meta: { title: '质量例会', i18nKey: 'menu.supplier_procurement.quality.srm_quality_meeting' } },
          { path: 'srm_quality_trace/list', name: 'SrmQualityTrace', component: () => import('@/views/srm_quality_trace/index.vue'), meta: { title: '质量追溯', i18nKey: 'menu.supplier_procurement.quality.srm_quality_trace' } },
          { path: 'srm_quality_notice/list', name: 'SrmQualityNotice', component: () => import('@/views/srm_quality_notice/index.vue'), meta: { title: '质量通报', i18nKey: 'menu.supplier_procurement.quality.srm_quality_notice' } },
          { path: 'srm_quality_audit/list', name: 'SrmQualityAudit', component: () => import('@/views/srm_quality_audit/index.vue'), meta: { title: '供应商质量审核', i18nKey: 'menu.supplier_procurement.quality.srm_quality_audit' } },
          { path: 'srm_quality_report/list', name: 'SrmQualityReport', component: () => import('@/views/srm_quality_report/index.vue'), meta: { title: '供应商质量月报', i18nKey: 'menu.supplier_procurement.quality.srm_quality_report' } },
          { path: 'srm_supplier_score_rule/list', name: 'SrmSupplierScoreRule', component: () => import('@/views/srm_supplier_score_rule/index.vue'), meta: { title: '质量评分规则', i18nKey: 'menu.supplier_procurement.quality.srm_supplier_score_rule' } },
          { path: 'srm_quality_training/list', name: 'SrmQualityTraining', component: () => import('@/views/srm_quality_training/index.vue'), meta: { title: '供应商质量培训', i18nKey: 'menu.supplier_procurement.quality.srm_quality_training' } }
        ]
      },
      {
        path: 'contract',
        component: GroupView,
        meta: { title: '采购合同管理', i18nKey: 'menu.supplier_procurement.contract' },
        children: [
          { path: 'srm_contract/list', name: 'SrmContract', component: () => import('@/views/srm_contract/index.vue'), meta: { title: '采购合同', i18nKey: 'menu.supplier_procurement.contract.srm_contract' } },
          { path: 'srm_contract_item/list', name: 'SrmContractItem', component: () => import('@/views/srm_contract_item/index.vue'), meta: { title: '合同明细', i18nKey: 'menu.supplier_procurement.contract.srm_contract_item' } },
          { path: 'srm_contract_change/list', name: 'SrmContractChange', component: () => import('@/views/srm_contract_change/index.vue'), meta: { title: '合同变更', i18nKey: 'menu.supplier_procurement.contract.srm_contract_change' } },
          { path: 'srm_contract_performance/list', name: 'SrmContractPerformance', component: () => import('@/views/srm_contract_performance/index.vue'), meta: { title: '合同履约评价', i18nKey: 'menu.supplier_procurement.contract.srm_contract_performance' } },
          { path: 'srm_framework_agreement/list', name: 'SrmFrameworkAgreement', component: () => import('@/views/srm_framework_agreement/index.vue'), meta: { title: '框架协议', i18nKey: 'menu.supplier_procurement.contract.srm_framework_agreement' } },
          { path: 'srm_contract_archive/list', name: 'SrmContractArchive', component: () => import('@/views/srm_contract_archive/index.vue'), meta: { title: '合同归档', i18nKey: 'menu.supplier_procurement.contract.srm_contract_archive' } },
          { path: 'srm_contract_template/list', name: 'SrmContractTemplate', component: () => import('@/views/srm_contract_template/index.vue'), meta: { title: '合同模板', i18nKey: 'menu.supplier_procurement.contract.srm_contract_template' } },
          { path: 'srm_contract_remind/list', name: 'SrmContractRemind', component: () => import('@/views/srm_contract_remind/index.vue'), meta: { title: '合同到期提醒', i18nKey: 'menu.supplier_procurement.contract.srm_contract_remind' } },
          { path: 'srm_contract_guarantee/list', name: 'SrmContractGuarantee', component: () => import('@/views/srm_contract_guarantee/index.vue'), meta: { title: '履约担保', i18nKey: 'menu.supplier_procurement.contract.srm_contract_guarantee' } },
          { path: 'srm_contract_term/list', name: 'SrmContractTerm', component: () => import('@/views/srm_contract_term/index.vue'), meta: { title: '合同条款', i18nKey: 'menu.supplier_procurement.contract.srm_contract_term' } },
          { path: 'srm_contract_supplement/list', name: 'SrmContractSupplement', component: () => import('@/views/srm_contract_supplement/index.vue'), meta: { title: '合同补充协议', i18nKey: 'menu.supplier_procurement.contract.srm_contract_supplement' } },
          { path: 'srm_contract_payment_plan/list', name: 'SrmContractPaymentPlan', component: () => import('@/views/srm_contract_payment_plan/index.vue'), meta: { title: '合同付款计划', i18nKey: 'menu.supplier_procurement.contract.srm_contract_payment_plan' } },
          { path: 'srm_agreement_price/list', name: 'SrmAgreementPrice', component: () => import('@/views/srm_agreement_price/index.vue'), meta: { title: '框架协议价格', i18nKey: 'menu.supplier_procurement.contract.srm_agreement_price' } },
          { path: 'srm_contract_approval/list', name: 'SrmContractApproval', component: () => import('@/views/srm_contract_approval/index.vue'), meta: { title: '合同审批', i18nKey: 'menu.supplier_procurement.contract.srm_contract_approval' } }
        ]
      },
      {
        path: 'finance',
        component: GroupView,
        meta: { title: '财务结算对账', i18nKey: 'menu.supplier_procurement.finance' },
        children: [
          { path: 'srm_payment_batch/list', name: 'SrmPaymentBatch', component: () => import('@/views/srm_payment_batch/index.vue'), meta: { title: '付款批次', i18nKey: 'menu.supplier_procurement.finance.srm_payment_batch' } },
          { path: 'srm_invoice/list', name: 'SrmInvoice', component: () => import('@/views/srm_invoice/index.vue'), meta: { title: '采购发票', i18nKey: 'menu.supplier_procurement.finance.srm_invoice' } },
          { path: 'srm_invoice_item/list', name: 'SrmInvoiceItem', component: () => import('@/views/srm_invoice_item/index.vue'), meta: { title: '发票明细', i18nKey: 'menu.supplier_procurement.finance.srm_invoice_item' } },
          { path: 'srm_account_payable/list', name: 'SrmAccountPayable', component: () => import('@/views/srm_account_payable/index.vue'), meta: { title: '应付账款台账', i18nKey: 'menu.supplier_procurement.finance.srm_account_payable' } },
          { path: 'srm_deduction/list', name: 'SrmDeduction', component: () => import('@/views/srm_deduction/index.vue'), meta: { title: '扣款单', i18nKey: 'menu.supplier_procurement.finance.srm_deduction' } },
          { path: 'srm_invoice_verify/list', name: 'SrmInvoiceVerify', component: () => import('@/views/srm_invoice_verify/index.vue'), meta: { title: '发票认证', i18nKey: 'menu.supplier_procurement.finance.srm_invoice_verify' } },
          { path: 'srm_reconciliation_diff/list', name: 'SrmReconciliationDiff', component: () => import('@/views/srm_reconciliation_diff/index.vue'), meta: { title: '对账差异处理', i18nKey: 'menu.supplier_procurement.finance.srm_reconciliation_diff' } },
          { path: 'srm_bank_account/list', name: 'SrmBankAccount', component: () => import('@/views/srm_bank_account/index.vue'), meta: { title: '采购方付款账户', i18nKey: 'menu.supplier_procurement.finance.srm_bank_account' } },
          { path: 'srm_payment/list', name: 'SrmPayment', component: () => import('@/views/srm_payment/index.vue'), meta: { title: '付款申请', i18nKey: 'menu.supplier_procurement.finance.srm_payment' } },
          { path: 'srm_settlement_item/list', name: 'SrmSettlementItem', component: () => import('@/views/srm_settlement_item/index.vue'), meta: { title: '对账明细', i18nKey: 'menu.supplier_procurement.finance.srm_settlement_item' } },
          { path: 'srm_prepayment/list', name: 'SrmPrepayment', component: () => import('@/views/srm_prepayment/index.vue'), meta: { title: '预付款', i18nKey: 'menu.supplier_procurement.finance.srm_prepayment' } },
          { path: 'srm_settlement/list', name: 'SrmSettlement', component: () => import('@/views/srm_settlement/index.vue'), meta: { title: '供应商对账单', i18nKey: 'menu.supplier_procurement.finance.srm_settlement' } },
          { path: 'srm_supplier_balance/list', name: 'SrmSupplierBalance', component: () => import('@/views/srm_supplier_balance/index.vue'), meta: { title: '供应商往来余额', i18nKey: 'menu.supplier_procurement.finance.srm_supplier_balance' } },
          { path: 'srm_payment_approval/list', name: 'SrmPaymentApproval', component: () => import('@/views/srm_payment_approval/index.vue'), meta: { title: '付款审批', i18nKey: 'menu.supplier_procurement.finance.srm_payment_approval' } }
        ]
      },
      {
        path: 'portal',
        component: GroupView,
        meta: { title: '供应商门户协同', i18nKey: 'menu.supplier_procurement.portal' },
        children: [
          { path: 'srm_portal_account/list', name: 'SrmPortalAccount', component: () => import('@/views/srm_portal_account/index.vue'), meta: { title: '门户账号', i18nKey: 'menu.supplier_procurement.portal.srm_portal_account' } },
          { path: 'srm_collab_message/list', name: 'SrmCollabMessage', component: () => import('@/views/srm_collab_message/index.vue'), meta: { title: '协同消息', i18nKey: 'menu.supplier_procurement.portal.srm_collab_message' } },
          { path: 'srm_delivery_commitment/list', name: 'SrmDeliveryCommitment', component: () => import('@/views/srm_delivery_commitment/index.vue'), meta: { title: '交货承诺', i18nKey: 'menu.supplier_procurement.portal.srm_delivery_commitment' } },
          { path: 'srm_portal_announcement/list', name: 'SrmPortalAnnouncement', component: () => import('@/views/srm_portal_announcement/index.vue'), meta: { title: '门户公告', i18nKey: 'menu.supplier_procurement.portal.srm_portal_announcement' } },
          { path: 'srm_portal_questionnaire/list', name: 'SrmPortalQuestionnaire', component: () => import('@/views/srm_portal_questionnaire/index.vue'), meta: { title: '满意度问卷', i18nKey: 'menu.supplier_procurement.portal.srm_portal_questionnaire' } },
          { path: 'srm_portal_questionnaire_item/list', name: 'SrmPortalQuestionnaireItem', component: () => import('@/views/srm_portal_questionnaire_item/index.vue'), meta: { title: '问卷题目', i18nKey: 'menu.supplier_procurement.portal.srm_portal_questionnaire_item' } },
          { path: 'srm_portal_survey_answer/list', name: 'SrmPortalSurveyAnswer', component: () => import('@/views/srm_portal_survey_answer/index.vue'), meta: { title: '问卷答卷', i18nKey: 'menu.supplier_procurement.portal.srm_portal_survey_answer' } },
          { path: 'srm_collab_reminder/list', name: 'SrmCollabReminder', component: () => import('@/views/srm_collab_reminder/index.vue'), meta: { title: '协同催办', i18nKey: 'menu.supplier_procurement.portal.srm_collab_reminder' } },
          { path: 'srm_portal_feedback/list', name: 'SrmPortalFeedback', component: () => import('@/views/srm_portal_feedback/index.vue'), meta: { title: '供应商反馈', i18nKey: 'menu.supplier_procurement.portal.srm_portal_feedback' } },
          { path: 'srm_supplier_satisfaction/list', name: 'SrmSupplierSatisfaction', component: () => import('@/views/srm_supplier_satisfaction/index.vue'), meta: { title: '供应商满意度', i18nKey: 'menu.supplier_procurement.portal.srm_supplier_satisfaction' } },
          { path: 'srm_portal_task/list', name: 'SrmPortalTask', component: () => import('@/views/srm_portal_task/index.vue'), meta: { title: '供应商待办', i18nKey: 'menu.supplier_procurement.portal.srm_portal_task' } },
          { path: 'srm_portal_login_log/list', name: 'SrmPortalLoginLog', component: () => import('@/views/srm_portal_login_log/index.vue'), meta: { title: '门户登录日志', i18nKey: 'menu.supplier_procurement.portal.srm_portal_login_log' } }
        ]
      },
      {
        path: 'compliance',
        component: GroupView,
        meta: { title: '采购合规与风险', i18nKey: 'menu.supplier_procurement.compliance' },
        children: [
          { path: 'srm_compliance_policy/list', name: 'SrmCompliancePolicy', component: () => import('@/views/srm_compliance_policy/index.vue'), meta: { title: '采购合规制度', i18nKey: 'menu.supplier_procurement.compliance.srm_compliance_policy' } },
          { path: 'srm_compliance_check/list', name: 'SrmComplianceCheck', component: () => import('@/views/srm_compliance_check/index.vue'), meta: { title: '合规检查', i18nKey: 'menu.supplier_procurement.compliance.srm_compliance_check' } },
          { path: 'srm_compliance_issue/list', name: 'SrmComplianceIssue', component: () => import('@/views/srm_compliance_issue/index.vue'), meta: { title: '合规问题整改', i18nKey: 'menu.supplier_procurement.compliance.srm_compliance_issue' } },
          { path: 'srm_risk_register/list', name: 'SrmRiskRegister', component: () => import('@/views/srm_risk_register/index.vue'), meta: { title: '采购风险登记册', i18nKey: 'menu.supplier_procurement.compliance.srm_risk_register' } },
          { path: 'srm_risk_alert/list', name: 'SrmRiskAlert', component: () => import('@/views/srm_risk_alert/index.vue'), meta: { title: '风险预警', i18nKey: 'menu.supplier_procurement.compliance.srm_risk_alert' } },
          { path: 'srm_risk_event/list', name: 'SrmRiskEvent', component: () => import('@/views/srm_risk_event/index.vue'), meta: { title: '风险事件登记', i18nKey: 'menu.supplier_procurement.compliance.srm_risk_event' } },
          { path: 'srm_conflict_interest/list', name: 'SrmConflictInterest', component: () => import('@/views/srm_conflict_interest/index.vue'), meta: { title: '利益冲突申报', i18nKey: 'menu.supplier_procurement.compliance.srm_conflict_interest' } },
          { path: 'srm_internal_audit/list', name: 'SrmInternalAudit', component: () => import('@/views/srm_internal_audit/index.vue'), meta: { title: '采购内部审计', i18nKey: 'menu.supplier_procurement.compliance.srm_internal_audit' } },
          { path: 'srm_complaint_report/list', name: 'SrmComplaintReport', component: () => import('@/views/srm_complaint_report/index.vue'), meta: { title: '采购举报投诉', i18nKey: 'menu.supplier_procurement.compliance.srm_complaint_report' } },
          { path: 'srm_supplier_avoid/list', name: 'SrmSupplierAvoid', component: () => import('@/views/srm_supplier_avoid/index.vue'), meta: { title: '供应商回避名单', i18nKey: 'menu.supplier_procurement.compliance.srm_supplier_avoid' } }
        ]
      },
      {
        path: 'analysis',
        component: GroupView,
        meta: { title: '采购分析与报表', i18nKey: 'menu.supplier_procurement.analysis' },
        children: [
          { path: 'srm_kpi_snapshot/list', name: 'SrmKpiSnapshot', component: () => import('@/views/srm_kpi_snapshot/index.vue'), meta: { title: '采购KPI快照', i18nKey: 'menu.supplier_procurement.analysis.srm_kpi_snapshot' } },
          { path: 'srm_spend_analysis/list', name: 'SrmSpendAnalysis', component: () => import('@/views/srm_spend_analysis/index.vue'), meta: { title: '采购支出分析', i18nKey: 'menu.supplier_procurement.analysis.srm_spend_analysis' } },
          { path: 'srm_saving_analysis/list', name: 'SrmSavingAnalysis', component: () => import('@/views/srm_saving_analysis/index.vue'), meta: { title: '采购降本分析', i18nKey: 'menu.supplier_procurement.analysis.srm_saving_analysis' } },
          { path: 'srm_delivery_analysis/list', name: 'SrmDeliveryAnalysis', component: () => import('@/views/srm_delivery_analysis/index.vue'), meta: { title: '交付达成分析', i18nKey: 'menu.supplier_procurement.analysis.srm_delivery_analysis' } },
          { path: 'srm_quality_analysis/list', name: 'SrmQualityAnalysis', component: () => import('@/views/srm_quality_analysis/index.vue'), meta: { title: '采购质量分析', i18nKey: 'menu.supplier_procurement.analysis.srm_quality_analysis' } },
          { path: 'srm_lead_time_analysis/list', name: 'SrmLeadTimeAnalysis', component: () => import('@/views/srm_lead_time_analysis/index.vue'), meta: { title: '采购周期分析', i18nKey: 'menu.supplier_procurement.analysis.srm_lead_time_analysis' } },
          { path: 'srm_report_config/list', name: 'SrmReportConfig', component: () => import('@/views/srm_report_config/index.vue'), meta: { title: '报表配置', i18nKey: 'menu.supplier_procurement.analysis.srm_report_config' } },
          { path: 'srm_price_trend/list', name: 'SrmPriceTrend', component: () => import('@/views/srm_price_trend/index.vue'), meta: { title: '采购价格走势', i18nKey: 'menu.supplier_procurement.analysis.srm_price_trend' } },
          { path: 'srm_supplier_rank_snapshot/list', name: 'SrmSupplierRankSnapshot', component: () => import('@/views/srm_supplier_rank_snapshot/index.vue'), meta: { title: '供应商排名快照', i18nKey: 'menu.supplier_procurement.analysis.srm_supplier_rank_snapshot' } },
          { path: 'srm_stock_analysis/list', name: 'SrmStockAnalysis', component: () => import('@/views/srm_stock_analysis/index.vue'), meta: { title: '库存周转分析', i18nKey: 'menu.supplier_procurement.analysis.srm_stock_analysis' } }
        ]
      }
    ]
  }
]
