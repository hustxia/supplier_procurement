import request, { toPageData } from '@/utils/request'

// 付款条件接口：srm_payment_term（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPaymentTermList(params) {
  return request({
    url: '/api/demo/srm_payment_term/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPaymentTerm(params) {
  return request({
    url: '/api/demo/srm_payment_term/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPaymentTermDetail(id) {
  return request({
    url: `/api/demo/srm_payment_term/${id}`,
    method: 'get'
  })
}
export function createSrmPaymentTerm(data) {
  return request({
    url: '/api/demo/srm_payment_term',
    method: 'post',
    data
  })
}
export function updateSrmPaymentTerm(id, data) {
  return request({
    url: '/api/demo/srm_payment_term',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPaymentTerm(id) {
  return request({
    url: `/api/demo/srm_payment_term/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====