import request, { toPageData } from '@/utils/request'

// 采购方付款账户接口：srm_bank_account（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmBankAccountList(params) {
  return request({
    url: '/api/demo/srm_bank_account/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmBankAccount(params) {
  return request({
    url: '/api/demo/srm_bank_account/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmBankAccountDetail(id) {
  return request({
    url: `/api/demo/srm_bank_account/${id}`,
    method: 'get'
  })
}
export function createSrmBankAccount(data) {
  return request({
    url: '/api/demo/srm_bank_account',
    method: 'post',
    data
  })
}
export function updateSrmBankAccount(id, data) {
  return request({
    url: '/api/demo/srm_bank_account',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmBankAccount(id) {
  return request({
    url: `/api/demo/srm_bank_account/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====