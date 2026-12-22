import request, { toPageData } from '@/utils/request'

// 协同催办接口：srm_collab_reminder（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmCollabReminderList(params) {
  return request({
    url: '/api/demo/srm_collab_reminder/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmCollabReminder(params) {
  return request({
    url: '/api/demo/srm_collab_reminder/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmCollabReminderDetail(id) {
  return request({
    url: `/api/demo/srm_collab_reminder/${id}`,
    method: 'get'
  })
}
export function createSrmCollabReminder(data) {
  return request({
    url: '/api/demo/srm_collab_reminder',
    method: 'post',
    data
  })
}
export function updateSrmCollabReminder(id, data) {
  return request({
    url: '/api/demo/srm_collab_reminder',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmCollabReminder(id) {
  return request({
    url: `/api/demo/srm_collab_reminder/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====