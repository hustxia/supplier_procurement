import request, { toPageData } from '@/utils/request'

// 协同消息接口：srm_collab_message（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmCollabMessageList(params) {
  return request({
    url: '/api/demo/srm_collab_message/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmCollabMessage(params) {
  return request({
    url: '/api/demo/srm_collab_message/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmCollabMessageDetail(id) {
  return request({
    url: `/api/demo/srm_collab_message/${id}`,
    method: 'get'
  })
}
export function createSrmCollabMessage(data) {
  return request({
    url: '/api/demo/srm_collab_message',
    method: 'post',
    data
  })
}
export function updateSrmCollabMessage(id, data) {
  return request({
    url: '/api/demo/srm_collab_message',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmCollabMessage(id) {
  return request({
    url: `/api/demo/srm_collab_message/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====