import request, { toPageData } from '@/utils/request'

// 专家抽取记录接口：srm_tender_expert_pick（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmTenderExpertPickList(params) {
  return request({
    url: '/api/demo/srm_tender_expert_pick/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmTenderExpertPick(params) {
  return request({
    url: '/api/demo/srm_tender_expert_pick/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmTenderExpertPickDetail(id) {
  return request({
    url: `/api/demo/srm_tender_expert_pick/${id}`,
    method: 'get'
  })
}
export function createSrmTenderExpertPick(data) {
  return request({
    url: '/api/demo/srm_tender_expert_pick',
    method: 'post',
    data
  })
}
export function updateSrmTenderExpertPick(id, data) {
  return request({
    url: '/api/demo/srm_tender_expert_pick',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmTenderExpertPick(id) {
  return request({
    url: `/api/demo/srm_tender_expert_pick/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====