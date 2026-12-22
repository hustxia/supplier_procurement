import request, { toPageData } from '@/utils/request'

// 发货通知单接口：srm_shipment_note（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmShipmentNoteList(params) {
  return request({
    url: '/api/demo/srm_shipment_note/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmShipmentNote(params) {
  return request({
    url: '/api/demo/srm_shipment_note/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmShipmentNoteDetail(id) {
  return request({
    url: `/api/demo/srm_shipment_note/${id}`,
    method: 'get'
  })
}
export function createSrmShipmentNote(data) {
  return request({
    url: '/api/demo/srm_shipment_note',
    method: 'post',
    data
  })
}
export function updateSrmShipmentNote(id, data) {
  return request({
    url: '/api/demo/srm_shipment_note',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmShipmentNote(id) {
  return request({
    url: `/api/demo/srm_shipment_note/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====