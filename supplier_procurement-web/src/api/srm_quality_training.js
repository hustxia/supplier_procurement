import request, { toPageData } from '@/utils/request'

// 供应商质量培训接口：srm_quality_training（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityTrainingList(params) {
  return request({
    url: '/api/demo/srm_quality_training/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQualityTraining(params) {
  return request({
    url: '/api/demo/srm_quality_training/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityTrainingDetail(id) {
  return request({
    url: `/api/demo/srm_quality_training/${id}`,
    method: 'get'
  })
}
export function createSrmQualityTraining(data) {
  return request({
    url: '/api/demo/srm_quality_training',
    method: 'post',
    data
  })
}
export function updateSrmQualityTraining(id, data) {
  return request({
    url: '/api/demo/srm_quality_training',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityTraining(id) {
  return request({
    url: `/api/demo/srm_quality_training/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====