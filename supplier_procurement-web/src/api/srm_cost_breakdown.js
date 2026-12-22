import request, { toPageData } from '@/utils/request'

// 报价成本构成接口：srm_cost_breakdown（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmCostBreakdownList(params) {
  return request({
    url: '/api/demo/srm_cost_breakdown/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmCostBreakdown(params) {
  return request({
    url: '/api/demo/srm_cost_breakdown/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmCostBreakdownDetail(id) {
  return request({
    url: `/api/demo/srm_cost_breakdown/${id}`,
    method: 'get'
  })
}
export function createSrmCostBreakdown(data) {
  return request({
    url: '/api/demo/srm_cost_breakdown',
    method: 'post',
    data
  })
}
export function updateSrmCostBreakdown(id, data) {
  return request({
    url: '/api/demo/srm_cost_breakdown',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmCostBreakdown(id) {
  return request({
    url: `/api/demo/srm_cost_breakdown/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====