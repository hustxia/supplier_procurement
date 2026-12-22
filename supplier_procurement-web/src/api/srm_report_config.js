import request, { toPageData } from '@/utils/request'

// 报表配置接口：srm_report_config（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmReportConfigList(params) {
  return request({
    url: '/api/demo/srm_report_config/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmReportConfig(params) {
  return request({
    url: '/api/demo/srm_report_config/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmReportConfigDetail(id) {
  return request({
    url: `/api/demo/srm_report_config/${id}`,
    method: 'get'
  })
}
export function createSrmReportConfig(data) {
  return request({
    url: '/api/demo/srm_report_config',
    method: 'post',
    data
  })
}
export function updateSrmReportConfig(id, data) {
  return request({
    url: '/api/demo/srm_report_config',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmReportConfig(id) {
  return request({
    url: `/api/demo/srm_report_config/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====