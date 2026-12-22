import request, { toPageData } from '@/utils/request'

// 供应商往来余额接口：srm_supplier_balance（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierBalanceList(params) {
  return request({
    url: '/api/demo/srm_supplier_balance/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierBalance(params) {
  return request({
    url: '/api/demo/srm_supplier_balance/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierBalanceDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_balance/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierBalance(data) {
  return request({
    url: '/api/demo/srm_supplier_balance',
    method: 'post',
    data
  })
}
export function updateSrmSupplierBalance(id, data) {
  return request({
    url: '/api/demo/srm_supplier_balance',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierBalance(id) {
  return request({
    url: `/api/demo/srm_supplier_balance/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====