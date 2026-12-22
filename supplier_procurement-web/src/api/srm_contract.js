import request, { toPageData } from '@/utils/request'

// 采购合同接口：srm_contract（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractList(params) {
  return request({
    url: '/api/demo/srm_contract/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContract(params) {
  return request({
    url: '/api/demo/srm_contract/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractDetail(id) {
  return request({
    url: `/api/demo/srm_contract/${id}`,
    method: 'get'
  })
}
export function createSrmContract(data) {
  return request({
    url: '/api/demo/srm_contract',
    method: 'post',
    data
  })
}
export function updateSrmContract(id, data) {
  return request({
    url: '/api/demo/srm_contract',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContract(id) {
  return request({
    url: `/api/demo/srm_contract/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====