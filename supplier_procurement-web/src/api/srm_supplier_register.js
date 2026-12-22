import request, { toPageData } from '@/utils/request'

// 供应商注册申请接口：srm_supplier_register（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmSupplierRegisterList(params) {
  return request({
    url: '/api/demo/srm_supplier_register/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmSupplierRegister(params) {
  return request({
    url: '/api/demo/srm_supplier_register/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmSupplierRegisterDetail(id) {
  return request({
    url: `/api/demo/srm_supplier_register/${id}`,
    method: 'get'
  })
}
export function createSrmSupplierRegister(data) {
  return request({
    url: '/api/demo/srm_supplier_register',
    method: 'post',
    data
  })
}
export function updateSrmSupplierRegister(id, data) {
  return request({
    url: '/api/demo/srm_supplier_register',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmSupplierRegister(id) {
  return request({
    url: `/api/demo/srm_supplier_register/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====