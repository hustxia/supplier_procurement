import request, { toPageData } from '@/utils/request'

// 合同审批接口：srm_contract_approval（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractApprovalList(params) {
  return request({
    url: '/api/demo/srm_contract_approval/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractApproval(params) {
  return request({
    url: '/api/demo/srm_contract_approval/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractApprovalDetail(id) {
  return request({
    url: `/api/demo/srm_contract_approval/${id}`,
    method: 'get'
  })
}
export function createSrmContractApproval(data) {
  return request({
    url: '/api/demo/srm_contract_approval',
    method: 'post',
    data
  })
}
export function updateSrmContractApproval(id, data) {
  return request({
    url: '/api/demo/srm_contract_approval',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractApproval(id) {
  return request({
    url: `/api/demo/srm_contract_approval/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====