import request, { toPageData } from '@/utils/request'

// 付款批次接口：srm_payment_batch（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPaymentBatchList(params) {
  return request({
    url: '/api/demo/srm_payment_batch/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPaymentBatch(params) {
  return request({
    url: '/api/demo/srm_payment_batch/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPaymentBatchDetail(id) {
  return request({
    url: `/api/demo/srm_payment_batch/${id}`,
    method: 'get'
  })
}
export function createSrmPaymentBatch(data) {
  return request({
    url: '/api/demo/srm_payment_batch',
    method: 'post',
    data
  })
}
export function updateSrmPaymentBatch(id, data) {
  return request({
    url: '/api/demo/srm_payment_batch',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPaymentBatch(id) {
  return request({
    url: `/api/demo/srm_payment_batch/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====