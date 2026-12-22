import request, { toPageData } from '@/utils/request'

// 供应商满意度接口：srm_supplier_satisfaction（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierSatisfactionList(params) {
  return request({
    url: '/api/demo/srm_supplier_satisfaction/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierSatisfaction(params) {
  return request({
    url: '/api/demo/srm_supplier_satisfaction/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierSatisfactionDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_satisfaction/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierSatisfaction(data) {
  return request({
    url: '/api/demo/srm_supplier_satisfaction',
    method: 'post',
    data
  })
}
export function updateSrmSupplierSatisfaction(id, data) {
  return request({
    url: '/api/demo/srm_supplier_satisfaction',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierSatisfaction(id) {
  return request({
    url: `/api/demo/srm_supplier_satisfaction/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====