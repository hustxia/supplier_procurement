import request, { toPageData } from '@/utils/request'

// 采购渠道接口：srm_purchase_channel（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSrmPurchaseChannelList(params) {
  return request({
    url: '/api/demo/srm_purchase_channel/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSrmPurchaseChannel(params) {
  return request({
    url: '/api/demo/srm_purchase_channel/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSrmPurchaseChannelDetail(id) {
  return request({
    url: `/api/demo/srm_purchase_channel/${id}`,
    method: 'get'
  })
}
export function createSrmPurchaseChannel(data) {
  return request({
    url: '/api/demo/srm_purchase_channel',
    method: 'post',
    data
  })
}
export function updateSrmPurchaseChannel(id, data) {
  return request({
    url: '/api/demo/srm_purchase_channel',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSrmPurchaseChannel(id) {
  return request({
    url: `/api/demo/srm_purchase_channel/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====