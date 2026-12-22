import request, { toPageData } from '@/utils/request'

// 订单接收确认接口：srm_order_accept_confirm（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmOrderAcceptConfirmList(params) {
  return request({
    url: '/api/demo/srm_order_accept_confirm/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmOrderAcceptConfirm(params) {
  return request({
    url: '/api/demo/srm_order_accept_confirm/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmOrderAcceptConfirmDetail(id) {
  return request({
    url: `/api/demo/srm_order_accept_confirm/${id}`,
    method: 'get'
  })
}
export function createSrmOrderAcceptConfirm(data) {
  return request({
    url: '/api/demo/srm_order_accept_confirm',
    method: 'post',
    data
  })
}
export function updateSrmOrderAcceptConfirm(id, data) {
  return request({
    url: '/api/demo/srm_order_accept_confirm',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmOrderAcceptConfirm(id) {
  return request({
    url: `/api/demo/srm_order_accept_confirm/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====