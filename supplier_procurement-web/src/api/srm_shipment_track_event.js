import request, { toPageData } from '@/utils/request'

// 物流轨迹明细接口：srm_shipment_track_event（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmShipmentTrackEventList(params) {
  return request({
    url: '/api/demo/srm_shipment_track_event/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmShipmentTrackEvent(params) {
  return request({
    url: '/api/demo/srm_shipment_track_event/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmShipmentTrackEventDetail(id) {
  return request({
    url: `/api/demo/srm_shipment_track_event/${id}`,
    method: 'get'
  })
}
export function createSrmShipmentTrackEvent(data) {
  return request({
    url: '/api/demo/srm_shipment_track_event',
    method: 'post',
    data
  })
}
export function updateSrmShipmentTrackEvent(id, data) {
  return request({
    url: '/api/demo/srm_shipment_track_event',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmShipmentTrackEvent(id) {
  return request({
    url: `/api/demo/srm_shipment_track_event/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====