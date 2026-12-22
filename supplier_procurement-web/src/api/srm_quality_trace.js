import request, { toPageData } from '@/utils/request'

// 质量追溯接口：srm_quality_trace（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityTraceList(params) {
  return request({
    url: '/api/demo/srm_quality_trace/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQualityTrace(params) {
  return request({
    url: '/api/demo/srm_quality_trace/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityTraceDetail(id) {
  return request({
    url: `/api/demo/srm_quality_trace/${id}`,
    method: 'get'
  })
}
export function createSrmQualityTrace(data) {
  return request({
    url: '/api/demo/srm_quality_trace',
    method: 'post',
    data
  })
}
export function updateSrmQualityTrace(id, data) {
  return request({
    url: '/api/demo/srm_quality_trace',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityTrace(id) {
  return request({
    url: `/api/demo/srm_quality_trace/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====