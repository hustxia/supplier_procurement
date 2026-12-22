import request, { toPageData } from '@/utils/request'

// 合同付款计划接口：srm_contract_payment_plan（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractPaymentPlanList(params) {
  return request({
    url: '/api/demo/srm_contract_payment_plan/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractPaymentPlan(params) {
  return request({
    url: '/api/demo/srm_contract_payment_plan/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractPaymentPlanDetail(id) {
  return request({
    url: `/api/demo/srm_contract_payment_plan/${id}`,
    method: 'get'
  })
}
export function createSrmContractPaymentPlan(data) {
  return request({
    url: '/api/demo/srm_contract_payment_plan',
    method: 'post',
    data
  })
}
export function updateSrmContractPaymentPlan(id, data) {
  return request({
    url: '/api/demo/srm_contract_payment_plan',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractPaymentPlan(id) {
  return request({
    url: `/api/demo/srm_contract_payment_plan/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====