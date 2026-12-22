import request, { toPageData } from '@/utils/request'

// 需求池接口：srm_demand_pool（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmDemandPoolList(params) {
  return request({
    url: '/api/demo/srm_demand_pool/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmDemandPool(params) {
  return request({
    url: '/api/demo/srm_demand_pool/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmDemandPoolDetail(id) {
  return request({
    url: `/api/demo/srm_demand_pool/${id}`,
    method: 'get'
  })
}
export function createSrmDemandPool(data) {
  return request({
    url: '/api/demo/srm_demand_pool',
    method: 'post',
    data
  })
}
export function updateSrmDemandPool(id, data) {
  return request({
    url: '/api/demo/srm_demand_pool',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmDemandPool(id) {
  return request({
    url: `/api/demo/srm_demand_pool/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====