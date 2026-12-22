import request, { toPageData } from '@/utils/request'

// 供应商质量月报接口：srm_quality_report（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityReportList(params) {
  return request({
    url: '/api/demo/srm_quality_report/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQualityReport(params) {
  return request({
    url: '/api/demo/srm_quality_report/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityReportDetail(id) {
  return request({
    url: `/api/demo/srm_quality_report/${id}`,
    method: 'get'
  })
}
export function createSrmQualityReport(data) {
  return request({
    url: '/api/demo/srm_quality_report',
    method: 'post',
    data
  })
}
export function updateSrmQualityReport(id, data) {
  return request({
    url: '/api/demo/srm_quality_report',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityReport(id) {
  return request({
    url: `/api/demo/srm_quality_report/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====