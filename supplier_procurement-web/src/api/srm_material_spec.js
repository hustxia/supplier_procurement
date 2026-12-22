import request, { toPageData } from '@/utils/request'

// 物料技术规格接口：srm_material_spec（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmMaterialSpecList(params) {
  return request({
    url: '/api/demo/srm_material_spec/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmMaterialSpec(params) {
  return request({
    url: '/api/demo/srm_material_spec/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmMaterialSpecDetail(id) {
  return request({
    url: `/api/demo/srm_material_spec/${id}`,
    method: 'get'
  })
}
export function createSrmMaterialSpec(data) {
  return request({
    url: '/api/demo/srm_material_spec',
    method: 'post',
    data
  })
}
export function updateSrmMaterialSpec(id, data) {
  return request({
    url: '/api/demo/srm_material_spec',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmMaterialSpec(id) {
  return request({
    url: `/api/demo/srm_material_spec/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====