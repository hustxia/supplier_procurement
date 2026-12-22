import request, { toPageData } from '@/utils/request'

// 合同补充协议接口：srm_contract_supplement（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractSupplementList(params) {
  return request({
    url: '/api/demo/srm_contract_supplement/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractSupplement(params) {
  return request({
    url: '/api/demo/srm_contract_supplement/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractSupplementDetail(id) {
  return request({
    url: `/api/demo/srm_contract_supplement/${id}`,
    method: 'get'
  })
}
export function createSrmContractSupplement(data) {
  return request({
    url: '/api/demo/srm_contract_supplement',
    method: 'post',
    data
  })
}
export function updateSrmContractSupplement(id, data) {
  return request({
    url: '/api/demo/srm_contract_supplement',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractSupplement(id) {
  return request({
    url: `/api/demo/srm_contract_supplement/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====