import request, { toPageData } from '@/utils/request'

// 门户公告接口：srm_portal_announcement（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPortalAnnouncementList(params) {
  return request({
    url: '/api/demo/srm_portal_announcement/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPortalAnnouncement(params) {
  return request({
    url: '/api/demo/srm_portal_announcement/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPortalAnnouncementDetail(id) {
  return request({
    url: `/api/demo/srm_portal_announcement/${id}`,
    method: 'get'
  })
}
export function createSrmPortalAnnouncement(data) {
  return request({
    url: '/api/demo/srm_portal_announcement',
    method: 'post',
    data
  })
}
export function updateSrmPortalAnnouncement(id, data) {
  return request({
    url: '/api/demo/srm_portal_announcement',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPortalAnnouncement(id) {
  return request({
    url: `/api/demo/srm_portal_announcement/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====