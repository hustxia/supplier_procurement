import request, { toPageData } from '@/utils/request'

// 请购明细接口：srm_requisition_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmRequisitionItemList(params) {
  return request({
    url: '/api/demo/srm_requisition_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmRequisitionItem(params) {
  return request({
    url: '/api/demo/srm_requisition_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmRequisitionItemDetail(id) {
  return request({
    url: `/api/demo/srm_requisition_item/${id}`,
    method: 'get'
  })
}
export function createSrmRequisitionItem(data) {
  return request({
    url: '/api/demo/srm_requisition_item',
    method: 'post',
    data
  })
}
export function updateSrmRequisitionItem(id, data) {
  return request({
    url: '/api/demo/srm_requisition_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmRequisitionItem(id) {
  return request({
    url: `/api/demo/srm_requisition_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====