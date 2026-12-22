import request, { toPageData } from '@/utils/request'

// 评估计划接口：srm_eval_plan（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmEvalPlanList(params) {
  return request({
    url: '/api/demo/srm_eval_plan/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getSrmEvalPlanOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/srm_eval_plan/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportSrmEvalPlan(params) {
  return request({
    url: '/api/demo/srm_eval_plan/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmEvalPlanDetail(id) {
  return request({
    url: `/api/demo/srm_eval_plan/${id}`,
    method: 'get'
  })
}
export function createSrmEvalPlan(data) {
  return request({
    url: '/api/demo/srm_eval_plan',
    method: 'post',
    data
  })
}
export function updateSrmEvalPlan(id, data) {
  return request({
    url: '/api/demo/srm_eval_plan',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmEvalPlan(id) {
  return request({
    url: `/api/demo/srm_eval_plan/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====