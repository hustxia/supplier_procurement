import request, { toPageData } from '@/utils/request'

// 历史价格库接口：srm_price_history（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPriceHistoryList(params) {
  return request({
    url: '/api/demo/srm_price_history/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPriceHistory(params) {
  return request({
    url: '/api/demo/srm_price_history/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPriceHistoryDetail(id) {
  return request({
    url: `/api/demo/srm_price_history/${id}`,
    method: 'get'
  })
}
export function createSrmPriceHistory(data) {
  return request({
    url: '/api/demo/srm_price_history',
    method: 'post',
    data
  })
}
export function updateSrmPriceHistory(id, data) {
  return request({
    url: '/api/demo/srm_price_history',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPriceHistory(id) {
  return request({
    url: `/api/demo/srm_price_history/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====