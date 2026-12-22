import request, { toPageData } from '@/utils/request'

// 紧急采购单接口：srm_urgent_purchase（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmUrgentPurchaseList(params) {
  return request({
    url: '/api/demo/srm_urgent_purchase/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmUrgentPurchase(params) {
  return request({
    url: '/api/demo/srm_urgent_purchase/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmUrgentPurchaseDetail(id) {
  return request({
    url: `/api/demo/srm_urgent_purchase/${id}`,
    method: 'get'
  })
}
export function createSrmUrgentPurchase(data) {
  return request({
    url: '/api/demo/srm_urgent_purchase',
    method: 'post',
    data
  })
}
export function updateSrmUrgentPurchase(id, data) {
  return request({
    url: '/api/demo/srm_urgent_purchase',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmUrgentPurchase(id) {
  return request({
    url: `/api/demo/srm_urgent_purchase/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====