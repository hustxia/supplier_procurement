import request, { toPageData } from '@/utils/request'

// 供应商资质接口：srm_supplier_qualification（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierQualificationList(params) {
  return request({
    url: '/api/demo/srm_supplier_qualification/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierQualification(params) {
  return request({
    url: '/api/demo/srm_supplier_qualification/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierQualificationDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_qualification/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierQualification(data) {
  return request({
    url: '/api/demo/srm_supplier_qualification',
    method: 'post',
    data
  })
}
export function updateSrmSupplierQualification(id, data) {
  return request({
    url: '/api/demo/srm_supplier_qualification',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierQualification(id) {
  return request({
    url: `/api/demo/srm_supplier_qualification/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====