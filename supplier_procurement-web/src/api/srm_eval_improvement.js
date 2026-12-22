import request, { toPageData } from '@/utils/request'

// 绩效改进计划接口：srm_eval_improvement（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmEvalImprovementList(params) {
  return request({
    url: '/api/demo/srm_eval_improvement/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getSrmEvalImprovementOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/srm_eval_improvement/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportSrmEvalImprovement(params) {
  return request({
    url: '/api/demo/srm_eval_improvement/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmEvalImprovementDetail(id) {
  return request({
    url: `/api/demo/srm_eval_improvement/${id}`,
    method: 'get'
  })
}
export function createSrmEvalImprovement(data) {
  return request({
    url: '/api/demo/srm_eval_improvement',
    method: 'post',
    data
  })
}
export function updateSrmEvalImprovement(id, data) {
  return request({
    url: '/api/demo/srm_eval_improvement',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmEvalImprovement(id) {
  return request({
    url: `/api/demo/srm_eval_improvement/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====