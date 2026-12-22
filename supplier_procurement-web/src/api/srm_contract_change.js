import request, { toPageData } from '@/utils/request'

// 合同变更接口：srm_contract_change（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractChangeList(params) {
  return request({
    url: '/api/demo/srm_contract_change/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractChange(params) {
  return request({
    url: '/api/demo/srm_contract_change/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractChangeDetail(id) {
  return request({
    url: `/api/demo/srm_contract_change/${id}`,
    method: 'get'
  })
}
export function createSrmContractChange(data) {
  return request({
    url: '/api/demo/srm_contract_change',
    method: 'post',
    data
  })
}
export function updateSrmContractChange(id, data) {
  return request({
    url: '/api/demo/srm_contract_change',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractChange(id) {
  return request({
    url: `/api/demo/srm_contract_change/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====