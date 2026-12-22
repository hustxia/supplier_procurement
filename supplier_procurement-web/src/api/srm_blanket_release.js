import request, { toPageData } from '@/utils/request'

// 一揽子订单释放接口：srm_blanket_release（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmBlanketReleaseList(params) {
  return request({
    url: '/api/demo/srm_blanket_release/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmBlanketRelease(params) {
  return request({
    url: '/api/demo/srm_blanket_release/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmBlanketReleaseDetail(id) {
  return request({
    url: `/api/demo/srm_blanket_release/${id}`,
    method: 'get'
  })
}
export function createSrmBlanketRelease(data) {
  return request({
    url: '/api/demo/srm_blanket_release',
    method: 'post',
    data
  })
}
export function updateSrmBlanketRelease(id, data) {
  return request({
    url: '/api/demo/srm_blanket_release',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmBlanketRelease(id) {
  return request({
    url: `/api/demo/srm_blanket_release/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====