import request, { toPageData } from '@/utils/request'

// 质量索赔单接口：srm_quality_claim（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityClaimList(params) {
  return request({
    url: '/api/demo/srm_quality_claim/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getSrmQualityClaimOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/srm_quality_claim/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportSrmQualityClaim(params) {
  return request({
    url: '/api/demo/srm_quality_claim/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityClaimDetail(id) {
  return request({
    url: `/api/demo/srm_quality_claim/${id}`,
    method: 'get'
  })
}
export function createSrmQualityClaim(data) {
  return request({
    url: '/api/demo/srm_quality_claim',
    method: 'post',
    data
  })
}
export function updateSrmQualityClaim(id, data) {
  return request({
    url: '/api/demo/srm_quality_claim',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityClaim(id) {
  return request({
    url: `/api/demo/srm_quality_claim/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====