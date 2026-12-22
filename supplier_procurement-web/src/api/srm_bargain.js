import request, { toPageData } from '@/utils/request'

// 议价谈判记录接口：srm_bargain（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmBargainList(params) {
  return request({
    url: '/api/demo/srm_bargain/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmBargain(params) {
  return request({
    url: '/api/demo/srm_bargain/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmBargainDetail(id) {
  return request({
    url: `/api/demo/srm_bargain/${id}`,
    method: 'get'
  })
}
export function createSrmBargain(data) {
  return request({
    url: '/api/demo/srm_bargain',
    method: 'post',
    data
  })
}
export function updateSrmBargain(id, data) {
  return request({
    url: '/api/demo/srm_bargain',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmBargain(id) {
  return request({
    url: `/api/demo/srm_bargain/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====