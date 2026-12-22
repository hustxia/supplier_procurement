import request, { toPageData } from '@/utils/request'

// 投标报名接口：srm_tender_supplier（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderSupplierList(params) {
  return request({
    url: '/api/demo/srm_tender_supplier/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderSupplier(params) {
  return request({
    url: '/api/demo/srm_tender_supplier/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderSupplierDetail(id) {
  return request({
    url: `/api/demo/srm_tender_supplier/${id}`,
    method: 'get'
  })
}
export function createSrmTenderSupplier(data) {
  return request({
    url: '/api/demo/srm_tender_supplier',
    method: 'post',
    data
  })
}
export function updateSrmTenderSupplier(id, data) {
  return request({
    url: '/api/demo/srm_tender_supplier',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderSupplier(id) {
  return request({
    url: `/api/demo/srm_tender_supplier/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====