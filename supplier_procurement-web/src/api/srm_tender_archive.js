import request, { toPageData } from '@/utils/request'

// 招标归档接口：srm_tender_archive（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderArchiveList(params) {
  return request({
    url: '/api/demo/srm_tender_archive/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderArchive(params) {
  return request({
    url: '/api/demo/srm_tender_archive/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderArchiveDetail(id) {
  return request({
    url: `/api/demo/srm_tender_archive/${id}`,
    method: 'get'
  })
}
export function createSrmTenderArchive(data) {
  return request({
    url: '/api/demo/srm_tender_archive',
    method: 'post',
    data
  })
}
export function updateSrmTenderArchive(id, data) {
  return request({
    url: '/api/demo/srm_tender_archive',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderArchive(id) {
  return request({
    url: `/api/demo/srm_tender_archive/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====