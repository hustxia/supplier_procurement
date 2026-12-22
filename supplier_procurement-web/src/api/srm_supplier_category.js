import request, { toPageData } from '@/utils/request'

// 供应商分类接口：srm_supplier_category（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierCategoryList(params) {
  return request({
    url: '/api/demo/srm_supplier_category/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierCategory(params) {
  return request({
    url: '/api/demo/srm_supplier_category/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierCategoryDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_category/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierCategory(data) {
  return request({
    url: '/api/demo/srm_supplier_category',
    method: 'post',
    data
  })
}
export function updateSrmSupplierCategory(id, data) {
  return request({
    url: '/api/demo/srm_supplier_category',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierCategory(id) {
  return request({
    url: `/api/demo/srm_supplier_category/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====