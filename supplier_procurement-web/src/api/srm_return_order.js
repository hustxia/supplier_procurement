import request, { toPageData } from '@/utils/request'

// 退货单接口：srm_return_order（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmReturnOrderList(params) {
  return request({
    url: '/api/demo/srm_return_order/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmReturnOrder(params) {
  return request({
    url: '/api/demo/srm_return_order/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmReturnOrderDetail(id) {
  return request({
    url: `/api/demo/srm_return_order/${id}`,
    method: 'get'
  })
}
export function createSrmReturnOrder(data) {
  return request({
    url: '/api/demo/srm_return_order',
    method: 'post',
    data
  })
}
export function updateSrmReturnOrder(id, data) {
  return request({
    url: '/api/demo/srm_return_order',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmReturnOrder(id) {
  return request({
    url: `/api/demo/srm_return_order/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====