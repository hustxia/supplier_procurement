import request, { toPageData } from '@/utils/request'

// 评估打分明细接口：srm_eval_score（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmEvalScoreList(params) {
  return request({
    url: '/api/demo/srm_eval_score/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getSrmEvalScoreOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/srm_eval_score/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportSrmEvalScore(params) {
  return request({
    url: '/api/demo/srm_eval_score/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmEvalScoreDetail(id) {
  return request({
    url: `/api/demo/srm_eval_score/${id}`,
    method: 'get'
  })
}
export function createSrmEvalScore(data) {
  return request({
    url: '/api/demo/srm_eval_score',
    method: 'post',
    data
  })
}
export function updateSrmEvalScore(id, data) {
  return request({
    url: '/api/demo/srm_eval_score',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmEvalScore(id) {
  return request({
    url: `/api/demo/srm_eval_score/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====