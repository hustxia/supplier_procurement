import request, { toPageData } from '@/utils/request'

// 采购质量分析接口：srm_quality_analysis（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityAnalysisList(params) {
  return request({
    url: '/api/demo/srm_quality_analysis/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQualityAnalysis(params) {
  return request({
    url: '/api/demo/srm_quality_analysis/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityAnalysisDetail(id) {
  return request({
    url: `/api/demo/srm_quality_analysis/${id}`,
    method: 'get'
  })
}
export function createSrmQualityAnalysis(data) {
  return request({
    url: '/api/demo/srm_quality_analysis',
    method: 'post',
    data
  })
}
export function updateSrmQualityAnalysis(id, data) {
  return request({
    url: '/api/demo/srm_quality_analysis',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityAnalysis(id) {
  return request({
    url: `/api/demo/srm_quality_analysis/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====