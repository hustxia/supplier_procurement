import request, { toPageData } from '@/utils/request'

// 物料价格指数接口：srm_price_index（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPriceIndexList(params) {
  return request({
    url: '/api/demo/srm_price_index/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPriceIndex(params) {
  return request({
    url: '/api/demo/srm_price_index/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPriceIndexDetail(id) {
  return request({
    url: `/api/demo/srm_price_index/${id}`,
    method: 'get'
  })
}
export function createSrmPriceIndex(data) {
  return request({
    url: '/api/demo/srm_price_index',
    method: 'post',
    data
  })
}
export function updateSrmPriceIndex(id, data) {
  return request({
    url: '/api/demo/srm_price_index',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPriceIndex(id) {
  return request({
    url: `/api/demo/srm_price_index/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====