import request, { toPageData } from '@/utils/request'

// 检测设备接口：srm_inspection_equipment（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmInspectionEquipmentList(params) {
  return request({
    url: '/api/demo/srm_inspection_equipment/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmInspectionEquipment(params) {
  return request({
    url: '/api/demo/srm_inspection_equipment/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmInspectionEquipmentDetail(id) {
  return request({
    url: `/api/demo/srm_inspection_equipment/${id}`,
    method: 'get'
  })
}
export function createSrmInspectionEquipment(data) {
  return request({
    url: '/api/demo/srm_inspection_equipment',
    method: 'post',
    data
  })
}
export function updateSrmInspectionEquipment(id, data) {
  return request({
    url: '/api/demo/srm_inspection_equipment',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmInspectionEquipment(id) {
  return request({
    url: `/api/demo/srm_inspection_equipment/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====