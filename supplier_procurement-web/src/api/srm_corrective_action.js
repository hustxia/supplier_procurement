import request, { toPageData } from '@/utils/request'

// 纠正措施单接口：srm_corrective_action（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmCorrectiveActionList(params) {
  return request({
    url: '/api/demo/srm_corrective_action/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getSrmCorrectiveActionOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/srm_corrective_action/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportSrmCorrectiveAction(params) {
  return request({
    url: '/api/demo/srm_corrective_action/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmCorrectiveActionDetail(id) {
  return request({
    url: `/api/demo/srm_corrective_action/${id}`,
    method: 'get'
  })
}
export function createSrmCorrectiveAction(data) {
  return request({
    url: '/api/demo/srm_corrective_action',
    method: 'post',
    data
  })
}
export function updateSrmCorrectiveAction(id, data) {
  return request({
    url: '/api/demo/srm_corrective_action',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmCorrectiveAction(id) {
  return request({
    url: `/api/demo/srm_corrective_action/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====