import request, { toPageData } from '@/utils/request'

// 索赔明细接口：srm_quality_claim_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityClaimItemList(params) {
  return request({
    url: '/api/demo/srm_quality_claim_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQualityClaimItem(params) {
  return request({
    url: '/api/demo/srm_quality_claim_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityClaimItemDetail(id) {
  return request({
    url: `/api/demo/srm_quality_claim_item/${id}`,
    method: 'get'
  })
}
export function createSrmQualityClaimItem(data) {
  return request({
    url: '/api/demo/srm_quality_claim_item',
    method: 'post',
    data
  })
}
export function updateSrmQualityClaimItem(id, data) {
  return request({
    url: '/api/demo/srm_quality_claim_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityClaimItem(id) {
  return request({
    url: `/api/demo/srm_quality_claim_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====