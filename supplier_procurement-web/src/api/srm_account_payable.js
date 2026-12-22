import request, { toPageData } from '@/utils/request'

// 应付账款台账接口：srm_account_payable（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmAccountPayableList(params) {
  return request({
    url: '/api/demo/srm_account_payable/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmAccountPayable(params) {
  return request({
    url: '/api/demo/srm_account_payable/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmAccountPayableDetail(id) {
  return request({
    url: `/api/demo/srm_account_payable/${id}`,
    method: 'get'
  })
}
export function createSrmAccountPayable(data) {
  return request({
    url: '/api/demo/srm_account_payable',
    method: 'post',
    data
  })
}
export function updateSrmAccountPayable(id, data) {
  return request({
    url: '/api/demo/srm_account_payable',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmAccountPayable(id) {
  return request({
    url: `/api/demo/srm_account_payable/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====