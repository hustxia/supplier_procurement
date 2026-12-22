import request, { toPageData } from '@/utils/request'

// 招标公告接口：srm_tender_notice（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderNoticeList(params) {
  return request({
    url: '/api/demo/srm_tender_notice/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderNotice(params) {
  return request({
    url: '/api/demo/srm_tender_notice/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderNoticeDetail(id) {
  return request({
    url: `/api/demo/srm_tender_notice/${id}`,
    method: 'get'
  })
}
export function createSrmTenderNotice(data) {
  return request({
    url: '/api/demo/srm_tender_notice',
    method: 'post',
    data
  })
}
export function updateSrmTenderNotice(id, data) {
  return request({
    url: '/api/demo/srm_tender_notice',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderNotice(id) {
  return request({
    url: `/api/demo/srm_tender_notice/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====