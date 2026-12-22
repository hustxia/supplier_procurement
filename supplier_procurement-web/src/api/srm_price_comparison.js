import request, { toPageData } from '@/utils/request'

// 比价分析接口：srm_price_comparison（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPriceComparisonList(params) {
  return request({
    url: '/api/demo/srm_price_comparison/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPriceComparison(params) {
  return request({
    url: '/api/demo/srm_price_comparison/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPriceComparisonDetail(id) {
  return request({
    url: `/api/demo/srm_price_comparison/${id}`,
    method: 'get'
  })
}
export function createSrmPriceComparison(data) {
  return request({
    url: '/api/demo/srm_price_comparison',
    method: 'post',
    data
  })
}
export function updateSrmPriceComparison(id, data) {
  return request({
    url: '/api/demo/srm_price_comparison',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPriceComparison(id) {
  return request({
    url: `/api/demo/srm_price_comparison/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====