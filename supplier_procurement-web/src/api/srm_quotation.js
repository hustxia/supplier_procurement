import request, { toPageData } from '@/utils/request'

// 供应商报价接口：srm_quotation（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQuotationList(params) {
  return request({
    url: '/api/demo/srm_quotation/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQuotation(params) {
  return request({
    url: '/api/demo/srm_quotation/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQuotationDetail(id) {
  return request({
    url: `/api/demo/srm_quotation/${id}`,
    method: 'get'
  })
}
export function createSrmQuotation(data) {
  return request({
    url: '/api/demo/srm_quotation',
    method: 'post',
    data
  })
}
export function updateSrmQuotation(id, data) {
  return request({
    url: '/api/demo/srm_quotation',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQuotation(id) {
  return request({
    url: `/api/demo/srm_quotation/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====