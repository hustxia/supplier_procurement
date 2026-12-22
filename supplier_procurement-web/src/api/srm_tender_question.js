import request, { toPageData } from '@/utils/request'

// 招标答疑接口：srm_tender_question（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderQuestionList(params) {
  return request({
    url: '/api/demo/srm_tender_question/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderQuestion(params) {
  return request({
    url: '/api/demo/srm_tender_question/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderQuestionDetail(id) {
  return request({
    url: `/api/demo/srm_tender_question/${id}`,
    method: 'get'
  })
}
export function createSrmTenderQuestion(data) {
  return request({
    url: '/api/demo/srm_tender_question',
    method: 'post',
    data
  })
}
export function updateSrmTenderQuestion(id, data) {
  return request({
    url: '/api/demo/srm_tender_question',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderQuestion(id) {
  return request({
    url: `/api/demo/srm_tender_question/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====