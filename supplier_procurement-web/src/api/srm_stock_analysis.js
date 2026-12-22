import request, { toPageData } from '@/utils/request'

// 库存周转分析接口：srm_stock_analysis（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmStockAnalysisList(params) {
  return request({
    url: '/api/demo/srm_stock_analysis/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmStockAnalysis(params) {
  return request({
    url: '/api/demo/srm_stock_analysis/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmStockAnalysisDetail(id) {
  return request({
    url: `/api/demo/srm_stock_analysis/${id}`,
    method: 'get'
  })
}
export function createSrmStockAnalysis(data) {
  return request({
    url: '/api/demo/srm_stock_analysis',
    method: 'post',
    data
  })
}
export function updateSrmStockAnalysis(id, data) {
  return request({
    url: '/api/demo/srm_stock_analysis',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmStockAnalysis(id) {
  return request({
    url: `/api/demo/srm_stock_analysis/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====