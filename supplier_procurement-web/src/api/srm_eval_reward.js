import request, { toPageData } from '@/utils/request'

// 供应商奖惩记录接口：srm_eval_reward（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmEvalRewardList(params) {
  return request({
    url: '/api/demo/srm_eval_reward/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getSrmEvalRewardOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/srm_eval_reward/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportSrmEvalReward(params) {
  return request({
    url: '/api/demo/srm_eval_reward/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmEvalRewardDetail(id) {
  return request({
    url: `/api/demo/srm_eval_reward/${id}`,
    method: 'get'
  })
}
export function createSrmEvalReward(data) {
  return request({
    url: '/api/demo/srm_eval_reward',
    method: 'post',
    data
  })
}
export function updateSrmEvalReward(id, data) {
  return request({
    url: '/api/demo/srm_eval_reward',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmEvalReward(id) {
  return request({
    url: `/api/demo/srm_eval_reward/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====