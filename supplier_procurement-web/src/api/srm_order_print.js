import request, { toPageData } from '@/utils/request'

// 订单打印记录接口：srm_order_print（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmOrderPrintList(params) {
  return request({
    url: '/api/demo/srm_order_print/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmOrderPrint(params) {
  return request({
    url: '/api/demo/srm_order_print/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmOrderPrintDetail(id) {
  return request({
    url: `/api/demo/srm_order_print/${id}`,
    method: 'get'
  })
}
export function createSrmOrderPrint(data) {
  return request({
    url: '/api/demo/srm_order_print',
    method: 'post',
    data
  })
}
export function updateSrmOrderPrint(id, data) {
  return request({
    url: '/api/demo/srm_order_print',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmOrderPrint(id) {
  return request({
    url: `/api/demo/srm_order_print/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====