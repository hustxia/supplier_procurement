import request, { toPageData } from '@/utils/request'

// 询价澄清接口：srm_rfq_clarify（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmRfqClarifyList(params) {
  return request({
    url: '/api/demo/srm_rfq_clarify/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmRfqClarify(params) {
  return request({
    url: '/api/demo/srm_rfq_clarify/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmRfqClarifyDetail(id) {
  return request({
    url: `/api/demo/srm_rfq_clarify/${id}`,
    method: 'get'
  })
}
export function createSrmRfqClarify(data) {
  return request({
    url: '/api/demo/srm_rfq_clarify',
    method: 'post',
    data
  })
}
export function updateSrmRfqClarify(id, data) {
  return request({
    url: '/api/demo/srm_rfq_clarify',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmRfqClarify(id) {
  return request({
    url: `/api/demo/srm_rfq_clarify/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====