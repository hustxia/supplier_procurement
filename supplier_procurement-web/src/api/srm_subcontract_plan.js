import request, { toPageData } from '@/utils/request'

// 委外加工计划接口：srm_subcontract_plan（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSubcontractPlanList(params) {
  return request({
    url: '/api/demo/srm_subcontract_plan/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSubcontractPlan(params) {
  return request({
    url: '/api/demo/srm_subcontract_plan/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSubcontractPlanDetail(id) {
  return request({
    url: `/api/demo/srm_subcontract_plan/${id}`,
    method: 'get'
  })
}
export function createSrmSubcontractPlan(data) {
  return request({
    url: '/api/demo/srm_subcontract_plan',
    method: 'post',
    data
  })
}
export function updateSrmSubcontractPlan(id, data) {
  return request({
    url: '/api/demo/srm_subcontract_plan',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSubcontractPlan(id) {
  return request({
    url: `/api/demo/srm_subcontract_plan/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====