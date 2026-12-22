import request, { toPageData } from '@/utils/request'

// 付款申请接口：srm_payment（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPaymentList(params) {
  return request({
    url: '/api/demo/srm_payment/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPayment(params) {
  return request({
    url: '/api/demo/srm_payment/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPaymentDetail(id) {
  return request({
    url: `/api/demo/srm_payment/${id}`,
    method: 'get'
  })
}
export function createSrmPayment(data) {
  return request({
    url: '/api/demo/srm_payment',
    method: 'post',
    data
  })
}
export function updateSrmPayment(id, data) {
  return request({
    url: '/api/demo/srm_payment',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPayment(id) {
  return request({
    url: `/api/demo/srm_payment/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====