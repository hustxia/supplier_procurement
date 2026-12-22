import request, { toPageData } from '@/utils/request'

// 合同明细接口：srm_contract_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractItemList(params) {
  return request({
    url: '/api/demo/srm_contract_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractItem(params) {
  return request({
    url: '/api/demo/srm_contract_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractItemDetail(id) {
  return request({
    url: `/api/demo/srm_contract_item/${id}`,
    method: 'get'
  })
}
export function createSrmContractItem(data) {
  return request({
    url: '/api/demo/srm_contract_item',
    method: 'post',
    data
  })
}
export function updateSrmContractItem(id, data) {
  return request({
    url: '/api/demo/srm_contract_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractItem(id) {
  return request({
    url: `/api/demo/srm_contract_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====