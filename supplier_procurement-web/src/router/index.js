import { createRouter, createWebHistory } from 'vue-router'
import Layout from '@/layout/index.vue'
import genRoutes from './gen-routes'

export function clearSession() {
  localStorage.removeItem('token')
  localStorage.removeItem('username')
  localStorage.removeItem('perms')
  sessionStorage.removeItem('cc_session_invalid')
}

export function markSessionVerified() {
  sessionChecked = true
  sessionStorage.removeItem('cc_session_invalid')
}

export function markSessionInvalid() {
  clearSession()
  sessionStorage.setItem('cc_session_invalid', '1')
  sessionChecked = false
}

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login.vue'),
    meta: { title: '登录', hidden: true }
  },
  {
    path: '/',
    component: Layout,
    redirect: '/home',
    children: [
      {
        path: 'home',
        name: 'Home',
        component: () => import('@/views/index.vue'),
        meta: { title: '工作台' }
      }
    ]
  },
  ...genRoutes,
  {
    path: '/system',
    component: Layout,
    meta: { title: '系统管理', icon: 'Setting' },
    children: [
      {
        path: 'user',
        name: 'SysUser',
        component: () => import('@/views/system/user.vue'),
        meta: { title: '用户管理' }
      },
      {
        path: 'role',
        name: 'SysRole',
        component: () => import('@/views/system/role.vue'),
        meta: { title: '角色管理' }
      },
      {
        path: 'menu',
        name: 'SysMenu',
        component: () => import('@/views/system/menu.vue'),
        meta: { title: '菜单管理' }
      }
    ]
  },
  { path: '/:pathMatch(.*)*', redirect: '/home' }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

let sessionChecked = false

// 会话守卫：无 token 或 /auth/me 校验失败统一跳登录页，保留原目标地址
router.beforeEach(async (to) => {
  if (to.path === '/login') return true
  const token = localStorage.getItem('token')
  const invalid = sessionStorage.getItem('cc_session_invalid')
  if (!token || invalid) {
    clearSession()
    sessionChecked = false
    return {
      path: '/login',
      query: invalid ? { redirect: to.fullPath, reason: 'expired' } : { redirect: to.fullPath }
    }
  }
  if (!sessionChecked) {
    try {
      const base = import.meta.env.VITE_APP_BASE_API || ''
      const resp = await fetch(base + '/auth/me', {
        headers: { Authorization: 'Bearer ' + token }
      })
      const json = await resp.json()
      if (json.code !== 200) throw new Error('invalid session')
      sessionChecked = true
    } catch (e) {
      clearSession()
      return { path: '/login', query: { redirect: to.fullPath, reason: 'expired' } }
    }
  }
  return true
})

export default router
