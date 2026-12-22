import request, { toPageData } from '@/utils/request'

// 扣款单接口：srm_deduction（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmDeductionList(params) {
  return request({
    url: '/api/demo/srm_deduction/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmDeduction(params) {
  return request({
    url: '/api/demo/srm_deduction/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmDeductionDetail(id) {
  return request({
    url: `/api/demo/srm_deduction/${id}`,
    method: 'get'
  })
}
export function createSrmDeduction(data) {
  return request({
    url: '/api/demo/srm_deduction',
    method: 'post',
    data
  })
}
export function updateSrmDeduction(id, data) {
  return request({
    url: '/api/demo/srm_deduction',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmDeduction(id) {
  return request({
    url: `/api/demo/srm_deduction/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====