import request, { toPageData } from '@/utils/request'

// 合同条款接口：srm_contract_term（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractTermList(params) {
  return request({
    url: '/api/demo/srm_contract_term/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractTerm(params) {
  return request({
    url: '/api/demo/srm_contract_term/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractTermDetail(id) {
  return request({
    url: `/api/demo/srm_contract_term/${id}`,
    method: 'get'
  })
}
export function createSrmContractTerm(data) {
  return request({
    url: '/api/demo/srm_contract_term',
    method: 'post',
    data
  })
}
export function updateSrmContractTerm(id, data) {
  return request({
    url: '/api/demo/srm_contract_term',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractTerm(id) {
  return request({
    url: `/api/demo/srm_contract_term/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====