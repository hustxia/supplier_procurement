import request, { toPageData } from '@/utils/request'

// 质量评分规则接口：srm_supplier_score_rule（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierScoreRuleList(params) {
  return request({
    url: '/api/demo/srm_supplier_score_rule/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierScoreRule(params) {
  return request({
    url: '/api/demo/srm_supplier_score_rule/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierScoreRuleDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_score_rule/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierScoreRule(data) {
  return request({
    url: '/api/demo/srm_supplier_score_rule',
    method: 'post',
    data
  })
}
export function updateSrmSupplierScoreRule(id, data) {
  return request({
    url: '/api/demo/srm_supplier_score_rule',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierScoreRule(id) {
  return request({
    url: `/api/demo/srm_supplier_score_rule/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====