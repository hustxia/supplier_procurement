import request, { toPageData } from '@/utils/request'

// 物料价格历史接口：srm_material_price_history（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmMaterialPriceHistoryList(params) {
  return request({
    url: '/api/demo/srm_material_price_history/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmMaterialPriceHistory(params) {
  return request({
    url: '/api/demo/srm_material_price_history/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmMaterialPriceHistoryDetail(id) {
  return request({
    url: `/api/demo/srm_material_price_history/${id}`,
    method: 'get'
  })
}
export function createSrmMaterialPriceHistory(data) {
  return request({
    url: '/api/demo/srm_material_price_history',
    method: 'post',
    data
  })
}
export function updateSrmMaterialPriceHistory(id, data) {
  return request({
    url: '/api/demo/srm_material_price_history',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmMaterialPriceHistory(id) {
  return request({
    url: `/api/demo/srm_material_price_history/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====