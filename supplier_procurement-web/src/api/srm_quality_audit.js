import request, { toPageData } from '@/utils/request'

// 供应商质量审核接口：srm_quality_audit（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityAuditList(params) {
  return request({
    url: '/api/demo/srm_quality_audit/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQualityAudit(params) {
  return request({
    url: '/api/demo/srm_quality_audit/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityAuditDetail(id) {
  return request({
    url: `/api/demo/srm_quality_audit/${id}`,
    method: 'get'
  })
}
export function createSrmQualityAudit(data) {
  return request({
    url: '/api/demo/srm_quality_audit',
    method: 'post',
    data
  })
}
export function updateSrmQualityAudit(id, data) {
  return request({
    url: '/api/demo/srm_quality_audit',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityAudit(id) {
  return request({
    url: `/api/demo/srm_quality_audit/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====