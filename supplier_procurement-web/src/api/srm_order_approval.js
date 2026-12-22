import request, { toPageData } from '@/utils/request'

// 订单审批接口：srm_order_approval（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmOrderApprovalList(params) {
  return request({
    url: '/api/demo/srm_order_approval/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmOrderApproval(params) {
  return request({
    url: '/api/demo/srm_order_approval/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmOrderApprovalDetail(id) {
  return request({
    url: `/api/demo/srm_order_approval/${id}`,
    method: 'get'
  })
}
export function createSrmOrderApproval(data) {
  return request({
    url: '/api/demo/srm_order_approval',
    method: 'post',
    data
  })
}
export function updateSrmOrderApproval(id, data) {
  return request({
    url: '/api/demo/srm_order_approval',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmOrderApproval(id) {
  return request({
    url: `/api/demo/srm_order_approval/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====