import request, { toPageData } from '@/utils/request'

// 采购周期分析接口：srm_lead_time_analysis（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmLeadTimeAnalysisList(params) {
  return request({
    url: '/api/demo/srm_lead_time_analysis/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmLeadTimeAnalysis(params) {
  return request({
    url: '/api/demo/srm_lead_time_analysis/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmLeadTimeAnalysisDetail(id) {
  return request({
    url: `/api/demo/srm_lead_time_analysis/${id}`,
    method: 'get'
  })
}
export function createSrmLeadTimeAnalysis(data) {
  return request({
    url: '/api/demo/srm_lead_time_analysis',
    method: 'post',
    data
  })
}
export function updateSrmLeadTimeAnalysis(id, data) {
  return request({
    url: '/api/demo/srm_lead_time_analysis',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmLeadTimeAnalysis(id) {
  return request({
    url: `/api/demo/srm_lead_time_analysis/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====