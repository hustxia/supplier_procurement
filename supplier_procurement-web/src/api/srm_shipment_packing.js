import request, { toPageData } from '@/utils/request'

// 装箱清单接口：srm_shipment_packing（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmShipmentPackingList(params) {
  return request({
    url: '/api/demo/srm_shipment_packing/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmShipmentPacking(params) {
  return request({
    url: '/api/demo/srm_shipment_packing/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmShipmentPackingDetail(id) {
  return request({
    url: `/api/demo/srm_shipment_packing/${id}`,
    method: 'get'
  })
}
export function createSrmShipmentPacking(data) {
  return request({
    url: '/api/demo/srm_shipment_packing',
    method: 'post',
    data
  })
}
export function updateSrmShipmentPacking(id, data) {
  return request({
    url: '/api/demo/srm_shipment_packing',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmShipmentPacking(id) {
  return request({
    url: `/api/demo/srm_shipment_packing/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====