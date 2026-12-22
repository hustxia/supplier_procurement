import request, { toPageData } from '@/utils/request'

// 投标开标记录接口：srm_tender_bid（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderBidList(params) {
  return request({
    url: '/api/demo/srm_tender_bid/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderBid(params) {
  return request({
    url: '/api/demo/srm_tender_bid/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderBidDetail(id) {
  return request({
    url: `/api/demo/srm_tender_bid/${id}`,
    method: 'get'
  })
}
export function createSrmTenderBid(data) {
  return request({
    url: '/api/demo/srm_tender_bid',
    method: 'post',
    data
  })
}
export function updateSrmTenderBid(id, data) {
  return request({
    url: '/api/demo/srm_tender_bid',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderBid(id) {
  return request({
    url: `/api/demo/srm_tender_bid/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====