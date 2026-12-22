import request, { toPageData } from '@/utils/request'

// 问卷题目接口：srm_portal_questionnaire_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPortalQuestionnaireItemList(params) {
  return request({
    url: '/api/demo/srm_portal_questionnaire_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPortalQuestionnaireItem(params) {
  return request({
    url: '/api/demo/srm_portal_questionnaire_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPortalQuestionnaireItemDetail(id) {
  return request({
    url: `/api/demo/srm_portal_questionnaire_item/${id}`,
    method: 'get'
  })
}
export function createSrmPortalQuestionnaireItem(data) {
  return request({
    url: '/api/demo/srm_portal_questionnaire_item',
    method: 'post',
    data
  })
}
export function updateSrmPortalQuestionnaireItem(id, data) {
  return request({
    url: '/api/demo/srm_portal_questionnaire_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPortalQuestionnaireItem(id) {
  return request({
    url: `/api/demo/srm_portal_questionnaire_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====