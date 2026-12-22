import request, { toPageData } from '@/utils/request'

// 定标结果接口：srm_award（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmAwardList(params) {
  return request({
    url: '/api/demo/srm_award/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmAward(params) {
  return request({
    url: '/api/demo/srm_award/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmAwardDetail(id) {
  return request({
    url: `/api/demo/srm_award/${id}`,
    method: 'get'
  })
}
export function createSrmAward(data) {
  return request({
    url: '/api/demo/srm_award',
    method: 'post',
    data
  })
}
export function updateSrmAward(id, data) {
  return request({
    url: '/api/demo/srm_award',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmAward(id) {
  return request({
    url: `/api/demo/srm_award/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====