import request, { toPageData } from '@/utils/request'

// 供应商准入审核接口：srm_supplier_audit（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierAuditList(params) {
  return request({
    url: '/api/demo/srm_supplier_audit/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierAudit(params) {
  return request({
    url: '/api/demo/srm_supplier_audit/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierAuditDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_audit/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierAudit(data) {
  return request({
    url: '/api/demo/srm_supplier_audit',
    method: 'post',
    data
  })
}
export function updateSrmSupplierAudit(id, data) {
  return request({
    url: '/api/demo/srm_supplier_audit',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierAudit(id) {
  return request({
    url: `/api/demo/srm_supplier_audit/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====