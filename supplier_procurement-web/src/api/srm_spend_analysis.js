import request, { toPageData } from '@/utils/request'

// 采购支出分析接口：srm_spend_analysis（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSpendAnalysisList(params) {
  return request({
    url: '/api/demo/srm_spend_analysis/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSpendAnalysis(params) {
  return request({
    url: '/api/demo/srm_spend_analysis/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSpendAnalysisDetail(id) {
  return request({
    url: `/api/demo/srm_spend_analysis/${id}`,
    method: 'get'
  })
}
export function createSrmSpendAnalysis(data) {
  return request({
    url: '/api/demo/srm_spend_analysis',
    method: 'post',
    data
  })
}
export function updateSrmSpendAnalysis(id, data) {
  return request({
    url: '/api/demo/srm_spend_analysis',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSpendAnalysis(id) {
  return request({
    url: `/api/demo/srm_spend_analysis/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====