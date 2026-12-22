import request, { toPageData } from '@/utils/request'

// 采购员负责品类接口：srm_buyer_category（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmBuyerCategoryList(params) {
  return request({
    url: '/api/demo/srm_buyer_category/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmBuyerCategory(params) {
  return request({
    url: '/api/demo/srm_buyer_category/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmBuyerCategoryDetail(id) {
  return request({
    url: `/api/demo/srm_buyer_category/${id}`,
    method: 'get'
  })
}
export function createSrmBuyerCategory(data) {
  return request({
    url: '/api/demo/srm_buyer_category',
    method: 'post',
    data
  })
}
export function updateSrmBuyerCategory(id, data) {
  return request({
    url: '/api/demo/srm_buyer_category',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmBuyerCategory(id) {
  return request({
    url: `/api/demo/srm_buyer_category/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====