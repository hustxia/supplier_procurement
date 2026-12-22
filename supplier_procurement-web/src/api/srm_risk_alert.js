import request, { toPageData } from '@/utils/request'

// 风险预警接口：srm_risk_alert（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmRiskAlertList(params) {
  return request({
    url: '/api/demo/srm_risk_alert/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmRiskAlert(params) {
  return request({
    url: '/api/demo/srm_risk_alert/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmRiskAlertDetail(id) {
  return request({
    url: `/api/demo/srm_risk_alert/${id}`,
    method: 'get'
  })
}
export function createSrmRiskAlert(data) {
  return request({
    url: '/api/demo/srm_risk_alert',
    method: 'post',
    data
  })
}
export function updateSrmRiskAlert(id, data) {
  return request({
    url: '/api/demo/srm_risk_alert',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmRiskAlert(id) {
  return request({
    url: `/api/demo/srm_risk_alert/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====