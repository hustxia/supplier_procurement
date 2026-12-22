import request, { toPageData } from '@/utils/request'

// 采购举报投诉接口：srm_complaint_report（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmComplaintReportList(params) {
  return request({
    url: '/api/demo/srm_complaint_report/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmComplaintReport(params) {
  return request({
    url: '/api/demo/srm_complaint_report/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmComplaintReportDetail(id) {
  return request({
    url: `/api/demo/srm_complaint_report/${id}`,
    method: 'get'
  })
}
export function createSrmComplaintReport(data) {
  return request({
    url: '/api/demo/srm_complaint_report',
    method: 'post',
    data
  })
}
export function updateSrmComplaintReport(id, data) {
  return request({
    url: '/api/demo/srm_complaint_report',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmComplaintReport(id) {
  return request({
    url: `/api/demo/srm_complaint_report/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====