import request, { toPageData } from '@/utils/request'

// 供应商现场考察接口：srm_supplier_survey（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierSurveyList(params) {
  return request({
    url: '/api/demo/srm_supplier_survey/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierSurvey(params) {
  return request({
    url: '/api/demo/srm_supplier_survey/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierSurveyDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_survey/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierSurvey(data) {
  return request({
    url: '/api/demo/srm_supplier_survey',
    method: 'post',
    data
  })
}
export function updateSrmSupplierSurvey(id, data) {
  return request({
    url: '/api/demo/srm_supplier_survey',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierSurvey(id) {
  return request({
    url: `/api/demo/srm_supplier_survey/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====