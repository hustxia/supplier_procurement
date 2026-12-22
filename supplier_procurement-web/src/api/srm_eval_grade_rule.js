import request, { toPageData } from '@/utils/request'

// 评估等级规则接口：srm_eval_grade_rule（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmEvalGradeRuleList(params) {
  return request({
    url: '/api/demo/srm_eval_grade_rule/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmEvalGradeRule(params) {
  return request({
    url: '/api/demo/srm_eval_grade_rule/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmEvalGradeRuleDetail(id) {
  return request({
    url: `/api/demo/srm_eval_grade_rule/${id}`,
    method: 'get'
  })
}
export function createSrmEvalGradeRule(data) {
  return request({
    url: '/api/demo/srm_eval_grade_rule',
    method: 'post',
    data
  })
}
export function updateSrmEvalGradeRule(id, data) {
  return request({
    url: '/api/demo/srm_eval_grade_rule',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmEvalGradeRule(id) {
  return request({
    url: `/api/demo/srm_eval_grade_rule/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====