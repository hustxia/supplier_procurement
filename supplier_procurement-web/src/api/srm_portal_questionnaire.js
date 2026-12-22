import request, { toPageData } from '@/utils/request'

// 满意度问卷接口：srm_portal_questionnaire（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPortalQuestionnaireList(params) {
  return request({
    url: '/api/demo/srm_portal_questionnaire/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPortalQuestionnaire(params) {
  return request({
    url: '/api/demo/srm_portal_questionnaire/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPortalQuestionnaireDetail(id) {
  return request({
    url: `/api/demo/srm_portal_questionnaire/${id}`,
    method: 'get'
  })
}
export function createSrmPortalQuestionnaire(data) {
  return request({
    url: '/api/demo/srm_portal_questionnaire',
    method: 'post',
    data
  })
}
export function updateSrmPortalQuestionnaire(id, data) {
  return request({
    url: '/api/demo/srm_portal_questionnaire',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPortalQuestionnaire(id) {
  return request({
    url: `/api/demo/srm_portal_questionnaire/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====