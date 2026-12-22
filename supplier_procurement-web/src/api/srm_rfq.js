import request, { toPageData } from '@/utils/request'

// 询价单接口：srm_rfq（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmRfqList(params) {
  return request({
    url: '/api/demo/srm_rfq/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmRfq(params) {
  return request({
    url: '/api/demo/srm_rfq/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmRfqDetail(id) {
  return request({
    url: `/api/demo/srm_rfq/${id}`,
    method: 'get'
  })
}
export function createSrmRfq(data) {
  return request({
    url: '/api/demo/srm_rfq',
    method: 'post',
    data
  })
}
export function updateSrmRfq(id, data) {
  return request({
    url: '/api/demo/srm_rfq',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmRfq(id) {
  return request({
    url: `/api/demo/srm_rfq/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====