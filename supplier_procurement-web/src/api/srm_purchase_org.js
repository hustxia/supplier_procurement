import request, { toPageData } from '@/utils/request'

// 采购组织接口：srm_purchase_org（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPurchaseOrgList(params) {
  return request({
    url: '/api/demo/srm_purchase_org/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPurchaseOrg(params) {
  return request({
    url: '/api/demo/srm_purchase_org/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPurchaseOrgDetail(id) {
  return request({
    url: `/api/demo/srm_purchase_org/${id}`,
    method: 'get'
  })
}
export function createSrmPurchaseOrg(data) {
  return request({
    url: '/api/demo/srm_purchase_org',
    method: 'post',
    data
  })
}
export function updateSrmPurchaseOrg(id, data) {
  return request({
    url: '/api/demo/srm_purchase_org',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPurchaseOrg(id) {
  return request({
    url: `/api/demo/srm_purchase_org/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====