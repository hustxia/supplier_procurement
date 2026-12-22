import request, { toPageData } from '@/utils/request'

// 投标保证金接口：srm_tender_deposit（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderDepositList(params) {
  return request({
    url: '/api/demo/srm_tender_deposit/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderDeposit(params) {
  return request({
    url: '/api/demo/srm_tender_deposit/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderDepositDetail(id) {
  return request({
    url: `/api/demo/srm_tender_deposit/${id}`,
    method: 'get'
  })
}
export function createSrmTenderDeposit(data) {
  return request({
    url: '/api/demo/srm_tender_deposit',
    method: 'post',
    data
  })
}
export function updateSrmTenderDeposit(id, data) {
  return request({
    url: '/api/demo/srm_tender_deposit',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderDeposit(id) {
  return request({
    url: `/api/demo/srm_tender_deposit/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====