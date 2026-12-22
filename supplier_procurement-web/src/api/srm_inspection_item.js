import request, { toPageData } from '@/utils/request'

// 检验项目明细接口：srm_inspection_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmInspectionItemList(params) {
  return request({
    url: '/api/demo/srm_inspection_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmInspectionItem(params) {
  return request({
    url: '/api/demo/srm_inspection_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmInspectionItemDetail(id) {
  return request({
    url: `/api/demo/srm_inspection_item/${id}`,
    method: 'get'
  })
}
export function createSrmInspectionItem(data) {
  return request({
    url: '/api/demo/srm_inspection_item',
    method: 'post',
    data
  })
}
export function updateSrmInspectionItem(id, data) {
  return request({
    url: '/api/demo/srm_inspection_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmInspectionItem(id) {
  return request({
    url: `/api/demo/srm_inspection_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====