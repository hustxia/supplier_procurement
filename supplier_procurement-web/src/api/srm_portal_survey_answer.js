import request, { toPageData } from '@/utils/request'

// 问卷答卷接口：srm_portal_survey_answer（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPortalSurveyAnswerList(params) {
  return request({
    url: '/api/demo/srm_portal_survey_answer/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPortalSurveyAnswer(params) {
  return request({
    url: '/api/demo/srm_portal_survey_answer/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPortalSurveyAnswerDetail(id) {
  return request({
    url: `/api/demo/srm_portal_survey_answer/${id}`,
    method: 'get'
  })
}
export function createSrmPortalSurveyAnswer(data) {
  return request({
    url: '/api/demo/srm_portal_survey_answer',
    method: 'post',
    data
  })
}
export function updateSrmPortalSurveyAnswer(id, data) {
  return request({
    url: '/api/demo/srm_portal_survey_answer',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPortalSurveyAnswer(id) {
  return request({
    url: `/api/demo/srm_portal_survey_answer/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====