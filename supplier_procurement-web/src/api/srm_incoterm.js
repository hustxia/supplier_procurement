import request, { toPageData } from '@/utils/request'

// 贸易条款接口：srm_incoterm（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmIncotermList(params) {
  return request({
    url: '/api/demo/srm_incoterm/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmIncoterm(params) {
  return request({
    url: '/api/demo/srm_incoterm/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmIncotermDetail(id) {
  return request({
    url: `/api/demo/srm_incoterm/${id}`,
    method: 'get'
  })
}
export function createSrmIncoterm(data) {
  return request({
    url: '/api/demo/srm_incoterm',
    method: 'post',
    data
  })
}
export function updateSrmIncoterm(id, data) {
  return request({
    url: '/api/demo/srm_incoterm',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmIncoterm(id) {
  return request({
    url: `/api/demo/srm_incoterm/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====