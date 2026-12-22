import request, { toPageData } from '@/utils/request'

// 发货明细接口：srm_shipment_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmShipmentItemList(params) {
  return request({
    url: '/api/demo/srm_shipment_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmShipmentItem(params) {
  return request({
    url: '/api/demo/srm_shipment_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmShipmentItemDetail(id) {
  return request({
    url: `/api/demo/srm_shipment_item/${id}`,
    method: 'get'
  })
}
export function createSrmShipmentItem(data) {
  return request({
    url: '/api/demo/srm_shipment_item',
    method: 'post',
    data
  })
}
export function updateSrmShipmentItem(id, data) {
  return request({
    url: '/api/demo/srm_shipment_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmShipmentItem(id) {
  return request({
    url: `/api/demo/srm_shipment_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====