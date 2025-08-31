import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: 'manager',
    component: () => import('../views/manager.vue'),
    redirect: '/home',
    children: [
      {path: 'home', name: 'home', meta: {name: '系统首页'}, component: () => import('../views/manager/home.vue')},
      {path: 'user', name: 'user', meta: {name: '用户信息'}, component: () => import('../views/manager/user.vue')},
      {path: '403', name: 'auth', meta: {name: '无权限'}, component:() => import('../views/manager/auth.vue')},
      {path: 'person', name: 'Person', meta: {name: '个人信息'}, component: () => import('../views/manager/Person.vue')},
      {path: 'password', name: 'password', meta: {name: '修改密码'}, component: () => import('../views/manager/password.vue')},
    ]
  },
  {
    path: '*',
    name: '404',
    meta: {name: '无页面'},
    component:() => import('../views/404.vue')
  },
  {
    path: '/login',
    name: 'login',
    meta: {name: '登录'},
    component: () => import('../views/Login.vue')
  },
  {
    path: '/register',
    name: 'register',
    meta: {name: '注册'},
    component: () => import('../views/register.vue')
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

// index.js
// index.js
router.beforeEach((to, from, next) => {
  let adminPaths = ['/user']
  let user = JSON.parse(localStorage.getItem('honey-user') || '{}')

  // 检查用户是否已登录
  if (!user.token && to.path !== '/login' && to.path !== '/register') {
    next('/login')
  } else if (user.role !== 'admin' && adminPaths.includes(to.path)){
    next('/403')
  } else {
    next()
  }
})




export default router
