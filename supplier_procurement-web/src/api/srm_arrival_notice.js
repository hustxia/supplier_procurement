import request, { toPageData } from '@/utils/request'

// 到货通知接口：srm_arrival_notice（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmArrivalNoticeList(params) {
  return request({
    url: '/api/demo/srm_arrival_notice/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmArrivalNotice(params) {
  return request({
    url: '/api/demo/srm_arrival_notice/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmArrivalNoticeDetail(id) {
  return request({
    url: `/api/demo/srm_arrival_notice/${id}`,
    method: 'get'
  })
}
export function createSrmArrivalNotice(data) {
  return request({
    url: '/api/demo/srm_arrival_notice',
    method: 'post',
    data
  })
}
export function updateSrmArrivalNotice(id, data) {
  return request({
    url: '/api/demo/srm_arrival_notice',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmArrivalNotice(id) {
  return request({
    url: `/api/demo/srm_arrival_notice/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====