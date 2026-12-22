import request, { toPageData } from '@/utils/request'

// 供应商战略分级接口：srm_supplier_strategy（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierStrategyList(params) {
  return request({
    url: '/api/demo/srm_supplier_strategy/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierStrategy(params) {
  return request({
    url: '/api/demo/srm_supplier_strategy/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierStrategyDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_strategy/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierStrategy(data) {
  return request({
    url: '/api/demo/srm_supplier_strategy',
    method: 'post',
    data
  })
}
export function updateSrmSupplierStrategy(id, data) {
  return request({
    url: '/api/demo/srm_supplier_strategy',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierStrategy(id) {
  return request({
    url: `/api/demo/srm_supplier_strategy/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====