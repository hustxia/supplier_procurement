import request, { toPageData } from '@/utils/request'

// 定标审批接口：srm_award_approval（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmAwardApprovalList(params) {
  return request({
    url: '/api/demo/srm_award_approval/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmAwardApproval(params) {
  return request({
    url: '/api/demo/srm_award_approval/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmAwardApprovalDetail(id) {
  return request({
    url: `/api/demo/srm_award_approval/${id}`,
    method: 'get'
  })
}
export function createSrmAwardApproval(data) {
  return request({
    url: '/api/demo/srm_award_approval',
    method: 'post',
    data
  })
}
export function updateSrmAwardApproval(id, data) {
  return request({
    url: '/api/demo/srm_award_approval',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmAwardApproval(id) {
  return request({
    url: `/api/demo/srm_award_approval/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====