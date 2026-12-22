import request, { toPageData } from '@/utils/request'

// 采购订单接口：srm_purchase_order（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPurchaseOrderList(params) {
  return request({
    url: '/api/demo/srm_purchase_order/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPurchaseOrder(params) {
  return request({
    url: '/api/demo/srm_purchase_order/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPurchaseOrderDetail(id) {
  return request({
    url: `/api/demo/srm_purchase_order/${id}`,
    method: 'get'
  })
}
export function createSrmPurchaseOrder(data) {
  return request({
    url: '/api/demo/srm_purchase_order',
    method: 'post',
    data
  })
}
export function updateSrmPurchaseOrder(id, data) {
  return request({
    url: '/api/demo/srm_purchase_order',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPurchaseOrder(id) {
  return request({
    url: `/api/demo/srm_purchase_order/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====