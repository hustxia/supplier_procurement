import request, { toPageData } from '@/utils/request'

// 供应商银行账户接口：srm_supplier_bank（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierBankList(params) {
  return request({
    url: '/api/demo/srm_supplier_bank/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierBank(params) {
  return request({
    url: '/api/demo/srm_supplier_bank/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierBankDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_bank/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierBank(data) {
  return request({
    url: '/api/demo/srm_supplier_bank',
    method: 'post',
    data
  })
}
export function updateSrmSupplierBank(id, data) {
  return request({
    url: '/api/demo/srm_supplier_bank',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierBank(id) {
  return request({
    url: `/api/demo/srm_supplier_bank/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====