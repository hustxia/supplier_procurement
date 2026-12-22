import request, { toPageData } from '@/utils/request'

// 物料档案接口：srm_material（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmMaterialList(params) {
  return request({
    url: '/api/demo/srm_material/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmMaterial(params) {
  return request({
    url: '/api/demo/srm_material/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmMaterialDetail(id) {
  return request({
    url: `/api/demo/srm_material/${id}`,
    method: 'get'
  })
}
export function createSrmMaterial(data) {
  return request({
    url: '/api/demo/srm_material',
    method: 'post',
    data
  })
}
export function updateSrmMaterial(id, data) {
  return request({
    url: '/api/demo/srm_material',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmMaterial(id) {
  return request({
    url: `/api/demo/srm_material/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====