import request, { toPageData } from '@/utils/request'

// 多轮报价接口：srm_quote_round（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQuoteRoundList(params) {
  return request({
    url: '/api/demo/srm_quote_round/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQuoteRound(params) {
  return request({
    url: '/api/demo/srm_quote_round/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQuoteRoundDetail(id) {
  return request({
    url: `/api/demo/srm_quote_round/${id}`,
    method: 'get'
  })
}
export function createSrmQuoteRound(data) {
  return request({
    url: '/api/demo/srm_quote_round',
    method: 'post',
    data
  })
}
export function updateSrmQuoteRound(id, data) {
  return request({
    url: '/api/demo/srm_quote_round',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQuoteRound(id) {
  return request({
    url: `/api/demo/srm_quote_round/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====