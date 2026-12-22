import request, { toPageData } from '@/utils/request'

// 请购审批记录接口：srm_requisition_approval（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmRequisitionApprovalList(params) {
  return request({
    url: '/api/demo/srm_requisition_approval/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmRequisitionApproval(params) {
  return request({
    url: '/api/demo/srm_requisition_approval/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmRequisitionApprovalDetail(id) {
  return request({
    url: `/api/demo/srm_requisition_approval/${id}`,
    method: 'get'
  })
}
export function createSrmRequisitionApproval(data) {
  return request({
    url: '/api/demo/srm_requisition_approval',
    method: 'post',
    data
  })
}
export function updateSrmRequisitionApproval(id, data) {
  return request({
    url: '/api/demo/srm_requisition_approval',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmRequisitionApproval(id) {
  return request({
    url: `/api/demo/srm_requisition_approval/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====