import request, { toPageData } from '@/utils/request'

// 上架入库记录接口：srm_receipt_shelf（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmReceiptShelfList(params) {
  return request({
    url: '/api/demo/srm_receipt_shelf/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmReceiptShelf(params) {
  return request({
    url: '/api/demo/srm_receipt_shelf/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmReceiptShelfDetail(id) {
  return request({
    url: `/api/demo/srm_receipt_shelf/${id}`,
    method: 'get'
  })
}
export function createSrmReceiptShelf(data) {
  return request({
    url: '/api/demo/srm_receipt_shelf',
    method: 'post',
    data
  })
}
export function updateSrmReceiptShelf(id, data) {
  return request({
    url: '/api/demo/srm_receipt_shelf',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmReceiptShelf(id) {
  return request({
    url: `/api/demo/srm_receipt_shelf/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====