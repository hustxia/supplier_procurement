import request, { toPageData } from '@/utils/request'

// 招标监督记录接口：srm_tender_supervise（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderSuperviseList(params) {
  return request({
    url: '/api/demo/srm_tender_supervise/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderSupervise(params) {
  return request({
    url: '/api/demo/srm_tender_supervise/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderSuperviseDetail(id) {
  return request({
    url: `/api/demo/srm_tender_supervise/${id}`,
    method: 'get'
  })
}
export function createSrmTenderSupervise(data) {
  return request({
    url: '/api/demo/srm_tender_supervise',
    method: 'post',
    data
  })
}
export function updateSrmTenderSupervise(id, data) {
  return request({
    url: '/api/demo/srm_tender_supervise',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderSupervise(id) {
  return request({
    url: `/api/demo/srm_tender_supervise/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====