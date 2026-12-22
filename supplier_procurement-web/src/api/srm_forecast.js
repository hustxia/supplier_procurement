import request, { toPageData } from '@/utils/request'

// 采购预测接口：srm_forecast（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmForecastList(params) {
  return request({
    url: '/api/demo/srm_forecast/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmForecast(params) {
  return request({
    url: '/api/demo/srm_forecast/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmForecastDetail(id) {
  return request({
    url: `/api/demo/srm_forecast/${id}`,
    method: 'get'
  })
}
export function createSrmForecast(data) {
  return request({
    url: '/api/demo/srm_forecast',
    method: 'post',
    data
  })
}
export function updateSrmForecast(id, data) {
  return request({
    url: '/api/demo/srm_forecast',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmForecast(id) {
  return request({
    url: `/api/demo/srm_forecast/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====