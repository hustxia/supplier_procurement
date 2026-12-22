import request, { toPageData } from '@/utils/request'

// 质量审核不符合项接口：srm_quality_audit_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityAuditItemList(params) {
  return request({
    url: '/api/demo/srm_quality_audit_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQualityAuditItem(params) {
  return request({
    url: '/api/demo/srm_quality_audit_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityAuditItemDetail(id) {
  return request({
    url: `/api/demo/srm_quality_audit_item/${id}`,
    method: 'get'
  })
}
export function createSrmQualityAuditItem(data) {
  return request({
    url: '/api/demo/srm_quality_audit_item',
    method: 'post',
    data
  })
}
export function updateSrmQualityAuditItem(id, data) {
  return request({
    url: '/api/demo/srm_quality_audit_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityAuditItem(id) {
  return request({
    url: `/api/demo/srm_quality_audit_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====