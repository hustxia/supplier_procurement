import request, { toPageData } from '@/utils/request'

// 评估分数调整接口：srm_eval_score_adjust（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmEvalScoreAdjustList(params) {
  return request({
    url: '/api/demo/srm_eval_score_adjust/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getSrmEvalScoreAdjustOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/srm_eval_score_adjust/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportSrmEvalScoreAdjust(params) {
  return request({
    url: '/api/demo/srm_eval_score_adjust/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmEvalScoreAdjustDetail(id) {
  return request({
    url: `/api/demo/srm_eval_score_adjust/${id}`,
    method: 'get'
  })
}
export function createSrmEvalScoreAdjust(data) {
  return request({
    url: '/api/demo/srm_eval_score_adjust',
    method: 'post',
    data
  })
}
export function updateSrmEvalScoreAdjust(id, data) {
  return request({
    url: '/api/demo/srm_eval_score_adjust',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmEvalScoreAdjust(id) {
  return request({
    url: `/api/demo/srm_eval_score_adjust/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====