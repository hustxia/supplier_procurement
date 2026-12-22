import request, { toPageData } from '@/utils/request'

// 采购价格走势接口：srm_price_trend（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPriceTrendList(params) {
  return request({
    url: '/api/demo/srm_price_trend/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPriceTrend(params) {
  return request({
    url: '/api/demo/srm_price_trend/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPriceTrendDetail(id) {
  return request({
    url: `/api/demo/srm_price_trend/${id}`,
    method: 'get'
  })
}
export function createSrmPriceTrend(data) {
  return request({
    url: '/api/demo/srm_price_trend',
    method: 'post',
    data
  })
}
export function updateSrmPriceTrend(id, data) {
  return request({
    url: '/api/demo/srm_price_trend',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPriceTrend(id) {
  return request({
    url: `/api/demo/srm_price_trend/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====