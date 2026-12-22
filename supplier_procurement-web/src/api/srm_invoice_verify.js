import request, { toPageData } from '@/utils/request'

// 发票认证接口：srm_invoice_verify（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmInvoiceVerifyList(params) {
  return request({
    url: '/api/demo/srm_invoice_verify/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmInvoiceVerify(params) {
  return request({
    url: '/api/demo/srm_invoice_verify/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmInvoiceVerifyDetail(id) {
  return request({
    url: `/api/demo/srm_invoice_verify/${id}`,
    method: 'get'
  })
}
export function createSrmInvoiceVerify(data) {
  return request({
    url: '/api/demo/srm_invoice_verify',
    method: 'post',
    data
  })
}
export function updateSrmInvoiceVerify(id, data) {
  return request({
    url: '/api/demo/srm_invoice_verify',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmInvoiceVerify(id) {
  return request({
    url: `/api/demo/srm_invoice_verify/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====