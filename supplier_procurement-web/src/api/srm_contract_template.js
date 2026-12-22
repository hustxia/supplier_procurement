import request, { toPageData } from '@/utils/request'

// 合同模板接口：srm_contract_template（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractTemplateList(params) {
  return request({
    url: '/api/demo/srm_contract_template/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractTemplate(params) {
  return request({
    url: '/api/demo/srm_contract_template/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractTemplateDetail(id) {
  return request({
    url: `/api/demo/srm_contract_template/${id}`,
    method: 'get'
  })
}
export function createSrmContractTemplate(data) {
  return request({
    url: '/api/demo/srm_contract_template',
    method: 'post',
    data
  })
}
export function updateSrmContractTemplate(id, data) {
  return request({
    url: '/api/demo/srm_contract_template',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractTemplate(id) {
  return request({
    url: `/api/demo/srm_contract_template/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====