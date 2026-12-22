import request, { toPageData } from '@/utils/request'

// 利益冲突申报接口：srm_conflict_interest（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmConflictInterestList(params) {
  return request({
    url: '/api/demo/srm_conflict_interest/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmConflictInterest(params) {
  return request({
    url: '/api/demo/srm_conflict_interest/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmConflictInterestDetail(id) {
  return request({
    url: `/api/demo/srm_conflict_interest/${id}`,
    method: 'get'
  })
}
export function createSrmConflictInterest(data) {
  return request({
    url: '/api/demo/srm_conflict_interest',
    method: 'post',
    data
  })
}
export function updateSrmConflictInterest(id, data) {
  return request({
    url: '/api/demo/srm_conflict_interest',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmConflictInterest(id) {
  return request({
    url: `/api/demo/srm_conflict_interest/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====