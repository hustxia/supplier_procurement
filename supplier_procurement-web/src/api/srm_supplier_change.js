import request, { toPageData } from '@/utils/request'

// 供应商信息变更接口：srm_supplier_change（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierChangeList(params) {
  return request({
    url: '/api/demo/srm_supplier_change/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierChange(params) {
  return request({
    url: '/api/demo/srm_supplier_change/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierChangeDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_change/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierChange(data) {
  return request({
    url: '/api/demo/srm_supplier_change',
    method: 'post',
    data
  })
}
export function updateSrmSupplierChange(id, data) {
  return request({
    url: '/api/demo/srm_supplier_change',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierChange(id) {
  return request({
    url: `/api/demo/srm_supplier_change/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====