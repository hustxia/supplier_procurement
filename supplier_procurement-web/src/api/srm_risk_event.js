import request, { toPageData } from '@/utils/request'

// 风险事件登记接口：srm_risk_event（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmRiskEventList(params) {
  return request({
    url: '/api/demo/srm_risk_event/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmRiskEvent(params) {
  return request({
    url: '/api/demo/srm_risk_event/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmRiskEventDetail(id) {
  return request({
    url: `/api/demo/srm_risk_event/${id}`,
    method: 'get'
  })
}
export function createSrmRiskEvent(data) {
  return request({
    url: '/api/demo/srm_risk_event',
    method: 'post',
    data
  })
}
export function updateSrmRiskEvent(id, data) {
  return request({
    url: '/api/demo/srm_risk_event',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmRiskEvent(id) {
  return request({
    url: `/api/demo/srm_risk_event/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====