import request, { toPageData } from '@/utils/request'

// 质量问题登记接口：srm_quality_issue（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityIssueList(params) {
  return request({
    url: '/api/demo/srm_quality_issue/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQualityIssue(params) {
  return request({
    url: '/api/demo/srm_quality_issue/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityIssueDetail(id) {
  return request({
    url: `/api/demo/srm_quality_issue/${id}`,
    method: 'get'
  })
}
export function createSrmQualityIssue(data) {
  return request({
    url: '/api/demo/srm_quality_issue',
    method: 'post',
    data
  })
}
export function updateSrmQualityIssue(id, data) {
  return request({
    url: '/api/demo/srm_quality_issue',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityIssue(id) {
  return request({
    url: `/api/demo/srm_quality_issue/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====