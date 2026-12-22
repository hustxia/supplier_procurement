import request, { toPageData } from '@/utils/request'

// 询价邀请接口：srm_rfq_supplier（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmRfqSupplierList(params) {
  return request({
    url: '/api/demo/srm_rfq_supplier/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmRfqSupplier(params) {
  return request({
    url: '/api/demo/srm_rfq_supplier/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmRfqSupplierDetail(id) {
  return request({
    url: `/api/demo/srm_rfq_supplier/${id}`,
    method: 'get'
  })
}
export function createSrmRfqSupplier(data) {
  return request({
    url: '/api/demo/srm_rfq_supplier',
    method: 'post',
    data
  })
}
export function updateSrmRfqSupplier(id, data) {
  return request({
    url: '/api/demo/srm_rfq_supplier',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmRfqSupplier(id) {
  return request({
    url: `/api/demo/srm_rfq_supplier/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====