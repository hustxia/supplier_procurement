import request, { toPageData } from '@/utils/request'

// 评估指标接口：srm_eval_indicator（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmEvalIndicatorList(params) {
  return request({
    url: '/api/demo/srm_eval_indicator/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getSrmEvalIndicatorOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/srm_eval_indicator/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportSrmEvalIndicator(params) {
  return request({
    url: '/api/demo/srm_eval_indicator/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmEvalIndicatorDetail(id) {
  return request({
    url: `/api/demo/srm_eval_indicator/${id}`,
    method: 'get'
  })
}
export function createSrmEvalIndicator(data) {
  return request({
    url: '/api/demo/srm_eval_indicator',
    method: 'post',
    data
  })
}
export function updateSrmEvalIndicator(id, data) {
  return request({
    url: '/api/demo/srm_eval_indicator',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmEvalIndicator(id) {
  return request({
    url: `/api/demo/srm_eval_indicator/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====