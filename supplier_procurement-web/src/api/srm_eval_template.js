import request, { toPageData } from '@/utils/request'

// 评估模板接口：srm_eval_template（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmEvalTemplateList(params) {
  return request({
    url: '/api/demo/srm_eval_template/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmEvalTemplate(params) {
  return request({
    url: '/api/demo/srm_eval_template/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmEvalTemplateDetail(id) {
  return request({
    url: `/api/demo/srm_eval_template/${id}`,
    method: 'get'
  })
}
export function createSrmEvalTemplate(data) {
  return request({
    url: '/api/demo/srm_eval_template',
    method: 'post',
    data
  })
}
export function updateSrmEvalTemplate(id, data) {
  return request({
    url: '/api/demo/srm_eval_template',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmEvalTemplate(id) {
  return request({
    url: `/api/demo/srm_eval_template/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====