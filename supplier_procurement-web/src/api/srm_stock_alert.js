import request, { toPageData } from '@/utils/request'

// 安全库存预警接口：srm_stock_alert（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmStockAlertList(params) {
  return request({
    url: '/api/demo/srm_stock_alert/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmStockAlert(params) {
  return request({
    url: '/api/demo/srm_stock_alert/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmStockAlertDetail(id) {
  return request({
    url: `/api/demo/srm_stock_alert/${id}`,
    method: 'get'
  })
}
export function createSrmStockAlert(data) {
  return request({
    url: '/api/demo/srm_stock_alert',
    method: 'post',
    data
  })
}
export function updateSrmStockAlert(id, data) {
  return request({
    url: '/api/demo/srm_stock_alert',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmStockAlert(id) {
  return request({
    url: `/api/demo/srm_stock_alert/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====