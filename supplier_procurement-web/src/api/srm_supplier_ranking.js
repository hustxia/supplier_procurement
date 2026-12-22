import request, { toPageData } from '@/utils/request'

// 供应商排名接口：srm_supplier_ranking（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierRankingList(params) {
  return request({
    url: '/api/demo/srm_supplier_ranking/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierRanking(params) {
  return request({
    url: '/api/demo/srm_supplier_ranking/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierRankingDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_ranking/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierRanking(data) {
  return request({
    url: '/api/demo/srm_supplier_ranking',
    method: 'post',
    data
  })
}
export function updateSrmSupplierRanking(id, data) {
  return request({
    url: '/api/demo/srm_supplier_ranking',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierRanking(id) {
  return request({
    url: `/api/demo/srm_supplier_ranking/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====