import request, { toPageData } from '@/utils/request'

// 检验标准接口：srm_inspection_standard（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmInspectionStandardList(params) {
  return request({
    url: '/api/demo/srm_inspection_standard/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmInspectionStandard(params) {
  return request({
    url: '/api/demo/srm_inspection_standard/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmInspectionStandardDetail(id) {
  return request({
    url: `/api/demo/srm_inspection_standard/${id}`,
    method: 'get'
  })
}
export function createSrmInspectionStandard(data) {
  return request({
    url: '/api/demo/srm_inspection_standard',
    method: 'post',
    data
  })
}
export function updateSrmInspectionStandard(id, data) {
  return request({
    url: '/api/demo/srm_inspection_standard',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmInspectionStandard(id) {
  return request({
    url: `/api/demo/srm_inspection_standard/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====