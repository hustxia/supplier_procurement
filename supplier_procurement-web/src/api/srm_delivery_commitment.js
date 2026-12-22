import request, { toPageData } from '@/utils/request'

// 交货承诺接口：srm_delivery_commitment（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmDeliveryCommitmentList(params) {
  return request({
    url: '/api/demo/srm_delivery_commitment/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmDeliveryCommitment(params) {
  return request({
    url: '/api/demo/srm_delivery_commitment/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmDeliveryCommitmentDetail(id) {
  return request({
    url: `/api/demo/srm_delivery_commitment/${id}`,
    method: 'get'
  })
}
export function createSrmDeliveryCommitment(data) {
  return request({
    url: '/api/demo/srm_delivery_commitment',
    method: 'post',
    data
  })
}
export function updateSrmDeliveryCommitment(id, data) {
  return request({
    url: '/api/demo/srm_delivery_commitment',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmDeliveryCommitment(id) {
  return request({
    url: `/api/demo/srm_delivery_commitment/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====