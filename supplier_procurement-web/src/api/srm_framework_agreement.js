import request, { toPageData } from '@/utils/request'

// 框架协议接口：srm_framework_agreement（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmFrameworkAgreementList(params) {
  return request({
    url: '/api/demo/srm_framework_agreement/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmFrameworkAgreement(params) {
  return request({
    url: '/api/demo/srm_framework_agreement/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmFrameworkAgreementDetail(id) {
  return request({
    url: `/api/demo/srm_framework_agreement/${id}`,
    method: 'get'
  })
}
export function createSrmFrameworkAgreement(data) {
  return request({
    url: '/api/demo/srm_framework_agreement',
    method: 'post',
    data
  })
}
export function updateSrmFrameworkAgreement(id, data) {
  return request({
    url: '/api/demo/srm_framework_agreement',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmFrameworkAgreement(id) {
  return request({
    url: `/api/demo/srm_framework_agreement/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====