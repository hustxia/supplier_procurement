import request, { toPageData } from '@/utils/request'

// 采购降本分析接口：srm_saving_analysis（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSavingAnalysisList(params) {
  return request({
    url: '/api/demo/srm_saving_analysis/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSavingAnalysis(params) {
  return request({
    url: '/api/demo/srm_saving_analysis/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSavingAnalysisDetail(id) {
  return request({
    url: `/api/demo/srm_saving_analysis/${id}`,
    method: 'get'
  })
}
export function createSrmSavingAnalysis(data) {
  return request({
    url: '/api/demo/srm_saving_analysis',
    method: 'post',
    data
  })
}
export function updateSrmSavingAnalysis(id, data) {
  return request({
    url: '/api/demo/srm_saving_analysis',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSavingAnalysis(id) {
  return request({
    url: `/api/demo/srm_saving_analysis/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====