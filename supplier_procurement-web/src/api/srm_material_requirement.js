import request, { toPageData } from '@/utils/request'

// 物料需求明细接口：srm_material_requirement（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmMaterialRequirementList(params) {
  return request({
    url: '/api/demo/srm_material_requirement/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmMaterialRequirement(params) {
  return request({
    url: '/api/demo/srm_material_requirement/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmMaterialRequirementDetail(id) {
  return request({
    url: `/api/demo/srm_material_requirement/${id}`,
    method: 'get'
  })
}
export function createSrmMaterialRequirement(data) {
  return request({
    url: '/api/demo/srm_material_requirement',
    method: 'post',
    data
  })
}
export function updateSrmMaterialRequirement(id, data) {
  return request({
    url: '/api/demo/srm_material_requirement',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmMaterialRequirement(id) {
  return request({
    url: `/api/demo/srm_material_requirement/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====