import request, { toPageData } from '@/utils/request'

// 供应商体系证书接口：srm_supplier_cert（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierCertList(params) {
  return request({
    url: '/api/demo/srm_supplier_cert/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierCert(params) {
  return request({
    url: '/api/demo/srm_supplier_cert/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierCertDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_cert/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierCert(data) {
  return request({
    url: '/api/demo/srm_supplier_cert',
    method: 'post',
    data
  })
}
export function updateSrmSupplierCert(id, data) {
  return request({
    url: '/api/demo/srm_supplier_cert',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierCert(id) {
  return request({
    url: `/api/demo/srm_supplier_cert/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====