import request, { toPageData } from '@/utils/request'

// 订单变更记录接口：srm_order_change（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmOrderChangeList(params) {
  return request({
    url: '/api/demo/srm_order_change/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmOrderChange(params) {
  return request({
    url: '/api/demo/srm_order_change/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmOrderChangeDetail(id) {
  return request({
    url: `/api/demo/srm_order_change/${id}`,
    method: 'get'
  })
}
export function createSrmOrderChange(data) {
  return request({
    url: '/api/demo/srm_order_change',
    method: 'post',
    data
  })
}
export function updateSrmOrderChange(id, data) {
  return request({
    url: '/api/demo/srm_order_change',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmOrderChange(id) {
  return request({
    url: `/api/demo/srm_order_change/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====