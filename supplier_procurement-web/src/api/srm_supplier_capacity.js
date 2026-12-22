import request, { toPageData } from '@/utils/request'

// 供应商产能申报接口：srm_supplier_capacity（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierCapacityList(params) {
  return request({
    url: '/api/demo/srm_supplier_capacity/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierCapacity(params) {
  return request({
    url: '/api/demo/srm_supplier_capacity/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierCapacityDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_capacity/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierCapacity(data) {
  return request({
    url: '/api/demo/srm_supplier_capacity',
    method: 'post',
    data
  })
}
export function updateSrmSupplierCapacity(id, data) {
  return request({
    url: '/api/demo/srm_supplier_capacity',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierCapacity(id) {
  return request({
    url: `/api/demo/srm_supplier_capacity/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====