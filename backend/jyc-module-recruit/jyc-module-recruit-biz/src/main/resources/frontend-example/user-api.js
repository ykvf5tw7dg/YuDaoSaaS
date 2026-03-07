import request from '@/utils/request'

// 获取用户列表（分页）
export function listUser(query) {
  return request({
    url: '/recruit/user/page',
    method: 'post',
    data: query
  })
}

// 获取所有用户
export function listAllUser() {
  return request({
    url: '/recruit/user/list',
    method: 'get'
  })
}

// 获取用户详情
export function getUserDetail(userId) {
  return request({
    url: `/recruit/user/${userId}/detail`,
    method: 'get'
  })
}

// 发送消息给用户
export function sendMessage(data) {
  return request({
    url: `/recruit/user/${data.userId}/send-message`,
    method: 'post',
    data: data
  })
}

// 启用用户
export function enableUser(userId) {
  return request({
    url: `/recruit/user/${userId}/enable`,
    method: 'put'
  })
}

// 禁用用户
export function disableUser(userId) {
  return request({
    url: `/recruit/user/${userId}/disable`,
    method: 'put'
  })
}
