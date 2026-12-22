import request, { toPageData } from '@/utils/request'

// 评估申诉接口：srm_eval_appeal（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmEvalAppealList(params) {
  return request({
    url: '/api/demo/srm_eval_appeal/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getSrmEvalAppealOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/srm_eval_appeal/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportSrmEvalAppeal(params) {
  return request({
    url: '/api/demo/srm_eval_appeal/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmEvalAppealDetail(id) {
  return request({
    url: `/api/demo/srm_eval_appeal/${id}`,
    method: 'get'
  })
}
export function createSrmEvalAppeal(data) {
  return request({
    url: '/api/demo/srm_eval_appeal',
    method: 'post',
    data
  })
}
export function updateSrmEvalAppeal(id, data) {
  return request({
    url: '/api/demo/srm_eval_appeal',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmEvalAppeal(id) {
  return request({
    url: `/api/demo/srm_eval_appeal/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====