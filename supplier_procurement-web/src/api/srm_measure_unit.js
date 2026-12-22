import request, { toPageData } from '@/utils/request'

// 计量单位接口：srm_measure_unit（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmMeasureUnitList(params) {
  return request({
    url: '/api/demo/srm_measure_unit/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmMeasureUnit(params) {
  return request({
    url: '/api/demo/srm_measure_unit/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmMeasureUnitDetail(id) {
  return request({
    url: `/api/demo/srm_measure_unit/${id}`,
    method: 'get'
  })
}
export function createSrmMeasureUnit(data) {
  return request({
    url: '/api/demo/srm_measure_unit',
    method: 'post',
    data
  })
}
export function updateSrmMeasureUnit(id, data) {
  return request({
    url: '/api/demo/srm_measure_unit',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmMeasureUnit(id) {
  return request({
    url: `/api/demo/srm_measure_unit/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====