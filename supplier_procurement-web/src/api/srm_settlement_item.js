import request, { toPageData } from '@/utils/request'

// 对账明细接口：srm_settlement_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSettlementItemList(params) {
  return request({
    url: '/api/demo/srm_settlement_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSettlementItem(params) {
  return request({
    url: '/api/demo/srm_settlement_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSettlementItemDetail(id) {
  return request({
    url: `/api/demo/srm_settlement_item/${id}`,
    method: 'get'
  })
}
export function createSrmSettlementItem(data) {
  return request({
    url: '/api/demo/srm_settlement_item',
    method: 'post',
    data
  })
}
export function updateSrmSettlementItem(id, data) {
  return request({
    url: '/api/demo/srm_settlement_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSettlementItem(id) {
  return request({
    url: `/api/demo/srm_settlement_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====