import request, { toPageData } from '@/utils/request'

// 供应商排名快照接口：srm_supplier_rank_snapshot（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierRankSnapshotList(params) {
  return request({
    url: '/api/demo/srm_supplier_rank_snapshot/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierRankSnapshot(params) {
  return request({
    url: '/api/demo/srm_supplier_rank_snapshot/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierRankSnapshotDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_rank_snapshot/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierRankSnapshot(data) {
  return request({
    url: '/api/demo/srm_supplier_rank_snapshot',
    method: 'post',
    data
  })
}
export function updateSrmSupplierRankSnapshot(id, data) {
  return request({
    url: '/api/demo/srm_supplier_rank_snapshot',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierRankSnapshot(id) {
  return request({
    url: `/api/demo/srm_supplier_rank_snapshot/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====