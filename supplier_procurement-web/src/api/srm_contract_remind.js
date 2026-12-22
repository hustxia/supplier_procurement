import request, { toPageData } from '@/utils/request'

// 合同到期提醒接口：srm_contract_remind（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmContractRemindList(params) {
  return request({
    url: '/api/demo/srm_contract_remind/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmContractRemind(params) {
  return request({
    url: '/api/demo/srm_contract_remind/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmContractRemindDetail(id) {
  return request({
    url: `/api/demo/srm_contract_remind/${id}`,
    method: 'get'
  })
}
export function createSrmContractRemind(data) {
  return request({
    url: '/api/demo/srm_contract_remind',
    method: 'post',
    data
  })
}
export function updateSrmContractRemind(id, data) {
  return request({
    url: '/api/demo/srm_contract_remind',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmContractRemind(id) {
  return request({
    url: `/api/demo/srm_contract_remind/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====