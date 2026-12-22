import request, { toPageData } from '@/utils/request'

// 抽样记录接口：srm_inspection_sample（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmInspectionSampleList(params) {
  return request({
    url: '/api/demo/srm_inspection_sample/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmInspectionSample(params) {
  return request({
    url: '/api/demo/srm_inspection_sample/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmInspectionSampleDetail(id) {
  return request({
    url: `/api/demo/srm_inspection_sample/${id}`,
    method: 'get'
  })
}
export function createSrmInspectionSample(data) {
  return request({
    url: '/api/demo/srm_inspection_sample',
    method: 'post',
    data
  })
}
export function updateSrmInspectionSample(id, data) {
  return request({
    url: '/api/demo/srm_inspection_sample',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmInspectionSample(id) {
  return request({
    url: `/api/demo/srm_inspection_sample/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====