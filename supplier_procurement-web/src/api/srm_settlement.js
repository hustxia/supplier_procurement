import request, { toPageData } from '@/utils/request'

// 供应商对账单接口：srm_settlement（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSettlementList(params) {
  return request({
    url: '/api/demo/srm_settlement/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSettlement(params) {
  return request({
    url: '/api/demo/srm_settlement/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSettlementDetail(id) {
  return request({
    url: `/api/demo/srm_settlement/${id}`,
    method: 'get'
  })
}
export function createSrmSettlement(data) {
  return request({
    url: '/api/demo/srm_settlement',
    method: 'post',
    data
  })
}
export function updateSrmSettlement(id, data) {
  return request({
    url: '/api/demo/srm_settlement',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSettlement(id) {
  return request({
    url: `/api/demo/srm_settlement/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====