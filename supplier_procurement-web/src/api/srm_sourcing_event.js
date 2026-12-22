import request, { toPageData } from '@/utils/request'

// 寻源事件接口：srm_sourcing_event（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSourcingEventList(params) {
  return request({
    url: '/api/demo/srm_sourcing_event/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSourcingEvent(params) {
  return request({
    url: '/api/demo/srm_sourcing_event/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSourcingEventDetail(id) {
  return request({
    url: `/api/demo/srm_sourcing_event/${id}`,
    method: 'get'
  })
}
export function createSrmSourcingEvent(data) {
  return request({
    url: '/api/demo/srm_sourcing_event',
    method: 'post',
    data
  })
}
export function updateSrmSourcingEvent(id, data) {
  return request({
    url: '/api/demo/srm_sourcing_event',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSourcingEvent(id) {
  return request({
    url: `/api/demo/srm_sourcing_event/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====