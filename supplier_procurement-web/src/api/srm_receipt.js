import request, { toPageData } from '@/utils/request'

// 收货单接口：srm_receipt（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmReceiptList(params) {
  return request({
    url: '/api/demo/srm_receipt/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmReceipt(params) {
  return request({
    url: '/api/demo/srm_receipt/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmReceiptDetail(id) {
  return request({
    url: `/api/demo/srm_receipt/${id}`,
    method: 'get'
  })
}
export function createSrmReceipt(data) {
  return request({
    url: '/api/demo/srm_receipt',
    method: 'post',
    data
  })
}
export function updateSrmReceipt(id, data) {
  return request({
    url: '/api/demo/srm_receipt',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmReceipt(id) {
  return request({
    url: `/api/demo/srm_receipt/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====