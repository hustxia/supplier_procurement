import request, { toPageData } from '@/utils/request'

// 采购内部审计接口：srm_internal_audit（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmInternalAuditList(params) {
  return request({
    url: '/api/demo/srm_internal_audit/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmInternalAudit(params) {
  return request({
    url: '/api/demo/srm_internal_audit/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmInternalAuditDetail(id) {
  return request({
    url: `/api/demo/srm_internal_audit/${id}`,
    method: 'get'
  })
}
export function createSrmInternalAudit(data) {
  return request({
    url: '/api/demo/srm_internal_audit',
    method: 'post',
    data
  })
}
export function updateSrmInternalAudit(id, data) {
  return request({
    url: '/api/demo/srm_internal_audit',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmInternalAudit(id) {
  return request({
    url: `/api/demo/srm_internal_audit/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====