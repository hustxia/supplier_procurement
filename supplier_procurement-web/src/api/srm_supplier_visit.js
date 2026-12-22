import request, { toPageData } from '@/utils/request'

// 供应商来访登记接口：srm_supplier_visit（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierVisitList(params) {
  return request({
    url: '/api/demo/srm_supplier_visit/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierVisit(params) {
  return request({
    url: '/api/demo/srm_supplier_visit/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierVisitDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_visit/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierVisit(data) {
  return request({
    url: '/api/demo/srm_supplier_visit',
    method: 'post',
    data
  })
}
export function updateSrmSupplierVisit(id, data) {
  return request({
    url: '/api/demo/srm_supplier_visit',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierVisit(id) {
  return request({
    url: `/api/demo/srm_supplier_visit/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====