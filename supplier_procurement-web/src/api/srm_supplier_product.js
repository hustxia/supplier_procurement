import request, { toPageData } from '@/utils/request'

// 供应商供货目录接口：srm_supplier_product（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierProductList(params) {
  return request({
    url: '/api/demo/srm_supplier_product/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierProduct(params) {
  return request({
    url: '/api/demo/srm_supplier_product/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierProductDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_product/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierProduct(data) {
  return request({
    url: '/api/demo/srm_supplier_product',
    method: 'post',
    data
  })
}
export function updateSrmSupplierProduct(id, data) {
  return request({
    url: '/api/demo/srm_supplier_product',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierProduct(id) {
  return request({
    url: `/api/demo/srm_supplier_product/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====