import request, { toPageData } from '@/utils/request'

// 采购KPI快照接口：srm_kpi_snapshot（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmKpiSnapshotList(params) {
  return request({
    url: '/api/demo/srm_kpi_snapshot/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmKpiSnapshot(params) {
  return request({
    url: '/api/demo/srm_kpi_snapshot/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmKpiSnapshotDetail(id) {
  return request({
    url: `/api/demo/srm_kpi_snapshot/${id}`,
    method: 'get'
  })
}
export function createSrmKpiSnapshot(data) {
  return request({
    url: '/api/demo/srm_kpi_snapshot',
    method: 'post',
    data
  })
}
export function updateSrmKpiSnapshot(id, data) {
  return request({
    url: '/api/demo/srm_kpi_snapshot',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmKpiSnapshot(id) {
  return request({
    url: `/api/demo/srm_kpi_snapshot/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====