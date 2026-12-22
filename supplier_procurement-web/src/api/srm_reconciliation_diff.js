import request, { toPageData } from '@/utils/request'

// 对账差异处理接口：srm_reconciliation_diff（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmReconciliationDiffList(params) {
  return request({
    url: '/api/demo/srm_reconciliation_diff/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmReconciliationDiff(params) {
  return request({
    url: '/api/demo/srm_reconciliation_diff/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmReconciliationDiffDetail(id) {
  return request({
    url: `/api/demo/srm_reconciliation_diff/${id}`,
    method: 'get'
  })
}
export function createSrmReconciliationDiff(data) {
  return request({
    url: '/api/demo/srm_reconciliation_diff',
    method: 'post',
    data
  })
}
export function updateSrmReconciliationDiff(id, data) {
  return request({
    url: '/api/demo/srm_reconciliation_diff',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmReconciliationDiff(id) {
  return request({
    url: `/api/demo/srm_reconciliation_diff/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====