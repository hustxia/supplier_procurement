import request, { toPageData } from '@/utils/request'

// 供应商回避名单接口：srm_supplier_avoid（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierAvoidList(params) {
  return request({
    url: '/api/demo/srm_supplier_avoid/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierAvoid(params) {
  return request({
    url: '/api/demo/srm_supplier_avoid/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierAvoidDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_avoid/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierAvoid(data) {
  return request({
    url: '/api/demo/srm_supplier_avoid',
    method: 'post',
    data
  })
}
export function updateSrmSupplierAvoid(id, data) {
  return request({
    url: '/api/demo/srm_supplier_avoid',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierAvoid(id) {
  return request({
    url: `/api/demo/srm_supplier_avoid/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====