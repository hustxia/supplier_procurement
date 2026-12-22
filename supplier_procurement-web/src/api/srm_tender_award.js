import request, { toPageData } from '@/utils/request'

// 中标通知接口：srm_tender_award（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderAwardList(params) {
  return request({
    url: '/api/demo/srm_tender_award/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderAward(params) {
  return request({
    url: '/api/demo/srm_tender_award/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderAwardDetail(id) {
  return request({
    url: `/api/demo/srm_tender_award/${id}`,
    method: 'get'
  })
}
export function createSrmTenderAward(data) {
  return request({
    url: '/api/demo/srm_tender_award',
    method: 'post',
    data
  })
}
export function updateSrmTenderAward(id, data) {
  return request({
    url: '/api/demo/srm_tender_award',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderAward(id) {
  return request({
    url: `/api/demo/srm_tender_award/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====