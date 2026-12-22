import request, { toPageData } from '@/utils/request'

// 需求计划变更接口：srm_plan_change（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPlanChangeList(params) {
  return request({
    url: '/api/demo/srm_plan_change/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPlanChange(params) {
  return request({
    url: '/api/demo/srm_plan_change/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPlanChangeDetail(id) {
  return request({
    url: `/api/demo/srm_plan_change/${id}`,
    method: 'get'
  })
}
export function createSrmPlanChange(data) {
  return request({
    url: '/api/demo/srm_plan_change',
    method: 'post',
    data
  })
}
export function updateSrmPlanChange(id, data) {
  return request({
    url: '/api/demo/srm_plan_change',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPlanChange(id) {
  return request({
    url: `/api/demo/srm_plan_change/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====