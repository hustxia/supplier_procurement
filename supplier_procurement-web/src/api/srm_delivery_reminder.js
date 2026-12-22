import request, { toPageData } from '@/utils/request'

// 交期催货接口：srm_delivery_reminder（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmDeliveryReminderList(params) {
  return request({
    url: '/api/demo/srm_delivery_reminder/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmDeliveryReminder(params) {
  return request({
    url: '/api/demo/srm_delivery_reminder/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmDeliveryReminderDetail(id) {
  return request({
    url: `/api/demo/srm_delivery_reminder/${id}`,
    method: 'get'
  })
}
export function createSrmDeliveryReminder(data) {
  return request({
    url: '/api/demo/srm_delivery_reminder',
    method: 'post',
    data
  })
}
export function updateSrmDeliveryReminder(id, data) {
  return request({
    url: '/api/demo/srm_delivery_reminder',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmDeliveryReminder(id) {
  return request({
    url: `/api/demo/srm_delivery_reminder/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====