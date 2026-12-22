import request, { toPageData } from '@/utils/request'

// 仓库档案接口：srm_warehouse（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmWarehouseList(params) {
  return request({
    url: '/api/demo/srm_warehouse/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmWarehouse(params) {
  return request({
    url: '/api/demo/srm_warehouse/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmWarehouseDetail(id) {
  return request({
    url: `/api/demo/srm_warehouse/${id}`,
    method: 'get'
  })
}
export function createSrmWarehouse(data) {
  return request({
    url: '/api/demo/srm_warehouse',
    method: 'post',
    data
  })
}
export function updateSrmWarehouse(id, data) {
  return request({
    url: '/api/demo/srm_warehouse',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmWarehouse(id) {
  return request({
    url: `/api/demo/srm_warehouse/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====