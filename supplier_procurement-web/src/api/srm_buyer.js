import request, { toPageData } from '@/utils/request'

// 采购员档案接口：srm_buyer（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmBuyerList(params) {
  return request({
    url: '/api/demo/srm_buyer/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmBuyer(params) {
  return request({
    url: '/api/demo/srm_buyer/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmBuyerDetail(id) {
  return request({
    url: `/api/demo/srm_buyer/${id}`,
    method: 'get'
  })
}
export function createSrmBuyer(data) {
  return request({
    url: '/api/demo/srm_buyer',
    method: 'post',
    data
  })
}
export function updateSrmBuyer(id, data) {
  return request({
    url: '/api/demo/srm_buyer',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmBuyer(id) {
  return request({
    url: `/api/demo/srm_buyer/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====