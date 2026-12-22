import request, { toPageData } from '@/utils/request'

// 供应商风险接口：srm_supplier_risk（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierRiskList(params) {
  return request({
    url: '/api/demo/srm_supplier_risk/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierRisk(params) {
  return request({
    url: '/api/demo/srm_supplier_risk/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierRiskDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_risk/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierRisk(data) {
  return request({
    url: '/api/demo/srm_supplier_risk',
    method: 'post',
    data
  })
}
export function updateSrmSupplierRisk(id, data) {
  return request({
    url: '/api/demo/srm_supplier_risk',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierRisk(id) {
  return request({
    url: `/api/demo/srm_supplier_risk/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====