import request, { toPageData } from '@/utils/request'

// 替代物料接口：srm_material_substitute（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmMaterialSubstituteList(params) {
  return request({
    url: '/api/demo/srm_material_substitute/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmMaterialSubstitute(params) {
  return request({
    url: '/api/demo/srm_material_substitute/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmMaterialSubstituteDetail(id) {
  return request({
    url: `/api/demo/srm_material_substitute/${id}`,
    method: 'get'
  })
}
export function createSrmMaterialSubstitute(data) {
  return request({
    url: '/api/demo/srm_material_substitute',
    method: 'post',
    data
  })
}
export function updateSrmMaterialSubstitute(id, data) {
  return request({
    url: '/api/demo/srm_material_substitute',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmMaterialSubstitute(id) {
  return request({
    url: `/api/demo/srm_material_substitute/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====