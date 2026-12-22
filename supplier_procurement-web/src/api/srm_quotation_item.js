import request, { toPageData } from '@/utils/request'

// 报价明细接口：srm_quotation_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQuotationItemList(params) {
  return request({
    url: '/api/demo/srm_quotation_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQuotationItem(params) {
  return request({
    url: '/api/demo/srm_quotation_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQuotationItemDetail(id) {
  return request({
    url: `/api/demo/srm_quotation_item/${id}`,
    method: 'get'
  })
}
export function createSrmQuotationItem(data) {
  return request({
    url: '/api/demo/srm_quotation_item',
    method: 'post',
    data
  })
}
export function updateSrmQuotationItem(id, data) {
  return request({
    url: '/api/demo/srm_quotation_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQuotationItem(id) {
  return request({
    url: `/api/demo/srm_quotation_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====