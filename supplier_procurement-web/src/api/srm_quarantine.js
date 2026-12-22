import request, { toPageData } from '@/utils/request'

// 隔离处置接口：srm_quarantine（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQuarantineList(params) {
  return request({
    url: '/api/demo/srm_quarantine/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQuarantine(params) {
  return request({
    url: '/api/demo/srm_quarantine/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQuarantineDetail(id) {
  return request({
    url: `/api/demo/srm_quarantine/${id}`,
    method: 'get'
  })
}
export function createSrmQuarantine(data) {
  return request({
    url: '/api/demo/srm_quarantine',
    method: 'post',
    data
  })
}
export function updateSrmQuarantine(id, data) {
  return request({
    url: '/api/demo/srm_quarantine',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQuarantine(id) {
  return request({
    url: `/api/demo/srm_quarantine/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====