import request, { toPageData } from '@/utils/request'

// 物流跟踪接口：srm_logistics_track（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmLogisticsTrackList(params) {
  return request({
    url: '/api/demo/srm_logistics_track/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmLogisticsTrack(params) {
  return request({
    url: '/api/demo/srm_logistics_track/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmLogisticsTrackDetail(id) {
  return request({
    url: `/api/demo/srm_logistics_track/${id}`,
    method: 'get'
  })
}
export function createSrmLogisticsTrack(data) {
  return request({
    url: '/api/demo/srm_logistics_track',
    method: 'post',
    data
  })
}
export function updateSrmLogisticsTrack(id, data) {
  return request({
    url: '/api/demo/srm_logistics_track',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmLogisticsTrack(id) {
  return request({
    url: `/api/demo/srm_logistics_track/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====