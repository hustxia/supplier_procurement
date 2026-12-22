import request, { toPageData } from '@/utils/request'

// 订单价格调整接口：srm_order_price_adjust（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmOrderPriceAdjustList(params) {
  return request({
    url: '/api/demo/srm_order_price_adjust/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmOrderPriceAdjust(params) {
  return request({
    url: '/api/demo/srm_order_price_adjust/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmOrderPriceAdjustDetail(id) {
  return request({
    url: `/api/demo/srm_order_price_adjust/${id}`,
    method: 'get'
  })
}
export function createSrmOrderPriceAdjust(data) {
  return request({
    url: '/api/demo/srm_order_price_adjust',
    method: 'post',
    data
  })
}
export function updateSrmOrderPriceAdjust(id, data) {
  return request({
    url: '/api/demo/srm_order_price_adjust',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmOrderPriceAdjust(id) {
  return request({
    url: `/api/demo/srm_order_price_adjust/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====