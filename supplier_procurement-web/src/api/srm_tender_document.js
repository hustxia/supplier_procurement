import request, { toPageData } from '@/utils/request'

// 招标文件接口：srm_tender_document（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderDocumentList(params) {
  return request({
    url: '/api/demo/srm_tender_document/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderDocument(params) {
  return request({
    url: '/api/demo/srm_tender_document/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderDocumentDetail(id) {
  return request({
    url: `/api/demo/srm_tender_document/${id}`,
    method: 'get'
  })
}
export function createSrmTenderDocument(data) {
  return request({
    url: '/api/demo/srm_tender_document',
    method: 'post',
    data
  })
}
export function updateSrmTenderDocument(id, data) {
  return request({
    url: '/api/demo/srm_tender_document',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderDocument(id) {
  return request({
    url: `/api/demo/srm_tender_document/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====