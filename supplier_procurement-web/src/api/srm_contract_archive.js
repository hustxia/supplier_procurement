import request, { toPageData } from '@/utils/request'

// 合同归档接口：srm_contract_archive（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractArchiveList(params) {
  return request({
    url: '/api/demo/srm_contract_archive/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractArchive(params) {
  return request({
    url: '/api/demo/srm_contract_archive/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractArchiveDetail(id) {
  return request({
    url: `/api/demo/srm_contract_archive/${id}`,
    method: 'get'
  })
}
export function createSrmContractArchive(data) {
  return request({
    url: '/api/demo/srm_contract_archive',
    method: 'post',
    data
  })
}
export function updateSrmContractArchive(id, data) {
  return request({
    url: '/api/demo/srm_contract_archive',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractArchive(id) {
  return request({
    url: `/api/demo/srm_contract_archive/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====