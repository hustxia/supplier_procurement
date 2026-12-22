import request, { toPageData } from '@/utils/request'

// 采购合规制度接口：srm_compliance_policy（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmCompliancePolicyList(params) {
  return request({
    url: '/api/demo/srm_compliance_policy/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmCompliancePolicy(params) {
  return request({
    url: '/api/demo/srm_compliance_policy/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmCompliancePolicyDetail(id) {
  return request({
    url: `/api/demo/srm_compliance_policy/${id}`,
    method: 'get'
  })
}
export function createSrmCompliancePolicy(data) {
  return request({
    url: '/api/demo/srm_compliance_policy',
    method: 'post',
    data
  })
}
export function updateSrmCompliancePolicy(id, data) {
  return request({
    url: '/api/demo/srm_compliance_policy',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmCompliancePolicy(id) {
  return request({
    url: `/api/demo/srm_compliance_policy/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====