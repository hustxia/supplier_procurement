import request, { toPageData } from '@/utils/request'

// 不合格处置单接口：srm_defect_handling（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmDefectHandlingList(params) {
  return request({
    url: '/api/demo/srm_defect_handling/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmDefectHandling(params) {
  return request({
    url: '/api/demo/srm_defect_handling/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmDefectHandlingDetail(id) {
  return request({
    url: `/api/demo/srm_defect_handling/${id}`,
    method: 'get'
  })
}
export function createSrmDefectHandling(data) {
  return request({
    url: '/api/demo/srm_defect_handling',
    method: 'post',
    data
  })
}
export function updateSrmDefectHandling(id, data) {
  return request({
    url: '/api/demo/srm_defect_handling',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmDefectHandling(id) {
  return request({
    url: `/api/demo/srm_defect_handling/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====