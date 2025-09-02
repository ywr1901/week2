import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '../views/Login.vue'
import Register from '../views/Register.vue'  
import NoteList from '../views/NoteList.vue'  
import NoteEditor from '../views/NoteEditor.vue'  
import NoteDetail from '../views/NoteDetail.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: 'Login',
    component: Login
  },
  {  
    path: '/register',  
    name: 'Register',  
    component: Register  
  }, 
   {  
    path: '/notes',  
    name: 'NoteList',  
    component: () => import('../views/NoteList.vue'),  
    meta: { requiresAuth: true }  
  },  
  {  
    path: '/notes/create',  
    name: 'NoteCreate',  
    component: () => import('../views/NoteEditor.vue'),  
    meta: { requiresAuth: true }  
  },  
  {  
    path: '/notes/:id',  
    name: 'NoteDetail',  
    component: () => import('../views/NoteDetail.vue'),  
    meta: { requiresAuth: true }  
  },  
  {  
    path: '/notes/:id/edit',  
    name: 'NoteEdit',  
    component: () => import('../views/NoteEditor.vue'),  
    meta: { requiresAuth: true }  
  }  
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

// 路由守卫 - 检查登录状态
router.beforeEach((to, from, next) => {
  // 使用认证工具检查登录状态
  const token = localStorage.getItem('auth_token')
  const isAuthenticated = !!token
  
  if (to.meta.requiresAuth && !isAuthenticated) {
    next('/')
  } else if (to.path === '/' && isAuthenticated) {
    next('/notes')
  } else {
    next()
  }
// if (isAuthenticated && (to.path === '/' || to.path === '/register')) {  
//     next('/home')  
//   } else {  
//     next()  
//   }  



})

export default router 