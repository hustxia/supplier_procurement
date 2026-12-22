import request, { toPageData } from '@/utils/request'

// 履约担保接口：srm_contract_guarantee（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractGuaranteeList(params) {
  return request({
    url: '/api/demo/srm_contract_guarantee/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractGuarantee(params) {
  return request({
    url: '/api/demo/srm_contract_guarantee/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractGuaranteeDetail(id) {
  return request({
    url: `/api/demo/srm_contract_guarantee/${id}`,
    method: 'get'
  })
}
export function createSrmContractGuarantee(data) {
  return request({
    url: '/api/demo/srm_contract_guarantee',
    method: 'post',
    data
  })
}
export function updateSrmContractGuarantee(id, data) {
  return request({
    url: '/api/demo/srm_contract_guarantee',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractGuarantee(id) {
  return request({
    url: `/api/demo/srm_contract_guarantee/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====