import request, { toPageData } from '@/utils/request'

// 交付达成分析接口：srm_delivery_analysis（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmDeliveryAnalysisList(params) {
  return request({
    url: '/api/demo/srm_delivery_analysis/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmDeliveryAnalysis(params) {
  return request({
    url: '/api/demo/srm_delivery_analysis/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmDeliveryAnalysisDetail(id) {
  return request({
    url: `/api/demo/srm_delivery_analysis/${id}`,
    method: 'get'
  })
}
export function createSrmDeliveryAnalysis(data) {
  return request({
    url: '/api/demo/srm_delivery_analysis',
    method: 'post',
    data
  })
}
export function updateSrmDeliveryAnalysis(id, data) {
  return request({
    url: '/api/demo/srm_delivery_analysis',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmDeliveryAnalysis(id) {
  return request({
    url: `/api/demo/srm_delivery_analysis/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====