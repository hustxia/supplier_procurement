import request, { toPageData } from '@/utils/request'

// 质量例会接口：srm_quality_meeting（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmQualityMeetingList(params) {
  return request({
    url: '/api/demo/srm_quality_meeting/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmQualityMeeting(params) {
  return request({
    url: '/api/demo/srm_quality_meeting/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmQualityMeetingDetail(id) {
  return request({
    url: `/api/demo/srm_quality_meeting/${id}`,
    method: 'get'
  })
}
export function createSrmQualityMeeting(data) {
  return request({
    url: '/api/demo/srm_quality_meeting',
    method: 'post',
    data
  })
}
export function updateSrmQualityMeeting(id, data) {
  return request({
    url: '/api/demo/srm_quality_meeting',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmQualityMeeting(id) {
  return request({
    url: `/api/demo/srm_quality_meeting/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====