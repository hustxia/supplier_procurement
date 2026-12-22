import request, { toPageData } from '@/utils/request'

// 预付款接口：srm_prepayment（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPrepaymentList(params) {
  return request({
    url: '/api/demo/srm_prepayment/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPrepayment(params) {
  return request({
    url: '/api/demo/srm_prepayment/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPrepaymentDetail(id) {
  return request({
    url: `/api/demo/srm_prepayment/${id}`,
    method: 'get'
  })
}
export function createSrmPrepayment(data) {
  return request({
    url: '/api/demo/srm_prepayment',
    method: 'post',
    data
  })
}
export function updateSrmPrepayment(id, data) {
  return request({
    url: '/api/demo/srm_prepayment',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPrepayment(id) {
  return request({
    url: `/api/demo/srm_prepayment/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====