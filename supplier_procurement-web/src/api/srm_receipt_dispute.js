import request, { toPageData } from '@/utils/request'

// 收货差异接口：srm_receipt_dispute（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmReceiptDisputeList(params) {
  return request({
    url: '/api/demo/srm_receipt_dispute/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmReceiptDispute(params) {
  return request({
    url: '/api/demo/srm_receipt_dispute/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmReceiptDisputeDetail(id) {
  return request({
    url: `/api/demo/srm_receipt_dispute/${id}`,
    method: 'get'
  })
}
export function createSrmReceiptDispute(data) {
  return request({
    url: '/api/demo/srm_receipt_dispute',
    method: 'post',
    data
  })
}
export function updateSrmReceiptDispute(id, data) {
  return request({
    url: '/api/demo/srm_receipt_dispute',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmReceiptDispute(id) {
  return request({
    url: `/api/demo/srm_receipt_dispute/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====