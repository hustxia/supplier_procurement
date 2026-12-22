import request, { toPageData } from '@/utils/request'

// 门户账号接口：srm_portal_account（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPortalAccountList(params) {
  return request({
    url: '/api/demo/srm_portal_account/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPortalAccount(params) {
  return request({
    url: '/api/demo/srm_portal_account/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPortalAccountDetail(id) {
  return request({
    url: `/api/demo/srm_portal_account/${id}`,
    method: 'get'
  })
}
export function createSrmPortalAccount(data) {
  return request({
    url: '/api/demo/srm_portal_account',
    method: 'post',
    data
  })
}
export function updateSrmPortalAccount(id, data) {
  return request({
    url: '/api/demo/srm_portal_account',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPortalAccount(id) {
  return request({
    url: `/api/demo/srm_portal_account/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====