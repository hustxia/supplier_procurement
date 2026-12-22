import request, { toPageData } from '@/utils/request'

// 请购单接口：srm_requisition（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmRequisitionList(params) {
  return request({
    url: '/api/demo/srm_requisition/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmRequisition(params) {
  return request({
    url: '/api/demo/srm_requisition/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmRequisitionDetail(id) {
  return request({
    url: `/api/demo/srm_requisition/${id}`,
    method: 'get'
  })
}
export function createSrmRequisition(data) {
  return request({
    url: '/api/demo/srm_requisition',
    method: 'post',
    data
  })
}
export function updateSrmRequisition(id, data) {
  return request({
    url: '/api/demo/srm_requisition',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmRequisition(id) {
  return request({
    url: `/api/demo/srm_requisition/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====