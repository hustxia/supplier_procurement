import request, { toPageData } from '@/utils/request'

// 来料检验单接口：srm_inspection（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmInspectionList(params) {
  return request({
    url: '/api/demo/srm_inspection/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmInspection(params) {
  return request({
    url: '/api/demo/srm_inspection/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmInspectionDetail(id) {
  return request({
    url: `/api/demo/srm_inspection/${id}`,
    method: 'get'
  })
}
export function createSrmInspection(data) {
  return request({
    url: '/api/demo/srm_inspection',
    method: 'post',
    data
  })
}
export function updateSrmInspection(id, data) {
  return request({
    url: '/api/demo/srm_inspection',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmInspection(id) {
  return request({
    url: `/api/demo/srm_inspection/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====