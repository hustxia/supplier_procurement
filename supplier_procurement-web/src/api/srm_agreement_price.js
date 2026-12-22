import request, { toPageData } from '@/utils/request'

// 框架协议价格接口：srm_agreement_price（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmAgreementPriceList(params) {
  return request({
    url: '/api/demo/srm_agreement_price/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmAgreementPrice(params) {
  return request({
    url: '/api/demo/srm_agreement_price/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmAgreementPriceDetail(id) {
  return request({
    url: `/api/demo/srm_agreement_price/${id}`,
    method: 'get'
  })
}
export function createSrmAgreementPrice(data) {
  return request({
    url: '/api/demo/srm_agreement_price',
    method: 'post',
    data
  })
}
export function updateSrmAgreementPrice(id, data) {
  return request({
    url: '/api/demo/srm_agreement_price',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmAgreementPrice(id) {
  return request({
    url: `/api/demo/srm_agreement_price/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====