import request, { toPageData } from '@/utils/request'

// 合同履约评价接口：srm_contract_performance（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractPerformanceList(params) {
  return request({
    url: '/api/demo/srm_contract_performance/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractPerformance(params) {
  return request({
    url: '/api/demo/srm_contract_performance/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractPerformanceDetail(id) {
  return request({
    url: `/api/demo/srm_contract_performance/${id}`,
    method: 'get'
  })
}
export function createSrmContractPerformance(data) {
  return request({
    url: '/api/demo/srm_contract_performance',
    method: 'post',
    data
  })
}
export function updateSrmContractPerformance(id, data) {
  return request({
    url: '/api/demo/srm_contract_performance',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractPerformance(id) {
  return request({
    url: `/api/demo/srm_contract_performance/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====