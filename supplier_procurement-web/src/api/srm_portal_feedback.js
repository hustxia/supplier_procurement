import request, { toPageData } from '@/utils/request'

// 供应商反馈接口：srm_portal_feedback（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPortalFeedbackList(params) {
  return request({
    url: '/api/demo/srm_portal_feedback/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPortalFeedback(params) {
  return request({
    url: '/api/demo/srm_portal_feedback/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPortalFeedbackDetail(id) {
  return request({
    url: `/api/demo/srm_portal_feedback/${id}`,
    method: 'get'
  })
}
export function createSrmPortalFeedback(data) {
  return request({
    url: '/api/demo/srm_portal_feedback',
    method: 'post',
    data
  })
}
export function updateSrmPortalFeedback(id, data) {
  return request({
    url: '/api/demo/srm_portal_feedback',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPortalFeedback(id) {
  return request({
    url: `/api/demo/srm_portal_feedback/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====