import request, { toPageData } from '@/utils/request'

// 评标记录接口：srm_tender_evaluation（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderEvaluationList(params) {
  return request({
    url: '/api/demo/srm_tender_evaluation/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderEvaluation(params) {
  return request({
    url: '/api/demo/srm_tender_evaluation/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderEvaluationDetail(id) {
  return request({
    url: `/api/demo/srm_tender_evaluation/${id}`,
    method: 'get'
  })
}
export function createSrmTenderEvaluation(data) {
  return request({
    url: '/api/demo/srm_tender_evaluation',
    method: 'post',
    data
  })
}
export function updateSrmTenderEvaluation(id, data) {
  return request({
    url: '/api/demo/srm_tender_evaluation',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderEvaluation(id) {
  return request({
    url: `/api/demo/srm_tender_evaluation/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====